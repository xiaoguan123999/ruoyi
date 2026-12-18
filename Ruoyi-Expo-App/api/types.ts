export type AjaxResult<T = unknown> = {
  code: number;
  msg: string;
  data?: T;
  token?: string;
  img?: string;
  /** App 验证码明文（/app/auth/captcha） */
  text?: string;
  uuid?: string;
  captchaEnabled?: boolean;
  captchaOnOff?: boolean;
  user?: T;
  roles?: string[];
  permissions?: string[];
  rows?: unknown[];
  total?: number;
};

export type RuoyiUser = {
  userId: number;
  userName: string;
  nickName?: string;
  realName?: string;
  idCard?: string;
  avatar?: string;
  phone?: string;
  inviteCode?: string;
  kycStatus?: string;
  levelId?: number;
  levelName?: string;
  usdtAvailable?: number;
  cnyAvailable?: number;
  cnyFrozen?: number;
  teamCount?: number;
  cnyProductIncome?: number;
  usdtProductIncome?: number;
  cnyAssistValue?: number;
  usdtAssistValue?: number;
  /** 兼容旧单值，等同 cnyProductIncome */
  productIncome?: number;
  /** 兼容旧单值，等同 cnyAssistValue */
  assistValue?: number;
  status?: string;
  /** 提现状态 0正常 1禁止 */
  withdrawStatus?: string;
  /** 是否已设置支付密码 */
  hasPayPassword?: boolean;
};

export type LoginBody = {
  username: string;
  password: string;
  code?: string;
  uuid?: string;
};

export type AppLoginBody = {
  phone: string;
  password: string;
  code: string;
  uuid: string;
};

export type AppRegisterBody = {
  phone: string;
  password: string;
  code: string;
  uuid: string;
  inviteCode?: string;
  /** 交易密码 */
  payPassword?: string;
};

export type AppMember = {
  memberId: number;
  phone: string;
  realName?: string;
  idCard?: string;
  inviteCode?: string;
  kycStatus?: string;
  levelId?: number;
  levelName?: string;
  usdtAvailable?: number;
  cnyAvailable?: number;
  cnyFrozen?: number;
  teamCount?: number;
  cnyProductIncome?: number;
  usdtProductIncome?: number;
  cnyAssistValue?: number;
  usdtAssistValue?: number;
  productIncome?: number;
  assistValue?: number;
  status?: string;
  /** 提现状态 0正常 1禁止 */
  withdrawStatus?: string;
  /** 是否已设置支付密码 */
  hasPayPassword?: boolean;
};

export type AppTeamLevelStats = {
  register: number;
  active: number;
  subscribeUsd: number;
  subscribeCny: number;
  rechargeUsd: number;
  rechargeCny: number;
};

export type AppTeamLevelNo = 1 | 2 | 3 | 4 | 5 | 6 | 7;

export type AppTeamSummary = Record<`level${AppTeamLevelNo}`, AppTeamLevelStats>;

export type AppTeamMemberItem = {
  memberId?: number;
  name: string;
  phone: string;
  usd: number;
  cny: number;
};

export type AppTeamMembersByLevel = Record<AppTeamLevelNo, AppTeamMemberItem[]>;

export type AppTeamView = {
  summary: AppTeamSummary;
  members: AppTeamMembersByLevel;
  /** GET /app/team data 根上的已通过充值汇总 */
  deposit: AppTeamDepositSummary;
};

/** GET /app/team data 根字段，仅已通过充值 */
export type AppTeamDepositSummary = {
  selfDepositAmountCny: number;
  selfDepositAmountUsdt: number;
  downlineDepositAmountCny: number;
  downlineDepositAmountUsdt: number;
  /** 本人 + 下级；会员等级页「团队充值金额」用这个 */
  totalDepositAmountCny: number;
  totalDepositAmountUsdt: number;
};

export type AppAmountBody = {
  amount?: number;
  currency?: string;
  productId?: number;
  /** 已保存的收款账户ID，提现时可传 */
  accountId?: number;
  accountInfo?: string;
  remark?: string;
  googleCode?: string;
};

