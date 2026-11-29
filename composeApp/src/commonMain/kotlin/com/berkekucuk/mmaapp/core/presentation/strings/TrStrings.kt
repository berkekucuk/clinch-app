package com.berkekucuk.mmaapp.core.presentation.strings

import com.berkekucuk.mmaapp.core.presentation.AppLanguage
import com.berkekucuk.mmaapp.core.utils.AppError
import com.berkekucuk.mmaapp.domain.enums.ReportReason

val TrStrings = AppStrings(
    language = AppLanguage.TR,
    tabUpcoming = "Yaklaşan",
    tabCompleted = "Tamamlanan",
    toBeAnnounced = "AÇIKLANACAK",
    tba = "tba",
    liveEvent = "Canlı Etkinlik",
    selectYear = "Yıl Seçin",
    contentDescriptionFlag = "Bayrak",
    contentDescriptionInfo = "Bilgi",
    contentDescriptionWin = "Galibiyet",
    contentDescriptionLoss = "Yenilgi",
    eventDetailsFallback = "Etkinlik Detayları",
    contentDescriptionBack = "Geri",
    tabMainCard = "Ana Kart",
    tabPrelims = "Ön Kart",
    emptyMainCardFights = "Mevcut değil",
    emptyPrelimFights = "Mevcut değil",
    tabFight = "Dövüş",
    tabFightCareer = "Kariyer",
    radarLabelSubAvg = "Sub. Gir. Ort.",
    radarLabelSlpm = "SLpM (Vuruş/Dk)",
    radarLabelStrAcc = "Vuruş İsb. %",
    radarLabelStrDef = "Vuruş Sav. %",
    radarLabelTdAvg = "TD Ort.",
    radarLabelTdAcc = "TD İsb. %",
    radarLabelTdDef = "TD Sav. %",
    fightDetailLabelAge = "Maçtaki Yaş",
    fightDetailLabelHeight = "Boy",
    fightDetailLabelReach = "Kanat Açıklığı",
    fightDetailLabelOdds = "Oranlar",
    fightOddsKoTko = "KO/TKO",
    fightOddsSubmission = "Pes Ettirme",
    fightOddsDecision = "Hakem Kararı",
    fightOddsRoundMethod = { round, method -> "$round. Raund · $method" },
    fightOddsRound = { round -> "$round. Raund" },
    predictionAnyOption = "Herhangi",
    predictionMatchResult = "Maç Sonucu",
    predictionMethodLabel = "Yöntem",
    predictionRoundLabel = "Raund",
    fightOddsNotAnnounced = "Yöntem ve raund oranları henüz açıklanmadı.",
    fightDetailLabelRecord = "Maç Sonrası Rekor",
    fightDetailLabelRoundsFormat = "Format",
    fightDetailLabelRoundSummary = "Süre",
    fightDetailLabelReferee = "Hakem",
    statsStrikingHeader = "KAYDA DEĞER VURUŞLAR",
    statsLandedPerMin = "DAKİKA BAŞINA İSABET",
    statsSignificantStrikes = "İSABET ORANI",
    statsAbsorbedPerMin = "DAKİKA BAŞINA YENEN",
    statsDefense = "VURUŞ SAVUNMASI",
    statsGrapplingHeader = "BOĞUŞMA",
    statsTakedownAvg = "TAKEDOWN ORT.",
    statsTakedownAccuracy = "TAKEDOWN İSABETİ",
    statsTakedownDefense = "TAKEDOWN SAVUNMASI",
    statsSubmissionAvg = "PES ETTİRME GİRİŞİMİ ORT.",
    statsFinishesHeader = "GALİBİYET VE BİTİRİŞLER",
    statsWinRate = "GALİBİYET ORANI",
    statsKoTkoRate = "KO/TKO ORANI",
    statsSubmissionRate = "PES ETTİRME ORANI",
    roundTotal = "Toplam",
    roundPrefix = { "R$it" },
    matchStatsTitle = "İstatistikler",
    matchStatsKnockdowns = "Knockdown",
    matchStatsSigStrikes = "Kayda Değer Vuruşlar",
    matchStatsTotalStrikes = "Toplam Vuruşlar",
    matchStatsTakedowns = "Takedown",
    matchStatsControlTime = "Kontrol Süresi",
    matchStatsSubAttempts = "Pes Ettirme Girişimi",
    matchStatsReversals = "Reversal",
    matchStatsByTarget = "Bölgelere Göre Vuruşlar",
    matchStatsByPosition = "Pozisyona Göre Vuruşlar",
    matchStatsHead = "Kafa",
    matchStatsBody = "Gövde",
    matchStatsLeg = "Bacak",
    matchStatsDistance = "Mesafe",
    matchStatsClinch = "Clinch",
    matchStatsGround = "Yer",
    heightCm = { "$it cm" },
    rankingsTitle = "Sıralamalar",
    tabMens = "Erkekler",
    tabWomens = "Kadınlar",
    rankingsChampionRankLabel = "C",
    tabOverview = "Genel",
    tabFights = "Dövüşler",
    fighterDetailLabelWeightClass = "Sıklet",
    fighterDetailLabelKoTkoRate = "KO/TKO Oranı",
    fighterDetailLabelSubRate = "Pes Ettirme Oranı",
    fighterDetailLabelHeight = "Boy",
    fighterDetailLabelReach = "Kanat Açıklığı",
    fighterDetailLabelAge = "Yaş",
    fighterDetailLabelDateOfBirth = "Doğum Tarihi",
    fighterDetailLabelBorn = "Doğum Yeri",
    fighterDetailLabelFightingOutOf = "Temsil Ediyor",
    fighterDetailValueUnavailable = "—",
    fighterDetailRecordWins = "Galibiyet",
    fighterDetailRecordLosses = "Yenilgi",
    fighterDetailRecordDraws = "Beraberlik",
    fighterDetailResultWin = "W",
    fighterDetailResultLoss = "L",
    fighterDetailResultDraw = "D",
    fighterDetailResultNoContest = "NC",
    fighterDetailResultPending = "–",
    profileSignOut = "Çıkış Yap",
    profileSignOutConfirm = "Hesabınızdan çıkış yapmak istediğinize emin misiniz?",
    profileTabOverview = "Genel",
    profileTabPredictions = "Tahminler",
    percentValue = { value -> "%$value" },
    profileCorrectPredictions = "Doğru Tahmin",
    profileAccuracy = "İsabet",
    emptyPredictionList = "Henüz tahminde bulunulmadı.",
    emptyInteractionList = "Henüz bir ekleme yapılmadı.",
    profileFavoriteFighters = "Favori Dövüşçüler",
    profileGoatFighters = "Goat Listesi",
    profileHatedFighters = "Sevilmeyen Dövüşçüler",
    profileJoinedDate = { date -> "$date tarihinde katıldı" },
    profileEditTitle = "Profili Düzenle",
    profileEditPersonalInfo = "Kişisel Bilgiler",
    profileEditEmail = "E-posta",
    profileEditFullName = "Ad",
    profileEditUsernameLabel = "Kullanıcı Adı",
    profileEditSaveChanges = "Kaydet",
    profileEditDeleteAccount = "Hesabı Sil",
    profileEditDeleteAccountTitle = "Hesabı Sil",
    profileEditDeleteAccountConfirm = "Hesabınızı silmek istediğinizden emin misiniz? Bu işlem geri alınamaz ve tüm verileriniz kalıcı olarak silinecektir.",
    reportUserTitle = "Şikayet Et",
    reportUserSubmit = "Gönder",
    reportReasonDisplayName = { reason ->
        when (reason) {
            ReportReason.INAPPROPRIATE_PROFILE_PICTURE -> "Uygunsuz profil fotoğrafı"
            ReportReason.INAPPROPRIATE_USERNAME -> "Uygunsuz kullanıcı adı"
            ReportReason.SPAM_OR_BOT -> "Spam veya bot"
            ReportReason.ABUSIVE_OR_HARASSING_BEHAVIOR -> "Taciz edici veya kötüye kullanım"
            ReportReason.HATE_SPEECH -> "Nefret söylemi"
            ReportReason.INAPPROPRIATE_CONTENT -> "Uygunsuz içerik"
            ReportReason.OTHER -> "Diğer"
        }
    },
    blockUserTitle = "Engelle",
    blockUserConfirm = "Bu kullanıcıyı engellemek istediğinizden emin misiniz? Artık bu kullanıcının profilini görmeyeceksiniz.",
    fighterSearchPlaceholder = "Dövüşçü ara...",
    fighterSearchEmpty = "Dövüşçü bulunamadı",
    userSearchPlaceholder = "Kullanıcı ara...",
    userSearchEmpty = "Kullanıcı bulunamadı",
    retry = "Yenile",
    dialogAccept = "Onayla",
    dialogCancel = "Vazgeç",
    fightReminderDialogTitle = "Bu dövüş için hatırlatıcıyı aç",
    fightReminderDialogMessage = "Dövüş başlamadan hemen önce size bir bildirim göndereceğiz.",
    fightReminderRemoveDialogTitle = "Bu dövüş için hatırlatıcıyı kapat",
    notificationPermissionSettingsTitle = "Bildirim İzinleri",
    notificationPermissionSettingsMessage = "Lütfen cihaz ayarlarından bildirimleri etkinleştirin.",
    fullScreenIntentSettingsTitle = "Alarm İzni Gerekli",
    fullScreenIntentSettingsMessage = "Lütfen cihaz ayarlarından tam ekran uyarı iznini etkinleştirin.",
    settingsTitle = "Ayarlar",
    settingsSectionLanguage = "Dil",
    settingsSectionMeasurements = "Ölçüm Birimi",
    settingsSectionOdds = "Oran Formatı",
    settingsSectionTheme = "Tema",
    settingsThemeLight = "Açık Tema",
    settingsThemeDark = "Koyu Tema",
    settingsSectionBlockedUsers = "Engellenen Kullanıcılar",
    settingsSectionBlockedUsersSub = "Engellenen hesapları yönetin",
    unblockUser = "Engeli Kaldır",
    blockedUsersEmpty = "Engellenen kullanıcı yok.",
    menuSignInPrompt = "Favori dövüşçülerinizi takip edin, tahminlerle puan kazanın ve gerçek zamanlı etkinlik bildirimleri alın.",
    menuTitle = "Menü",
    menuItemLeaderboard = "Liderlik Tablosu",
    menuItemNotifications = "Bildirimler",
    menuItemSettings = "Ayarlar",
    menuItemRateApp = "Bizi Değerlendirin",
    menuItemContact = "Destek & Geri Bildirim",
    menuItemFollowUs = "Bizi Takip Edin",
    menuSignInButton = "Giriş yap",
    menuSignInTerms = "Giriş yaparak Kullanım Şartları'nı ve Gizlilik Politikası'nı kabul etmiş olursunuz.",
    menuSignInPrivacyPolicy = "Gizlilik Politikası",
    menuSignInTermsOfService = "Kullanım Şartları",
    privacyPolicyUrl = "https://clinchmobile.app/tr/privacy/",
    termsOfServiceUrl = "https://clinchmobile.app/tr/terms/",
    menuProfileSettings = "Profil Ayarları",
    menuSignInWithGoogle = "Google ile giriş yap",
    menuSignInWithApple = "Apple ile giriş yap",
    signInSuccess = "Başarıyla giriş yapıldı",
    menuNotificationsDisabled = "Bildirimleri kapattınız",
    menuNotificationsEnabled = "Açık",
    navEvents = "Etkinlikler",
    navFeed = "Akış",
    navLeaderboard = "Liderlik",
    feed = FeedStrings(
        title = "Akış",
        detailTitle = "Gönderi",
        edit = "Düzenle",
        editTitle = "Gönderiyi Düzenle",
        editSave = "Kaydet",
        editTitleTr = "Başlık (Türkçe)",
        editSummaryTr = "Özet (Türkçe)",
        editTitleEn = "Başlık (İngilizce)",
        editSummaryEn = "Özet (İngilizce)",
        deleteTitle = "Gönderiyi Sil",
        deleteConfirm = "Bu gönderi ve tüm yorumları kalıcı olarak silinecek. Emin misin?",
        viewOnXWithUsername = { username -> "X'te görüntüle: $username" },
        playVideo = "Videoyu oynat",
    ),
    navRankings = "Sıralamalar",
    navMenu = "Menü",
    weightClassDisplayName = { id ->
        when (id.uppercase()) {
            "SW" -> "Kadınlar Saman Sıklet"
            "FLW" -> "Sinek Sıklet"
            "W_FLW" -> "Kadınlar Sinek Sıklet"
            "BW" -> "Horoz Sıklet"
            "W_BW" -> "Kadınlar Horoz Sıklet"
            "FW" -> "Tüy Sıklet"
            "W_FW" -> "Kadınlar Tüy Sıklet"
            "LW" -> "Hafif Sıklet"
            "WW" -> "Welter Sıklet"
            "MW" -> "Orta Sıklet"
            "LHW" -> "Hafif Ağır Sıklet"
            "HW" -> "Ağır Sıklet"
            "CW" -> "Ara Sıklet"
            "OW" -> "Açık Sıklet"
            "MENS_P4P" -> "Erkekler Pound-for-Pound"
            "WOMENS_P4P" -> "Kadınlar Pound-for-Pound"
            else -> id
        }
    },
    toUpperCase = { str ->
        str.map { char ->
            when (char) {
                'i' -> 'İ'
                'ı' -> 'I'
                else -> char.uppercaseChar()
            }
        }.joinToString("")
    },
    predictionQuestionTitle = "Kim kazanır?",
    predictionConfirmTitle = "Tahmini Kilitle",
    predictionConfirmMessage = { name -> "$name seçimini onaylıyor musunuz? Kilitlenen tahminler değiştirilemez." },
    predictionPotentialPoints = { points -> "Doğru bilirseniz $points puan kazanırsınız." },
    predictionPointsFormula = { odds -> "Puan hesabı: oran $odds × 10" },
    predictionNoPointLoss = "Yanlış tahminlerde puan kaybetmezsiniz.",
    leaderboardInfoTitle = "Skor Sistemi",
    leaderboardInfoItems = listOf(
        "Doğru tahmin ettiğiniz her dövüş için, tahmini yaptığınız andaki oran × 10 kadar puan kazanırsınız.",
        "Örneğin 1.50 oranlı bir dövüşçüyü doğru bilirseniz 15, 3.00 oranlı bir dövüşçüyü doğru bilirseniz 30 puan alırsınız.",
        "Yanlış tahminlerde puan kaybetmezsiniz.",
    ),
    leaderboardInfoClose = "Kapat",
    tabOverall = "Genel",
    tabWeekly = "Haftalık",
    notificationChannelName = "Dövüş Hatırlatıcı",
    notificationChannelDescription = "Dövüş başlamadan önce bildirim al.",
    commonRemove = "Kaldır",
    commonDelete = "Sil",
    commonCancel = "Vazgeç",
    profileRemoveFighterConfirm = { name -> "$name listenizden kaldırılsın mı?" },
    interactionLimitReachedTitle = "Limit Doldu",
    interactionLimitReachedText = "Bu listeye en fazla 5 dövüşçü ekleyebilirsiniz.",
    dialogOkay = "Tamam",
    mapError = { error ->
        when (error) {
            AppError.NETWORK -> "İnternet bağlantısı yok."
            AppError.SERVER_ERROR -> "Sunucu kaynaklı bir hata oluştu."
            AppError.UNAUTHENTICATED -> "Bu özelliği kullanmak için lütfen giriş yapın."
            AppError.ALREADY_EXISTS -> "Bu kayıt zaten mevcut."
            AppError.FIGHTER_ALREADY_IN_LIST -> "Bu dövüşçü zaten listenizde."
            AppError.ALREADY_PREDICTED -> "Bu dövüş için zaten tahmin yaptınız."
            AppError.USERNAME_TAKEN -> "Bu kullanıcı adı zaten alınmış."
            AppError.EMPTY_USERNAME -> "Kullanıcı adı boş olamaz."
            AppError.INVALID_USERNAME -> "Kullanıcı adı yalnızca a-z, 0-9, _ ve nokta içerebilir."
            AppError.USERNAME_TOO_SHORT -> "Kullanıcı adı en az 3 karakter olmalıdır."
            AppError.USERNAME_TOO_LONG -> "Kullanıcı adı en fazla 20 karakter olmalıdır."
            AppError.EMPTY_FULLNAME -> "Ad boş olamaz."
            AppError.FULLNAME_TOO_SHORT -> "Ad en az 3 karakter olmalıdır."
            AppError.FULLNAME_TOO_LONG -> "Ad en fazla 50 karakter olmalıdır."
            AppError.ODDS_NOT_PUBLISHED -> "Oranlar bekleniyor. Tahminler yakında açılacak."
            AppError.EVENT_OVER -> "Etkinlik zaten tamamlandı."
            AppError.FIGHT_OVER -> "Bu dövüş zaten tamamlandı."
            AppError.FIGHT_PENDING -> "Sonuç bekleniyor. Tahminler kapandı."
            AppError.ALREADY_REPORTED -> "Bu kullanıcıyı zaten şikayet ettiniz."
            AppError.COMMENT_RATE_LIMITED -> "Çok hızlı yorum yapıyorsunuz. Lütfen biraz bekleyin."
            AppError.INVALID_COMMENT -> "Yorum 1 ile 500 karakter arasında olmalıdır."
            AppError.COMMENT_NOT_FOUND -> "Bu yorum artık mevcut değil."
            AppError.NOT_AUTHORIZED -> "Bu işlem için yetkiniz yok."
            AppError.COMMENT_BANNED -> "Yorum yapmanız engellendi."
            AppError.BAN_NOT_FOUND -> "Kullanıcının bu kapsamda bir banı yok."
            AppError.UNKNOWN -> "Bir şeyler ters gitti."
            else -> null
        }
    },
    updateForceTitle = "Güncelleme Gerekli",
    updateForceMessage = "Clinch'i kullanmaya devam edebilmek için lütfen uygulamayı son sürüme güncelleyin.",
    updateFlexibleTitle = "Güncelleme Mevcut",
    updateFlexibleMessage = "Clinch için yeni özellikler ve performans iyileştirmeleri içeren bir güncelleme mevcut.",
    updateButton = "Güncelle",
    updateLaterButton = "Sonra",
    alarmFightTime = "MAÇ BAŞLIYOR! 🔥",
    alarmDismiss = "ALARMI SUSTUR",
    notificationTypeTitle = "Hatırlatıcı Türü",
    notificationTypeMessage = "Dövüş başlamadan hemen önce size bir hatırlatma göndereceğiz. Lütfen uyarı türünü seçin:\n\nNot: Alarmı duyabilmeniz için lütfen cihazınızın medya/alarm ses seviyesinin açık olduğundan emin olun.",
    notificationTypeRegular = "Bildirim",
    notificationTypeAlarm = "Alarm",
    titleFightUndisputed = { weightClass -> if (weightClass.isNotBlank()) "$weightClass Kemer Maçı 🏆" else "Kemer Maçı 🏆" },
    titleFightInterim = { weightClass -> if (weightClass.isNotBlank()) "$weightClass Geçici Kemer Maçı 🏆" else "Geçici Kemer Maçı 🏆" },
    commentsTitle = "Yorumlar",
    commentsEmpty = "Henüz yorum yok. İlk yorumu sen yaz!",
    commentReply = "Yanıtla",
    commentReplyingTo = { username -> "@$username kullanıcısına yanıt veriyorsun" },
    commentViewReplies = { count -> "$count yanıtı gör" },
    commentHideReplies = "Yanıtları gizle",
    commentInputPlaceholder = "Yorum yaz...",
    commentLoginRequired = "Sohbete katılmak için giriş yapın.",
    commentDeleteTitle = "Yorumu Sil",
    commentDeleteConfirm = "Bu yorumu silmek istediğinizden emin misiniz?",
    commentReported = "Teşekkürler, şikayetiniz alındı.",
    commentBan = "Banla",
    commentUnban = "Banı kaldır",
    commentBanTitle = "Kullanıcıyı Banla",
    commentUnbanTitle = "Banı Kaldır",
    commentBanConfirm = "Bu kullanıcı hiçbir etkinliğe yorum yapamayacak.",
    commentUnbanConfirm = "Bu kullanıcı tekrar yorum yapabilecek.",
    commentUserBanned = "Kullanıcı banlandı.",
    commentUserUnbanned = "Ban kaldırıldı.",
    commentJustNow = "şimdi",
    commentMinutesAgo = { minutes -> "$minutes dk" },
    commentHoursAgo = { hours -> "$hours sa" },
    commentDaysAgo = { days -> "$days g" },
    contentDescriptionComments = "Yorumlar",
    contentDescriptionEventPoster = "Etkinlik posteri",
    contentDescriptionSendComment = "Yorumu gönder",
    contentDescriptionMoreOptions = "Diğer seçenekler",
)
