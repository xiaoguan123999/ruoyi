#!/bin/bash
# Put at /home/ruoyi/rotate-logs.sh
# BT cron daily, e.g. 03:10:
#   /bin/bash /home/ruoyi/rotate-logs.sh
# Keeps app.log + logs/ for 7 days. Truncates app.log in place so Java
# does not keep holding deleted-file space.

set -eu

APP_HOME=/home/ruoyi
KEEP_DAYS=7
APP_LOG="$APP_HOME/app.log"
LOG_DIR="$APP_HOME/logs"
RUN_LOG="$APP_HOME/rotate-logs.log"

log() {
  echo "$(date '+%F %T') $*" >> "$RUN_LOG"
}

rotate_app_log() {
  if [ ! -f "$APP_LOG" ]; then
    return
  fi
  size="$(wc -c < "$APP_LOG" 2>/dev/null || echo 0)"
  stamp="$(date '+%Y%m%d')"
  archived="$APP_HOME/app.log.$stamp"
  # Huge file: do not copy (would fill the disk). Truncate only.
  if [ "$size" -gt 524288000 ]; then
    : > "$APP_LOG"
    log "truncated $APP_LOG size=$size (skip archive, >500MB)"
    return
  fi
  if [ "$size" -gt 0 ]; then
    cp -f "$APP_LOG" "$archived"
    : > "$APP_LOG"
    gzip -f "$archived" 2>/dev/null || true
    log "rotated $APP_LOG size=$size -> ${archived}.gz"
  fi
}

rotate_app_log

find "$APP_HOME" -maxdepth 1 \( -name 'app.log.*' -o -name 'app.log.*.gz' \) -mtime +"$KEEP_DAYS" -type f -print -delete >> "$RUN_LOG" 2>&1 || true

if [ -d "$LOG_DIR" ]; then
  find "$LOG_DIR" -type f \( -name '*.log' -o -name '*.gz' \) -mtime +"$KEEP_DAYS" -print -delete >> "$RUN_LOG" 2>&1 || true
fi

NGINX_LOG=/www/wwwlogs/api.rgoslz.com.log
if [ -f "$NGINX_LOG" ]; then
  nsize="$(wc -c < "$NGINX_LOG" 2>/dev/null || echo 0)"
  if [ "$nsize" -gt 524288000 ]; then
    : > "$NGINX_LOG"
    log "truncated $NGINX_LOG size=$nsize"
  fi
fi

# Keep rotate-logs.log itself small
if [ -f "$RUN_LOG" ] && [ "$(wc -c < "$RUN_LOG")" -gt 1048576 ]; then
  tail -n 200 "$RUN_LOG" > "$RUN_LOG.tmp" && mv -f "$RUN_LOG.tmp" "$RUN_LOG"
fi