/** GET /app/withdraw/config */
export type AppWithdrawConfig = {
  minCny: number;
  maxCny: number;
  minUsdt: number;
  maxUsdt: number;
  usdtEnabled: boolean;
  /** 手续费百分比，3 表示 3% */
  feeRate: number;
  productWalletType?: string;
  promoWalletType?: string;
  /** 当前会员是否禁止提现 */
  withdrawForbidden?: boolean;
};

/** 收款账户类型 */
export type AppPayAccountType = 'USDT' | 'BANK' | 'ALIPAY';

/** 会员收款账户 */
export type AppPayAccount = {
  accountId: number;
  accountType: AppPayAccountType;
  /** 户名（银行卡/支付宝） */
  accountName?: string;
  /** 卡号 / 支付宝账号 / USDT 地址 */
  accountNo: string;
  bankName?: string;
  /** USDT 网络，如 TRC20 / BEP20 */
  network?: string;
  /** 是否默认 1是 */
  isDefault?: string;
  status?: string;
  phone?: string;
  remark?: string;
};

export type AppPayAccountBody = {
  accountType: AppPayAccountType;
  accountName?: string;
  accountNo: string;
  bankName?: string;
  network?: string;
  isDefault?: string;
  remark?: string;
};

export type AppSubscribeBody = {
  productId: number;
  currency: 'CNY' | 'USDT';
  /** 交易密码 */
  payPassword: string;
  /** 认购份数，默认 1；上限由后端校验 */
  quantity?: number;
};

export type AppProduct = {
  productId: number;
  productName: string;
  nameEn?: string;
  /** 兼容旧字段 */
  price?: number;
  priceCny?: number;
  priceUsdt?: number;
  currency?: string;
  dailyRebate?: number;
  dailyRebateCny?: number;
  dailyRebateUsdt?: number;
  durationDays?: number;
  remark?: string;
  status?: string;
  sort?: number;
  withdrawRequired?: string;
  seriesId?: number;
  categoryId?: number;
  categoryName?: string;
  coverUrl?: string;
  /** 风险等级 */
  riskLevel?: string;
  /** 收益发放方式 */
  payoutMethod?: string;
  /** 是否已开售，未开售不可进详情 */
  onSaleFlag?: boolean;
  /** 跳过二级页：列表直购 */
  skipDetail?: string;
  skipDetailFlag?: boolean;
  /** 产品接口不再下发，认购前不展示 */
  unlockRuleText?: string;
  layoutType?: string;
  templateCode?: string;
  theme?: string;
  badgeText?: string;
  cardNo?: string;
  ctaText?: string;
  /** 序号/英文名强调色，空则跟 theme */
  accentColor?: string;
  titleColor?: string;
  remarkColor?: string;
  labelColor?: string;
  valueColor?: string;
  unitColor?: string;
  btnColor?: string;
  btnTextColor?: string;
  mainAmountDisplay?: string;
  /** REBATE / ASSIST */
  bizMode?: string;
  assistValueCny?: number;
  assistValueUsdt?: number;
  principalReturnDays?: number;
  metrics?: Array<{ label?: string; display?: string; source?: string; customText?: string }>;
};

/** GET /app/product/series */
export type AppProductSeries = {
  seriesId: number;
  seriesName: string;
  coverUrl?: string;
  sort?: number;
  defaultLayoutType?: string;
  /** 列表顶部说明 */
  remark?: string;
};

export type AppWallet = {
  usdtAvailable: number;
  cnyAvailable: number;
  cnyFrozen: number;
  cnyProductIncome: number;
  usdtProductIncome: number;
  /** 推广收益（接口字段名仍为 *AssistValue，实际是 PROMO） */
  cnyAssistValue: number;
  usdtAssistValue: number;
  /** 助力钱包 ASSIST */
  cnyAssistWallet: number;
  usdtAssistWallet: number;
};

/** GET /app/wallet/exchange/config */
export type AppWalletExchangeConfig = {
  usdtToCny: number;
  productCny: number;
  productUsdt: number;
  promoCny: number;
  promoUsdt: number;
};

