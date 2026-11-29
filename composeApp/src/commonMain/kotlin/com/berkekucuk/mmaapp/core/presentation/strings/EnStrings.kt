package com.berkekucuk.mmaapp.core.presentation.strings

import com.berkekucuk.mmaapp.core.presentation.AppLanguage
import com.berkekucuk.mmaapp.core.utils.AppError
import com.berkekucuk.mmaapp.domain.enums.ReportReason

val EnStrings = AppStrings(
    language = AppLanguage.EN,
    tabUpcoming = "Upcoming",
    tabCompleted = "Completed",
    toBeAnnounced = "TO BE ANNOUNCED",
    tba = "tba",
    liveEvent = "Live Event",
    selectYear = "Select Year",
    contentDescriptionFlag = "Flag",
    contentDescriptionInfo = "Information",
    contentDescriptionWin = "Win",
    contentDescriptionLoss = "Loss",
    eventDetailsFallback = "Event Details",
    contentDescriptionBack = "Back",
    tabMainCard = "Main Card",
    tabPrelims = "Prelims",
    emptyMainCardFights = "No main card fights available",
    emptyPrelimFights = "No prelim fights available",
    tabFight = "Fight",
    tabFightCareer = "Career",
    radarLabelSubAvg = "Sub. Att. Avg.",
    radarLabelSlpm = "SLpM (Str/Min)",
    radarLabelStrAcc = "Str. Acc. %",
    radarLabelStrDef = "Str. Def. %",
    radarLabelTdAvg = "TD Avg.",
    radarLabelTdAcc = "TD Acc. %",
    radarLabelTdDef = "TD Def. %",
    fightDetailLabelAge = "Age at Fight",
    fightDetailLabelHeight = "Height",
    fightDetailLabelReach = "Reach",
    fightDetailLabelOdds = "Odds",
    fightOddsKoTko = "KO/TKO",
    fightOddsSubmission = "Submission",
    fightOddsDecision = "Decision",
    fightOddsRoundMethod = { round, method -> "Round $round · $method" },
    fightOddsRound = { round -> "Round $round" },
    predictionAnyOption = "Any",
    predictionMatchResult = "Fight Result",
    predictionMethodLabel = "Method",
    predictionRoundLabel = "Round",
    fightOddsNotAnnounced = "Method and round odds haven't been released yet.",
    fightDetailLabelRecord = "Record After Fight",
    fightDetailLabelRoundsFormat = "Format",
    fightDetailLabelRoundSummary = "Time",
    fightDetailLabelReferee = "Referee",
    statsStrikingHeader = "SIGNIFICANT STRIKES",
    statsLandedPerMin = "LANDED PER MIN",
    statsSignificantStrikes = "ACCURACY",
    statsAbsorbedPerMin = "ABSORBED PER MIN",
    statsDefense = "DEFENSE",
    statsGrapplingHeader = "GRAPPLING",
    statsTakedownAvg = "TAKEDOWN AVG.",
    statsTakedownAccuracy = "TAKEDOWN ACCURACY",
    statsTakedownDefense = "TAKEDOWN DEFENSE",
    statsSubmissionAvg = "SUBMISSION ATTEMPTS AVG.",
    statsFinishesHeader = "WIN & FINISH RATES",
    statsWinRate = "WIN RATE",
    statsKoTkoRate = "KO/TKO RATE",
    statsSubmissionRate = "SUBMISSION RATE",
    roundTotal = "Total",
    roundPrefix = { "R$it" },
    matchStatsTitle = "Stats",
    matchStatsKnockdowns = "Knockdowns",
    matchStatsSigStrikes = "Sig. Strikes",
    matchStatsTotalStrikes = "Total Strikes",
    matchStatsTakedowns = "Takedowns",
    matchStatsControlTime = "Control Time",
    matchStatsSubAttempts = "Submission Attempts",
    matchStatsReversals = "Reversals",
    matchStatsByTarget = "Strikes by Target",
    matchStatsByPosition = "Strikes by Position",
    matchStatsHead = "Head",
    matchStatsBody = "Body",
    matchStatsLeg = "Leg",
    matchStatsDistance = "Distance",
    matchStatsClinch = "Clinch",
    matchStatsGround = "Ground",
    heightCm = { "$it cm" },
    rankingsTitle = "Rankings",
    tabMens = "Men's",
    tabWomens = "Women's",
    rankingsChampionRankLabel = "C",
    tabOverview = "Overview",
    tabFights = "Fights",
    fighterDetailLabelWeightClass = "Weight Class",
    fighterDetailLabelKoTkoRate = "KO/TKO Rate",
    fighterDetailLabelSubRate = "Submission Rate",
    fighterDetailLabelHeight = "Height",
    fighterDetailLabelReach = "Reach",
    fighterDetailLabelAge = "Age",
    fighterDetailLabelDateOfBirth = "Date of Birth",
    fighterDetailLabelBorn = "Born",
    fighterDetailLabelFightingOutOf = "Fighting Out Of",
    fighterDetailValueUnavailable = "—",
    fighterDetailRecordWins = "Wins",
    fighterDetailRecordLosses = "Losses",
    fighterDetailRecordDraws = "Draws",
    fighterDetailResultWin = "W",
    fighterDetailResultLoss = "L",
    fighterDetailResultDraw = "D",
    fighterDetailResultNoContest = "NC",
    fighterDetailResultPending = "–",
    profileSignOut = "Sign Out",
    profileSignOutConfirm = "Are you sure you want to sign out?",
    profileTabOverview = "Overview",
    profileTabPredictions = "Predictions",
    percentValue = { value -> "$value%" },
    profileCorrectPredictions = "Correct Picks",
    profileAccuracy = "Accuracy",
    emptyPredictionList = "No predictions made yet.",
    emptyInteractionList = "No items added yet.",
    profileFavoriteFighters = "Favorite Fighters",
    profileGoatFighters = "Goat List",
    profileHatedFighters = "Hated Fighters",
    profileJoinedDate = { date -> "Joined $date" },
    profileEditTitle = "Edit Profile",
    profileEditPersonalInfo = "Personal Information",
    profileEditEmail = "Email",
    profileEditFullName = "Name",
    profileEditUsernameLabel = "Username",
    profileEditSaveChanges = "Save",
    profileEditDeleteAccount = "Delete Account",
    profileEditDeleteAccountTitle = "Delete Account",
    profileEditDeleteAccountConfirm = "Are you sure you want to delete your account? This action cannot be undone and all your data will be permanently removed.",
    reportUserTitle = "Report",
    reportUserSubmit = "Submit",
    reportReasonDisplayName = { reason ->
        when (reason) {
            ReportReason.INAPPROPRIATE_PROFILE_PICTURE -> "Inappropriate profile picture"
            ReportReason.INAPPROPRIATE_USERNAME -> "Inappropriate username"
            ReportReason.SPAM_OR_BOT -> "Spam or bot"
            ReportReason.ABUSIVE_OR_HARASSING_BEHAVIOR -> "Abusive or harassing behavior"
            ReportReason.HATE_SPEECH -> "Hate speech"
            ReportReason.INAPPROPRIATE_CONTENT -> "Inappropriate content"
            ReportReason.OTHER -> "Other"
        }
    },
    blockUserTitle = "Block",
    blockUserConfirm = "Are you sure you want to block this user? You will no longer see their profile.",
    fighterSearchPlaceholder = "Search fighters...",
    fighterSearchEmpty = "No fighters found",
    userSearchPlaceholder = "Search users...",
    userSearchEmpty = "No users found",
    retry = "Retry",
    dialogAccept = "Accept",
    dialogCancel = "Cancel",
    fightReminderDialogTitle = "Turn on reminder for this fight",
    fightReminderDialogMessage = "We'll send you a notification right before the fight starts.",
    fightReminderRemoveDialogTitle = "Turn off reminder for this fight",
    notificationPermissionSettingsTitle = "Notification Permissions",
    notificationPermissionSettingsMessage = "Please enable notifications in your device settings.",
    fullScreenIntentSettingsTitle = "Alarm Permission Required",
    fullScreenIntentSettingsMessage = "Please enable full-screen alert permission in your device settings.",
    settingsTitle = "Settings",
    settingsSectionLanguage = "Language",
    settingsSectionMeasurements = "Measurements",
    settingsSectionOdds = "Odds Format",
    settingsSectionTheme = "Theme",
    settingsThemeLight = "Light Mode",
    settingsThemeDark = "Dark Mode",
    settingsSectionBlockedUsers = "Blocked Users",
    settingsSectionBlockedUsersSub = "Manage blocked accounts",
    unblockUser = "Unblock",
    blockedUsersEmpty = "No blocked users.",
    menuSignInPrompt = "Follow your favorite fighters, earn points with predictions and get real-time event notifications.",
    menuTitle = "Menu",
    menuItemLeaderboard = "Leaderboard",
    menuItemNotifications = "Notifications",
    menuItemSettings = "Settings",
    menuItemRateApp = "Rate Us",
    menuItemContact = "Support & Feedback",
    menuItemFollowUs = "Follow Us",
    menuSignInButton = "Sign in",
    menuSignInTerms = "By signing in, you accept our Terms of Service and Privacy Policy.",
    menuSignInPrivacyPolicy = "Privacy Policy",
    menuSignInTermsOfService = "Terms of Service",
    privacyPolicyUrl = "https://clinchmobile.app/en/privacy/",
    termsOfServiceUrl = "https://clinchmobile.app/en/terms/",
    menuProfileSettings = "Profile Settings",
    menuSignInWithGoogle = "Sign in with Google",
    menuSignInWithApple = "Sign in with Apple",
    signInSuccess = "Signed in successfully",
    menuNotificationsDisabled = "You have disabled Notifications",
    menuNotificationsEnabled = "Enabled",
    navEvents = "Events",
    navFeed = "Feed",
    navLeaderboard = "Leaders",
    feed = FeedStrings(
        title = "Feed",
        detailTitle = "Post",
        edit = "Edit",
        editTitle = "Edit Post",
        editSave = "Save",
        editTitleTr = "Title (Turkish)",
        editSummaryTr = "Summary (Turkish)",
        editTitleEn = "Title (English)",
        editSummaryEn = "Summary (English)",
        deleteTitle = "Delete Post",
        deleteConfirm = "This post and all its comments will be permanently deleted. Are you sure?",
        viewOnXWithUsername = { username -> "View on X: $username" },
        playVideo = "Play video",
    ),
    navRankings = "Rankings",
    navMenu = "Menu",
    weightClassDisplayName = { id ->
        when (id.uppercase()) {
            "SW" -> "Women's Strawweight"
            "FLW" -> "Flyweight"
            "W_FLW" -> "Women's Flyweight"
            "BW" -> "Bantamweight"
            "W_BW" -> "Women's Bantamweight"
            "FW" -> "Featherweight"
            "W_FW" -> "Women's Featherweight"
            "LW" -> "Lightweight"
            "WW" -> "Welterweight"
            "MW" -> "Middleweight"
            "LHW" -> "Light Heavyweight"
            "HW" -> "Heavyweight"
            "CW" -> "Catchweight"
            "OW" -> "Openweight"
            "MENS_P4P" -> "Men's Pound-for-Pound"
            "WOMENS_P4P" -> "Women's Pound-for-Pound"
            else -> id
        }
    },
    toUpperCase = { it.uppercase() },
    predictionQuestionTitle = "Who will win?",
    predictionConfirmTitle = "Lock in Prediction",
    predictionConfirmMessage = { name -> "Confirm $name? Once locked, it cannot be changed." },
    predictionPotentialPoints = { points -> "If you're right, you'll earn $points points." },
    predictionPointsFormula = { odds -> "Points: odds $odds × 10" },
    predictionNoPointLoss = "You don't lose points for wrong predictions.",
    leaderboardInfoTitle = "Score System",
    leaderboardInfoItems = listOf(
        "For every fight you predict correctly, you earn points equal to the odds at the time of your prediction × 10.",
        "For example, a correct pick at 1.50 odds earns 15 points, and a correct pick at 3.00 odds earns 30 points.",
        "You don't lose points for wrong predictions.",
    ),
    leaderboardInfoClose = "Close",
    tabOverall = "Overall",
    tabWeekly = "Weekly",
    notificationChannelName = "Fight Reminder",
    notificationChannelDescription = "Get notified before fights start.",
    commonRemove = "Remove",
    commonDelete = "Delete",
    commonCancel = "Cancel",
    profileRemoveFighterConfirm = { name -> "Remove $name from your list?" },
    interactionLimitReachedTitle = "Limit Reached",
    interactionLimitReachedText = "You can add a maximum of 5 fighters to this list.",
    dialogOkay = "Okay",
    mapError = { error ->
        when (error) {
            AppError.NETWORK -> "No internet connection."
            AppError.SERVER_ERROR -> "A server error occurred."
            AppError.UNAUTHENTICATED -> "Please sign in to use this feature."
            AppError.ALREADY_EXISTS -> "This record already exists."
            AppError.FIGHTER_ALREADY_IN_LIST -> "This fighter is already in your list."
            AppError.ALREADY_PREDICTED -> "You have already made a prediction for this fight."
            AppError.USERNAME_TAKEN -> "This username is already taken."
            AppError.EMPTY_USERNAME -> "Username cannot be empty."
            AppError.INVALID_USERNAME -> "Username can only contain a-z, 0-9, _, and dots."
            AppError.USERNAME_TOO_SHORT -> "Username must be at least 3 characters."
            AppError.USERNAME_TOO_LONG -> "Username cannot exceed 20 characters."
            AppError.EMPTY_FULLNAME -> "Name cannot be empty."
            AppError.FULLNAME_TOO_SHORT -> "Name must be at least 3 characters."
            AppError.FULLNAME_TOO_LONG -> "Name cannot exceed 50 characters."
            AppError.ODDS_NOT_PUBLISHED -> "Odds pending. Predictions opening soon."
            AppError.EVENT_OVER -> "Event already over."
            AppError.FIGHT_OVER -> "Fight already over."
            AppError.FIGHT_PENDING -> "Result pending. Predictions locked."
            AppError.ALREADY_REPORTED -> "You have already reported this user."
            AppError.COMMENT_RATE_LIMITED -> "You are commenting too fast. Please wait a moment."
            AppError.INVALID_COMMENT -> "Comments must be between 1 and 500 characters."
            AppError.COMMENT_NOT_FOUND -> "This comment is no longer available."
            AppError.NOT_AUTHORIZED -> "You don't have permission to do this."
            AppError.COMMENT_BANNED -> "You are banned from commenting."
            AppError.BAN_NOT_FOUND -> "This user has no ban in this scope."
            AppError.UNKNOWN -> "Something went wrong."
            else -> null
        }
    },
    updateForceTitle = "Update Required",
    updateForceMessage = "To continue using Clinch, please update to the latest version.",
    updateFlexibleTitle = "Update Available",
    updateFlexibleMessage = "An update for Clinch is available with new features and improvements.",
    updateButton = "Update",
    updateLaterButton = "Later",
    alarmFightTime = "FIGHT STARTING! 🔥",
    alarmDismiss = "DISMISS",
    notificationTypeTitle = "Reminder Type",
    notificationTypeMessage = "We'll send you a reminder right before the fight starts. Please select your notification type:\n\nNote: Please make sure your phone's media/alarm volume is turned up to hear the alarm.",
    notificationTypeRegular = "Notification",
    notificationTypeAlarm = "Alarm",
    titleFightUndisputed = { weightClass -> if (weightClass.isNotBlank()) "$weightClass Title Bout 🏆" else "Title Bout 🏆" },
    titleFightInterim = { weightClass -> if (weightClass.isNotBlank()) "Interim $weightClass Title Bout 🏆" else "Interim Title Bout 🏆" },
    commentsTitle = "Comments",
    commentsEmpty = "No comments yet. Be the first to comment!",
    commentReply = "Reply",
    commentReplyingTo = { username -> "Replying to @$username" },
    commentViewReplies = { count -> if (count == 1) "View 1 reply" else "View $count replies" },
    commentHideReplies = "Hide replies",
    commentInputPlaceholder = "Write a comment...",
    commentLoginRequired = "Sign in to join the conversation.",
    commentDeleteTitle = "Delete Comment",
    commentDeleteConfirm = "Are you sure you want to delete this comment?",
    commentReported = "Thanks, your report has been received.",
    commentBan = "Ban",
    commentUnban = "Unban",
    commentBanTitle = "Ban User",
    commentUnbanTitle = "Remove Ban",
    commentBanConfirm = "This user will not be able to comment on any event.",
    commentUnbanConfirm = "This user will be able to comment again.",
    commentUserBanned = "User has been banned.",
    commentUserUnbanned = "Ban has been removed.",
    commentJustNow = "now",
    commentMinutesAgo = { minutes -> "${minutes}m" },
    commentHoursAgo = { hours -> "${hours}h" },
    commentDaysAgo = { days -> "${days}d" },
    contentDescriptionComments = "Comments",
    contentDescriptionEventPoster = "Event poster",
    contentDescriptionSendComment = "Send comment",
    contentDescriptionMoreOptions = "More options",
)
