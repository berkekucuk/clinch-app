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
    fight = FightStrings(
        radarLabelSubAvg = "Sub. Gir. Ort.",
        radarLabelSlpm = "SLpM (Vuruş/Dk)",
        radarLabelStrAcc = "Vuruş İsb. %",
        radarLabelStrDef = "Vuruş Sav. %",
        radarLabelTdAvg = "TD Ort.",
        radarLabelTdAcc = "TD İsb. %",
        radarLabelTdDef = "TD Sav. %",
        detailLabelAge = "Maçtaki Yaş",
        detailLabelHeight = "Boy",
        detailLabelReach = "Kanat Açıklığı",
        detailLabelOdds = "Oranlar",
        oddsKoTko = "KO/TKO",
        oddsSubmission = "Pes Ettirme",
        oddsDecision = "Hakem Kararı",
        oddsRoundMethod = { round, method -> "$round. Raund · $method" },
        oddsRound = { round -> "$round. Raund" },
        oddsNotAnnounced = "Yöntem ve raund oranları henüz yayınlanmadı.",
        detailLabelRecord = "Maç Sonrası Rekor",
        detailLabelRank = "Sıralama",
        rankChampion = "Şampiyon",
        detailLabelRoundsFormat = "Format",
        detailLabelRoundSummary = "Süre",
        detailLabelReferee = "Hakem",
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
        reminderDialogTitle = "Bu dövüş için hatırlatıcıyı aç",
        reminderDialogMessage = "Dövüş başlamadan hemen önce size bir bildirim göndereceğiz.",
        reminderRemoveDialogTitle = "Bu dövüş için hatırlatıcıyı kapat",
    ),
    prediction = PredictionStrings(
        anyOption = "Herhangi",
        matchResult = "Maç Sonucu",
        methodLabel = "Yöntem",
        roundLabel = "Raund",
        questionTitle = "Kim kazanır?",
        confirmTitle = "Tahmini Kilitle",
        confirmMessage = { name -> "$name seçimini onaylıyor musunuz? Kilitlenen tahminler değiştirilemez." },
        potentialPoints = { points -> "Doğru bilirseniz $points puan kazanırsınız." },
        pointsFormula = { odds -> "Puan hesabı: oran $odds × 10" },
        noPointLoss = "Yanlış tahminlerde puan kaybetmezsiniz.",
    ),
    fighter = FighterStrings(
        statsStrikingHeader = "Kayda Değer Vuruşlar",
        statsLandedPerMin = "Dakika Başına İsabet",
        statsSignificantStrikes = "İsabet Oranı",
        statsAbsorbedPerMin = "Dakika Başına Yenen",
        statsDefense = "Vuruş Savunması",
        statsGrapplingHeader = "Boğuşma",
        statsTakedownAvg = "Takedown Ort.",
        statsTakedownAccuracy = "Takedown İsabeti",
        statsTakedownDefense = "Takedown Savunması",
        statsSubmissionAvg = "Pes Ettirme Girişimi Ort.",
        statsFinishesHeader = "Galibiyet ve Bitirişler",
        statsWinRate = "Galibiyet Oranı",
        statsKoTkoRate = "KO/TKO Oranı",
        statsSubmissionRate = "Pes Ettirme Oranı",
        detailLabelWeightClass = "Sıklet",
        detailLabelKoTkoRate = "KO/TKO Oranı",
        detailLabelSubRate = "Pes Ettirme Oranı",
        detailLabelHeight = "Boy",
        detailLabelReach = "Kanat Açıklığı",
        detailLabelAge = "Yaş",
        detailLabelDateOfBirth = "Doğum Tarihi",
        detailLabelBorn = "Doğum Yeri",
        detailLabelFightingOutOf = "Temsil Ediyor",
        detailValueUnavailable = "—",
        detailRecordWins = "Galibiyet",
        detailRecordLosses = "Yenilgi",
        detailRecordDraws = "Beraberlik",
        detailResultWin = "W",
        detailResultLoss = "L",
        detailResultDraw = "D",
        detailResultNoContest = "NC",
        detailResultPending = "–",
        searchPlaceholder = "Dövüşçü ara...",
        searchEmpty = "Dövüşçü bulunamadı",
    ),
    heightCm = { "$it cm" },
    rankingsTitle = "Sıralamalar",
    tabMens = "Erkekler",
    tabWomens = "Kadınlar",
    rankingsChampionRankLabel = "C",
    tabOverview = "Genel",
    tabFights = "Dövüşler",
    profile = ProfileStrings(
        signOut = "Çıkış Yap",
        signOutConfirm = "Hesabınızdan çıkış yapmak istediğinize emin misiniz?",
        tabOverview = "Genel",
        tabPredictions = "Tahminler",
        correctPredictions = "Doğru Tahmin",
        accuracy = "İsabet",
        favoriteFighters = "Favori Dövüşçüler",
        goatFighters = "Goat Listesi",
        hatedFighters = "Sevilmeyen Dövüşçüler",
        joinedDate = { date -> "$date tarihinde katıldı" },
        editTitle = "Profili Düzenle",
        editPersonalInfo = "Kişisel Bilgiler",
        editEmail = "E-posta",
        editFullName = "Ad",
        editUsernameLabel = "Kullanıcı Adı",
        editSaveChanges = "Kaydet",
        editDeleteAccount = "Hesabı Sil",
        editDeleteAccountTitle = "Hesabı Sil",
        editDeleteAccountConfirm = "Hesabınızı silmek istediğinizden emin misiniz? Bu işlem geri alınamaz ve tüm verileriniz kalıcı olarak silinecektir.",
        removeFighterConfirm = { name -> "$name listenizden kaldırılsın mı?" },
        blockedByYou = "Bu kullanıcıyı engellediniz. Engeli Ayarlar > Engellenen Kullanıcılar bölümünden kaldırabilirsiniz.",
    ),
    percentValue = { value -> "%$value" },
    emptyPredictionList = "Henüz tahminde bulunulmadı.",
    emptyInteractionList = "Henüz bir ekleme yapılmadı.",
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
    userSearchPlaceholder = "Kullanıcı ara...",
    userSearchEmpty = "Kullanıcı bulunamadı",
    retry = "Yenile",
    dialogAccept = "Onayla",
    dialogCancel = "Vazgeç",
    notification = NotificationStrings(
        permissionSettingsTitle = "Bildirim İzinleri",
        permissionSettingsMessage = "Lütfen cihaz ayarlarından bildirimleri etkinleştirin.",
        fullScreenIntentSettingsTitle = "Alarm İzni Gerekli",
        fullScreenIntentSettingsMessage = "Lütfen cihaz ayarlarından tam ekran uyarı iznini etkinleştirin.",
        channelName = "Dövüş Hatırlatıcı",
        channelDescription = "Dövüş başlamadan önce bildirim al.",
        alarmFightTime = "MAÇ BAŞLIYOR! 🔥",
        alarmDismiss = "ALARMI SUSTUR",
        typeTitle = "Hatırlatıcı Türü",
        typeMessage = "Dövüş başlamadan hemen önce size bir hatırlatma göndereceğiz. Lütfen uyarı türünü seçin:\n\nNot: Alarmı duyabilmeniz için lütfen cihazınızın medya/alarm ses seviyesinin açık olduğundan emin olun.",
        typeRegular = "Bildirim",
        typeAlarm = "Alarm",
    ),
    settings = SettingsStrings(
        title = "Ayarlar",
        sectionLanguage = "Dil",
        sectionMeasurements = "Ölçüm Birimi",
        sectionOdds = "Oran Formatı",
        sectionTheme = "Tema",
        themeLight = "Açık Tema",
        themeDark = "Koyu Tema",
        sectionBlockedUsers = "Engellenen Kullanıcılar",
        sectionBlockedUsersSub = "Engellenen hesapları yönetin",
        version = { name -> "Sürüm $name" },
        oddsDecimal = "Ondalık",
        oddsAmerican = "Amerikan",
        measurementMetric = "Metrik (cm)",
        measurementImperial = "İngiliz (ft/in)",
    ),
    unblockUser = "Engeli Kaldır",
    blockedUsersEmpty = "Engellenen kullanıcı yok.",
    blockedUser = "Engellenen Kullanıcı",
    menu = MenuStrings(
        signInPrompt = "Favori dövüşçülerinizi takip edin, tahminlerle puan kazanın ve gerçek zamanlı etkinlik bildirimleri alın.",
        title = "Menü",
        itemLeaderboard = "Liderlik Tablosu",
        itemNotifications = "Bildirimler",
        itemSettings = "Ayarlar",
        itemRateApp = "Bizi Değerlendirin",
        itemContact = "Destek & Geri Bildirim",
        itemFollowUs = "Bizi Takip Edin",
        signInButton = "Giriş yap",
        signInTerms = "Giriş yaparak Kullanım Şartları'nı ve Gizlilik Politikası'nı kabul etmiş olursunuz.",
        signInPrivacyPolicy = "Gizlilik Politikası",
        signInTermsOfService = "Kullanım Şartları",
        profileSettings = "Profil Ayarları",
        signInWithGoogle = "Google ile giriş yap",
        signInWithApple = "Apple ile giriş yap",
        notificationsDisabled = "Bildirimleri kapattınız",
        notificationsEnabled = "Açık",
    ),
    privacyPolicyUrl = "https://clinchmobile.app/tr/privacy/",
    termsOfServiceUrl = "https://clinchmobile.app/tr/terms/",
    signInSuccess = "Başarıyla giriş yapıldı",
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
        deleteConfirm = "Bu gönderi ve tüm yorumları kalıcı olarak silinecek. Emin misiniz?",
        viewOnX = "X'te görüntüle",
        playVideo = "Videoyu oynat",
        infoTitle = "Akış Hakkında",
        infoItems = listOf(
            "Akıştaki içerikler, X'te herkese açık paylaşılan gönderilerden platformun resmî API'si aracılığıyla derlenir.",
            "Başlık ve özetler yapay zekâ ile otomatik olarak oluşturulur ve orijinal gönderiyi birebir yansıtmayabilir.",
            "Orijinal paylaşımı görmek için detay ekranında hesap adına dokunabilirsiniz.",
            "Gönderi, görsel ve videoların tüm hakları sahiplerine aittir. Clinch, X veya herhangi bir resmî spor organizasyonuyla bağlantılı değildir.",
        ),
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
    leaderboardInfoTitle = "Skor Sistemi",
    leaderboardInfoItems = listOf(
        "Doğru tahmin ettiğiniz her dövüş için, tahmini yaptığınız andaki oran × 10 kadar puan kazanırsınız.",
        "Örneğin bir maçın sonucunu 1.50 oranla doğru tahmin ederseniz 15, 3.00 oranla doğru tahmin ederseniz 30 puan alırsınız.",
        "Yanlış tahminlerde puan kaybetmezsiniz.",
        "Haftalık sıralama, en son gerçekleşen etkinlikteki tahmin sonuçlarınıza göre hesaplanır.",
    ),
    leaderboardInfoClose = "Kapat",
    tabOverall = "Genel",
    tabWeekly = "Haftalık",
    commonRemove = "Kaldır",
    commonDelete = "Sil",
    commonCancel = "Vazgeç",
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
            AppError.PROFILE_UNAVAILABLE -> "Bu profil görüntülenemiyor."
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
    titleFightUndisputed = { weightClass -> if (weightClass.isNotBlank()) "$weightClass Kemer Maçı 🏆" else "Kemer Maçı 🏆" },
    titleFightInterim = { weightClass -> if (weightClass.isNotBlank()) "$weightClass Geçici Kemer Maçı 🏆" else "Geçici Kemer Maçı 🏆" },
    comment = CommentStrings(
        commentsTitle = "Yorumlar",
        commentsEmpty = "Henüz yorum yok. İlk yorumu siz yazın!",
        reply = "Yanıtla",
        replyingTo = { username -> "@$username kullanıcısına yanıt veriyorsunuz" },
        viewReplies = { count -> "$count yanıtı gör" },
        hideReplies = "Yanıtları gizle",
        inputPlaceholder = "Yorum yaz...",
        loginRequired = "Sohbete katılmak için giriş yapın.",
        deleteTitle = "Yorumu Sil",
        deleteConfirm = "Bu yorumu silmek istediğinizden emin misiniz?",
        reported = "Teşekkürler, şikayetiniz alındı.",
        ban = "Banla",
        unban = "Banı kaldır",
        banTitle = "Kullanıcıyı Banla",
        unbanTitle = "Banı Kaldır",
        banConfirm = "Bu kullanıcı hiçbir etkinliğe yorum yapamayacak.",
        unbanConfirm = "Bu kullanıcı tekrar yorum yapabilecek.",
        userBanned = "Kullanıcı banlandı.",
        userUnbanned = "Ban kaldırıldı.",
        justNow = "şimdi",
        minutesAgo = { minutes -> "$minutes dk" },
        hoursAgo = { hours -> "$hours sa" },
        daysAgo = { days -> "$days g" },
    ),
    contentDescriptionComments = "Yorumlar",
    contentDescriptionEventPoster = "Etkinlik posteri",
    contentDescriptionSendComment = "Yorumu gönder",
    contentDescriptionMoreOptions = "Diğer seçenekler",
    contentDescriptionPreviousPage = "Önceki sayfa",
    contentDescriptionNextPage = "Sonraki sayfa",
    contentDescriptionError = "Hata",
    contentDescriptionAppLogo = "Uygulama logosu",
    sendNotification = SendNotificationStrings(
        title = "Bildirim Gönder",
        send = "Gönder",
        section = "Bildirim",
        fieldTitle = "Başlık",
        fieldBody = "Mesaj",
        fieldEventId = "Etkinlik ID (isteğe bağlı)",
        fieldTarget = "Hedef",
        fieldUsernames = "Kullanıcı adları (virgülle ayırın)",
        confirmTitle = "Bildirim gönderilsin mi?",
        confirmMessage = { title, body, target -> "\"$title\"\n$body\n\nHedef: $target" },
        targetLabel = { target ->
            when (target) {
                NotificationTarget.ALL -> "Tümü"
                NotificationTarget.USERS -> "Kullanıcılar"
                NotificationTarget.ANDROID -> "Android"
                NotificationTarget.IOS -> "iOS"
            }
        },
        userCount = { count -> "$count kullanıcı" },
    ),
)