/** POST /app/wallet/exchange */
export type AppWalletExchangeBody = {
  typeCode: 'PRODUCT' | 'PROMO';
  fromCurrency: 'CNY' | 'USDT';
  amount: number;
  payPassword: string;
};

export type AppWalletExchangeResult = {
  typeCode: string;
  fromCurrency: string;
  toCurrency: string;
  fromAmount: number;
  toAmount: number;
  usdtToCny: number;
};

export type AppCheckinRecord = {
  checkinId?: number;
  checkinDate: string;
  amount?: number;
};

export type AppCheckinPrizeRule = {
  days: number;
  name: string;
  rate: number;
  enabled: boolean;
};

export type AppCheckinRule = {
  amount: number;
  oncePerDay: boolean;
  prizes: AppCheckinPrizeRule[];
};

/** GET /app/checkin/info */
export type AppCheckinInfo = {
  checkinId?: number;
  checkinDate?: string;
  amount: number;
  currency: string;
  streakDays: number;
  checkedToday: boolean;
  rule: AppCheckinRule;
  /** 后台/接口下发的规则全文；有则优先展示 */
  ruleText?: string;
  prizeDrawn?: boolean;
  prizeWon?: boolean;
  prizeName?: string;
  prizeDays?: number;
};

export type AppOrderRecord = {
  orderId: number;
  /** 对外订单号 */
  orderNo?: string;
  productId?: number;
  productName: string;
  planName?: string;
  amount: number;
  currency: string;
  /** 这单总份数 */
  quantity: number;
  /** 已激活份数 */
  activatedQty: number;
  status: string;
  statusLabel: '进行中' | '已到期' | string;
  /** 0 一份都没激活，1 至少一份已激活；不要用 status */
  activateStatus: string;
  incomeReady: boolean;
  incomeStartTime?: string;
  activateLabel: string;
  createTime: string;
  /** CREDIT / ACCUMULATE / PROTECT */
  incomeMode?: string;
  /** PROTECT：保护天数 N */
  protectDays?: number;
  /** ACCUMULATE：累计周期 */
  accumulateCycleDays?: number;
  accumulateDays?: number;
  accumulatePaused?: boolean;
  /** PROTECT：false 保护期内不展示累计；true 才出累计模块 */
  accumulateVisible?: boolean;
  accumulatedAmount?: number;
  relatedProductName?: string;
  relatedProductOwned?: boolean;
  relatedActivatedQty?: number;
  relatedSlotsAvailable?: number;
  settleableShares?: number;
  unlockDirectQty?: number;
  unlockDirectHave?: number;
  /** 仅订单为 true 时展示一拖二；产品接口恒为 false */
  showUnlock?: boolean;
  /** 说明文案，后台产品有则用后台的 */
  unlockRuleText?: string;
  /** 全部激活所需直推份数 */
  unlockNeedQty?: number;
  /** 还差几份 */
  unlockRemainQty?: number;
  /** true：未激活不发日返；false：保护期，只展示进度 */
  incomeNeedsUnlock?: boolean;
  /** ACCUMULATE：是否可手动结算；PROTECT 应为 false */
  canSettleAccumulate?: boolean;
};

export type AppFundRecord = {
  id: string;
  title: string;
  /** 申请金额 */
  amount: number;
  /** 手续费（提现记录） */
  feeAmount?: number;
  /** 到账金额（提现记录） */
  arrivalAmount?: number;
  /** 后台审核备注（提现失败时展示） */
  remark?: string;
  currency: string;
  status: string;
  createTime: string;
};

/** 充值余额 Tab 用的钱包流水 */
export type AppWalletLogItem = {
  id: string;
  title: string;
  remark?: string;
  amount: number;
  currency: string;
  createTime: string;
};

export type AppKycBody = {
  realName: string;
  idCard: string;
};

/** 实名奖励币种 */
export type KycRewardCurrency = 'CNY' | 'USDT';

/** GET /app/kyc/reward（别名 /app/promo） */
export type AppKycRewardInfo = {
  kycRewardCny: number;
  kycRewardUsdt: number;
  kycRewardClaimable: boolean;
  kycRewardClaimed: boolean;
  claimedCurrency?: KycRewardCurrency;
  claimedAmount?: number;
};

