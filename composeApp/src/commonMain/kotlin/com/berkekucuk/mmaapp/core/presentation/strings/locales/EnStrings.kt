package com.berkekucuk.mmaapp.core.presentation.strings.locales

import com.berkekucuk.mmaapp.core.presentation.preferences.AppLanguage
import com.berkekucuk.mmaapp.core.presentation.strings.AppStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.CommentStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.FeedStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.FightStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.FighterStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.MenuStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.NotificationStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.PredictionStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.ProfileStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.SendNotificationStrings
import com.berkekucuk.mmaapp.core.presentation.strings.groups.SettingsStrings
import com.berkekucuk.mmaapp.core.utils.AppError
import com.berkekucuk.mmaapp.domain.enums.NotificationTarget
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
    fight = FightStrings(
        radarLabelSubAvg = "Sub. Att. Avg.",
        radarLabelSlpm = "SLpM (Str/Min)",
        radarLabelStrAcc = "Str. Acc. %",
        radarLabelStrDef = "Str. Def. %",
        radarLabelTdAvg = "TD Avg.",
        radarLabelTdAcc = "TD Acc. %",
        radarLabelTdDef = "TD Def. %",
        detailLabelAge = "Age at Fight",
        detailLabelHeight = "Height",
        detailLabelReach = "Reach",
        detailLabelOdds = "Odds",
        oddsKoTko = "KO/TKO",
        oddsSubmission = "Submission",
        oddsDecision = "Decision",
        oddsRoundMethod = { round, method -> "Round $round · $method" },
        oddsRound = { round -> "Round $round" },
        oddsNotAnnounced = "Method and round odds haven't been released yet.",
        detailLabelRecord = "Record After Fight",
        detailLabelRank = "Rank",
        rankChampion = "Champion",
        detailLabelRoundsFormat = "Format",
        detailLabelRoundSummary = "Time",
        detailLabelReferee = "Referee",
        roundTotal = "Total",
        roundPrefix = { "R$it" },
        matchStatsTitle = "Stats",
        matchStatsKnockdowns = "Knockdowns",
        matchStatsSigStrikes = "Significant Strikes",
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
        reminderDialogTitle = "Turn on reminder for this fight",
        reminderDialogMessage = "We'll send you a notification right before the fight starts.",
        reminderRemoveDialogTitle = "Turn off reminder for this fight",
    ),
    prediction = PredictionStrings(
        anyOption = "Any",
        matchResult = "Fight Result",
        methodLabel = "Method",
        roundLabel = "Round",
        questionTitle = "Who will win?",
        confirmTitle = "Lock in Prediction",
        confirmMessage = { name -> "Confirm $name? Once locked, it cannot be changed." },
        potentialPoints = { points -> "If you're right, you'll earn $points points." },
        pointsFormula = { odds -> "Points: odds $odds × 10" },
        noPointLoss = "You don't lose points for wrong predictions.",
    ),
    fighter = FighterStrings(
        statsStrikingHeader = "Significant Strikes",
        statsLandedPerMin = "Landed per Min",
        statsSignificantStrikes = "Accuracy",
        statsAbsorbedPerMin = "Absorbed per Min",
        statsDefense = "Defense",
        statsGrapplingHeader = "Grappling",
        statsTakedownAvg = "Takedown Avg.",
        statsTakedownAccuracy = "Takedown Accuracy",
        statsTakedownDefense = "Takedown Defense",
        statsSubmissionAvg = "Submission Attempts Avg.",
        statsFinishesHeader = "Win & Finish Rates",
        statsWinRate = "Win Rate",
        statsKoTkoRate = "KO/TKO Rate",
        statsSubmissionRate = "Submission Rate",
        detailLabelWeightClass = "Weight Class",
        detailLabelKoTkoRate = "KO/TKO Rate",
        detailLabelSubRate = "Submission Rate",
        detailLabelHeight = "Height",
        detailLabelReach = "Reach",
        detailLabelAge = "Age",
        detailLabelDateOfBirth = "Date of Birth",
        detailLabelBorn = "Born",
        detailLabelFightingOutOf = "Fighting Out Of",
        detailValueUnavailable = "—",
        detailRecordWins = "Wins",
        detailRecordLosses = "Losses",
        detailRecordDraws = "Draws",
        detailResultWin = "W",
        detailResultLoss = "L",
        detailResultDraw = "D",
        detailResultNoContest = "NC",
        detailResultPending = "–",
        searchPlaceholder = "Search fighters...",
        searchEmpty = "No fighters found",
    ),
    heightCm = { "$it cm" },
    rankingsTitle = "Rankings",
    tabMens = "Men's",
    tabWomens = "Women's",
    rankingsChampionRankLabel = "C",
    tabOverview = "Overview",
    tabFights = "Fights",
    profile = ProfileStrings(
        signOut = "Sign Out",
        signOutConfirm = "Are you sure you want to sign out?",
        tabOverview = "Overview",
        tabPredictions = "Predictions",
        correctPredictions = "Correct Picks",
        accuracy = "Accuracy",
        favoriteFighters = "Favorite Fighters",
        goatFighters = "Goat List",
        hatedFighters = "Hated Fighters",
        joinedDate = { date -> "Joined $date" },
        editTitle = "Edit Profile",
        editPersonalInfo = "Personal Information",
        editEmail = "Email",
        editFullName = "Name",
        editUsernameLabel = "Username",
        editSaveChanges = "Save",
        editDeleteAccount = "Delete Account",
        editDeleteAccountTitle = "Delete Account",
        editDeleteAccountConfirm = "Are you sure you want to delete your account? This action cannot be undone and all your data will be permanently removed.",
        removeFighterConfirm = { name -> "Remove $name from your list?" },
        blockedByYou = "You blocked this user. You can unblock them in Settings > Blocked Users.",
    ),
    percentValue = { value -> "$value%" },
    emptyPredictionList = "No predictions made yet.",
    emptyInteractionList = "No items added yet.",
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
    userSearchPlaceholder = "Search users...",
    userSearchEmpty = "No users found",
    retry = "Retry",
    dialogAccept = "Accept",
    dialogCancel = "Cancel",
    notification = NotificationStrings(
        permissionSettingsTitle = "Notification Permissions",
        permissionSettingsMessage = "Please enable notifications in your device settings.",
        fullScreenIntentSettingsTitle = "Alarm Permission Required",
        fullScreenIntentSettingsMessage = "Please enable full-screen alert permission in your device settings.",
        channelName = "Fight Reminder",
        channelDescription = "Get notified before fights start.",
        alarmFightTime = "FIGHT STARTING! 🔥",
        alarmDismiss = "DISMISS",
        typeTitle = "Reminder Type",
        typeMessage = "We'll send you a reminder right before the fight starts. Please select your notification type:\n\nNote: Please make sure your phone's media/alarm volume is turned up to hear the alarm.",
        typeRegular = "Notification",
        typeAlarm = "Alarm",
    ),
    settings = SettingsStrings(
        title = "Settings",
        sectionLanguage = "Language",
        sectionMeasurements = "Measurements",
        sectionOdds = "Odds Format",
        sectionTheme = "Theme",
        themeLight = "Light Mode",
        themeDark = "Dark Mode",
        sectionBlockedUsers = "Blocked Users",
        sectionBlockedUsersSub = "Manage blocked accounts",
        version = { name -> "Version $name" },
        oddsDecimal = "Decimal",
        oddsAmerican = "American",
        measurementMetric = "Metric (cm)",
        measurementImperial = "Imperial (ft/in)",
    ),
    unblockUser = "Unblock",
    blockedUsersEmpty = "No blocked users.",
    blockedUser = "Blocked User",
    menu = MenuStrings(
        signInPrompt = "Follow your favorite fighters, earn points with predictions and get real-time event notifications.",
        title = "Menu",
        itemLeaderboard = "Leaderboard",
        itemNotifications = "Notifications",
        itemSettings = "Settings",
        itemRateApp = "Rate Us",
        itemContact = "Support & Feedback",
        itemFollowUs = "Follow Us",
        signInButton = "Sign in",
        signInTerms = "By signing in, you accept our Terms of Service and Privacy Policy.",
        signInPrivacyPolicy = "Privacy Policy",
        signInTermsOfService = "Terms of Service",
        profileSettings = "Profile Settings",
        signInWithGoogle = "Sign in with Google",
        signInWithApple = "Sign in with Apple",
        notificationsDisabled = "You have disabled Notifications",
        notificationsEnabled = "Enabled",
    ),
    privacyPolicyUrl = "https://clinchmobile.app/en/privacy/",
    termsOfServiceUrl = "https://clinchmobile.app/en/terms/",
    signInSuccess = "Signed in successfully",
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
        viewOnX = "View on X",
        playVideo = "Play video",
        infoTitle = "About the Feed",
        infoItems = listOf(
            "Content in the feed is curated from public posts on X via the platform's official API.",
            "Titles and summaries are automatically generated by AI and may differ from the original post.",
            "To see the original post, tap the account name on the detail screen.",
            "All rights to posts, images and videos belong to their respective owners. Clinch is not affiliated with X or any official sports organization.",
        ),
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
    leaderboardInfoTitle = "Score System",
    leaderboardInfoItems = listOf(
        "For every fight you predict correctly, you earn points equal to the odds at the time of your prediction × 10.",
        "For example, correctly predicting a fight's outcome at 1.50 odds earns 15 points, and at 3.00 odds it earns 30 points.",
        "You don't lose points for wrong predictions.",
        "The weekly ranking is based on your prediction results from the latest event.",
    ),
    leaderboardInfoClose = "Close",
    tabOverall = "Overall",
    tabWeekly = "Weekly",
    commonRemove = "Remove",
    commonDelete = "Delete",
    commonCancel = "Cancel",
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
            AppError.PROFILE_UNAVAILABLE -> "This profile isn't available."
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
    titleFightUndisputed = { weightClass -> if (weightClass.isNotBlank()) "$weightClass Title Bout 🏆" else "Title Bout 🏆" },
    titleFightInterim = { weightClass -> if (weightClass.isNotBlank()) "Interim $weightClass Title Bout 🏆" else "Interim Title Bout 🏆" },
    comment = CommentStrings(
        commentsTitle = "Comments",
        commentsEmpty = "No comments yet. Be the first to comment!",
        reply = "Reply",
        replyingTo = { username -> "Replying to @$username" },
        viewReplies = { count -> if (count == 1) "View 1 reply" else "View $count replies" },
        hideReplies = "Hide replies",
        inputPlaceholder = "Write a comment...",
        loginRequired = "Sign in to join the conversation.",
        deleteTitle = "Delete Comment",
        deleteConfirm = "Are you sure you want to delete this comment?",
        reported = "Thanks, your report has been received.",
        ban = "Ban",
        unban = "Unban",
        banTitle = "Ban User",
        unbanTitle = "Remove Ban",
        banConfirm = "This user will not be able to comment on any event.",
        unbanConfirm = "This user will be able to comment again.",
        userBanned = "User has been banned.",
        userUnbanned = "Ban has been removed.",
        justNow = "now",
        minutesAgo = { minutes -> "${minutes}m" },
        hoursAgo = { hours -> "${hours}h" },
        daysAgo = { days -> "${days}d" },
    ),
    contentDescriptionComments = "Comments",
    contentDescriptionEventPoster = "Event poster",
    contentDescriptionSendComment = "Send comment",
    contentDescriptionMoreOptions = "More options",
    contentDescriptionPreviousPage = "Previous page",
    contentDescriptionNextPage = "Next page",
    contentDescriptionError = "Error",
    contentDescriptionAppLogo = "App logo",
    sendNotification = SendNotificationStrings(
        title = "Send Notification",
        send = "Send",
        section = "Notification",
        fieldTitle = "Title",
        fieldBody = "Body",
        fieldEventId = "Event ID (optional)",
        fieldTarget = "Target",
        fieldUsernames = "Usernames (comma separated)",
        confirmTitle = "Send notification?",
        confirmMessage = { title, body, target -> "\"$title\"\n$body\n\nTarget: $target" },
        targetLabel = { target ->
            when (target) {
                NotificationTarget.ALL -> "All"
                NotificationTarget.USERS -> "Users"
                NotificationTarget.ANDROID -> "Android"
                NotificationTarget.IOS -> "iOS"
            }
        },
        userCount = { count -> if (count == 1) "1 user" else "$count users" },
    ),
)