/** POST /app/kyc/reward 领取结果 */
export type AppKycRewardClaimResult = {
  currency: KycRewardCurrency;
  amount: number;
  message: string;
};

export type AppPasswordBody = {
  oldPassword: string;
  newPassword: string;
  confirmPassword: string;
};

/** POST /app/payPassword — 设置或修改支付密码 */
export type AppPayPasswordBody = {
  /** 已设置过则必填 */
  oldPassword?: string;
  newPassword: string;
  confirmPassword?: string;
};

export type AppLevel = {
  levelId: number;
  levelName: string;
  minRechargeCny: number;
  minRechargeUsdt: number;
  minValidMembers: number;
  /** 团队要求文案，如「一级内」 */
  teamDepth?: string;
  /** 最低团队业绩 */
  minTeamPerfCny?: number;
  minTeamPerfUsdt?: number;
  /** 团队累计充值金额（等级表「充值金额」列） */
  minTeamRechargeCny?: number;
  minTeamRechargeUsdt?: number;
  rewardCny?: number;
  rewardUsdt?: number;
  sort?: number;
  status?: string;
  remark?: string;
};

export type AppLevelCurrent = {
  levelId?: number;
  levelName?: string;
};

export type AppLevelRewardClaimPolicy = 'ONE' | 'ALL';

export type AppLevelRewardOption = {
  currency: KycRewardCurrency;
  amount: number;
};

/** GET /app/levelReward/claimable items，与 GET /app/levels 的 claimable 同结构 */
export type AppLevelRewardClaimableItem = {
  levelId: number;
  levelName: string;
  claimPolicy: AppLevelRewardClaimPolicy;
  walletTypeCode: string;
  options: AppLevelRewardOption[];
  claimedCurrencies: string[];
};

export type AppLevelRewardClaimResult = {
  levelId: number;
  levelName: string;
  currency: KycRewardCurrency;
  amount: number;
  walletTypeCode: string;
  message: string;
};

export type AppLevelsView = {
  current: AppLevelCurrent;
  levels: AppLevel[];
  claimable: AppLevelRewardClaimableItem[];
  /** 表格上方注释；接口 hint / note 同值 */
  hint?: string;
  /** 规则说明弹窗文案 */
  ruleText?: string;
};

export type AppInviteInfo = {
  inviteCode: string;
  inviteUrl?: string;
  qrCode?: string;
  inviteCount?: number;
  /** 邀请规则说明全文 */
  ruleText?: string;
};

export type AppVideoCarouselItem = {
  id: string;
  /** 标题（可能为空） */
  title?: string;
  /** 视频播放地址（可能为空，当前首页做封面预览即可） */
  videoUrl?: string;
  /** 轮播封面/海报图地址 */
  coverUrl?: string;
  /** 排序，越小越靠前 */
  sort: number;
};

export type AppNoticeType = '1' | '2';

export type AppNotice = {
  id: string;
  title: string;
  createTime: string;
  noticeType?: AppNoticeType;
  content?: string;
  contentHtml?: string;
};

export type AppNoticeDetail = AppNotice & {
  content: string;
  contentHtml: string;
};

export type AppOverviewItem = {
  id: string;
  itemKey: string;
  title: string;
  displayValue: string;
  statusText: string;
  statusColor: string;
  /** 后台配置的远程图；为空时用本地兜底图 */
  imageUrl?: string;
  imageFallback: number;
  sort: number;
};

/** GET/POST /app/version/latest — 免登录 */
export type AppVersion = {
  id: number;
  platform: string;
  version: string;
  downloadUrl: string;
  description: string;
  forceUpdate: boolean;
  isLatest: boolean;
  isEnabled: boolean;
};

export type AppAbout = {
  mode: 'TEXT' | 'PDF';
  title: string;
  subtitle: string;
  content: string;
  imageUrl?: string;
  pdfUrl?: string;
};

/** GET /app/service — 客服中心 */
export type AppServiceChannelType = 'PHONE' | 'WECHAT' | 'TELEGRAM' | 'QQ' | 'LINK' | 'QR';

export type AppServiceChannel = {
  channelId: number;
  channelType: AppServiceChannelType | string;
  name: string;
  value?: string;
  linkUrl?: string;
  qrUrl?: string;
  remark?: string;
  sort: number;
};

export type AppServiceCenter = {
  title: string;
  workTime: string;
  hint: string;
  channels: AppServiceChannel[];
};

export type AppGroupChatItem = {
  id: string;
  title: string;
  hint: string;
  /** 二维码图片地址，或可编码进二维码的链接 */
  qrUrl?: string;
  remark?: string;
  sort: number;
};

export type AppNewsItem = {
  id: string;
  title: string;
  summary: string;
  coverUrl?: string;
  publishDate: string;
  sort: number;
};

export type AppNewsDetail = AppNewsItem & {
  content: string;
};

/** GET /app/pay/channels 场景 */
export type AppPayScene = 'alipay' | 'wechat' | 'union' | 'usdt';

/** GET /app/pay/channels */
export type AppPayChannel = {
  channelCode: string;
  name: string;
  scene: string;
  fulfillType?: string;
  providerCode?: string;
  providerName?: string;
  currency?: string;
  minAmount?: number;
  maxAmount?: number;
  mock?: boolean;
};

/** GET /app/recharge/methods */
export type AppRechargeFulfillType = 'ONLINE' | 'CHAIN';

export type AppRechargeMethod = {
  methodId?: number;
  methodCode: string;
  label: string;
  iconUrl?: string;
  isCs?: boolean;
  sortOrder?: number;
};



/** POST /app/pay/deposit */
export type AppPayDepositBody = {
  amount: number;
  scene?: string;
  channelCode?: string;
  returnUrl?: string;
};

export type AppPayDeposit = {
  outTradeNo: string;
  rechargeId?: number;
  payUrl: string;
  payType?: string;
  amount: number;
  currency?: string;
  channelCode?: string;
  channelName?: string;
  providerCode?: string;
  mock?: boolean;
  expireTime?: string;
};

/** GET /app/pay/order  status 0待付 1成功 2失败 3关闭 */
export type AppPayOrder = {
  outTradeNo: string;
  status: string;
  amount?: number;
  currency?: string;
  payUrl?: string;
  channelName?: string;
  expireTime?: string;
};

/** GET /app/chain/deposit/config — 用 networks[] 切换，顶层字段仅兼容（优先 TRC20） */
export type AppChainAddressSource = 'SYSTEM' | 'TEAM';
export type AppChainNetworkCode = 'TRC20' | 'BEP20';

export type AppChainDepositNetwork = {
  network: AppChainNetworkCode;
  name: string;
  enabled: boolean;
  /** 当前用户该网络应转入的地址，勿写死系统地址 */
  address: string;
  addressSource?: AppChainAddressSource;
  contractAddress: string;
  decimals: number;
};

export type AppChainDepositConfig = {
  /** false 时隐藏整个链上入口 */
  enabled: boolean;
  networks: AppChainDepositNetwork[];
  minAmount?: number;
  maxAmount?: number;
  expireMinutes?: number;
  hint: string;
};

/** POST /app/chain/deposit、GET /app/chain/deposit/order */
export type AppChainDepositOrder = {
  outTradeNo: string;
  network: AppChainNetworkCode;
  /** 下单时再解析一次，二维码/复制只用这一条 */
  address: string;
  addressSource?: AppChainAddressSource;
  contractAddress?: string;
  /** 必须原样复制，4 位字符串，不要用 Number / payAmount */
  payAmountText: string;
  /** UTC 毫秒时间戳。倒计时 = expireAt - Date.now() */
  expireAt?: number;
  /** 2026-09-21T10:46:00.000Z */
  expireTimeUtc?: string;
  /** 这次响应时还剩多少秒，轮询以后端为准 */
  remainSeconds?: number;
  /** yyyy-MM-dd HH:mm:ss，仅展示，不算倒计时 */
  expireTime: string;
  status: string;
  hint?: string;
  amount?: number;
  currency?: string;
  txHash?: string;
};
