package com.example.data

import com.example.model.AppLanguage
import com.example.model.CrowdLevel
import com.example.model.FactClassification
import com.example.model.GalleryCategory
import com.example.model.LocalizedText
import com.example.model.MapCategory

object AppStrings {
    val templeName = LocalizedText(
        en = "Shri Shani Shingnapur",
        mr = "श्री शनी शिंगणापूर",
        hi = "श्री शनि शिंगणापुर"
    )
    val templeSubtitle = LocalizedText(
        en = "Shani Shingnapur, Maharashtra – 414105",
        mr = "शनी शिंगणापूर, महाराष्ट्र – ४१४१०५",
        hi = "शनि शिंगणापुर, महाराष्ट्र – 414105"
    )
    val invocation = LocalizedText(
        en = "Om Sham Shanicharaya Namah",
        mr = "ॐ शं शनैश्चराय नमः",
        hi = "ॐ शं शनैश्चराय नमः"
    )

    // Bottom Navigation Tabs
    val navHome = LocalizedText("Home", "मुख्यपृष्ठ", "होम")
    val navDarshan = LocalizedText("Darshan", "दर्शन", "दर्शन")
    val navMap = LocalizedText("Map", "नकाशा", "नक्शा")
    val navStayFood = LocalizedText("Stay & Food", "निवास व अन्न", "निवास व भोजन")
    val navExplore = LocalizedText("Explore", "माहिती", "खोजें")

    // Quick Buttons on Home
    val quickDarshan = LocalizedText("Darshan & Crowd", "दर्शन व गर्दी", "दर्शन व भीड़")
    val quickAarti = LocalizedText("Aarti Timings", "आरती वेळा", "आरती समय")
    val quickHotels = LocalizedText("Hotels & Stay", "हॉटेल्स व निवास", "होटल व आवास")
    val quickFood = LocalizedText("Food & Bhojanalay", "भोजनालय व अन्न", "भोजनालय व भोजन")
    val quickMap = LocalizedText("Temple Map", "मंदिर नकाशा", "मंदिर नक्शा")
    val quickHistory = LocalizedText("Shani History", "शनी इतिहास", "शनि इतिहास")
    val quickWeather = LocalizedText("Weather 414105", "हवामान ४१४१०५", "मौसम 414105")
    val quickGallery = LocalizedText("Photo Gallery", "छायाचित्रे", "फोटो गैलरी")
    val quickGuide = LocalizedText("Devotee Guide", "भक्त मार्गदर्शक", "भक्त मार्गदर्शिका")

    // Common UI Labels
    val quickAccess = LocalizedText("Quick Darshan Guide", "जलद दर्शन मार्गदर्शक", "त्वरित दर्शन मार्गदर्शिका")
    val liveDateTimeIst = LocalizedText("Temple Time (IST)", "मंदिर वेळ (IST)", "मंदिर समय (IST)")
    val currentWeather = LocalizedText("Live Weather • 414105", "थेट हवामान • ४१४१०५", "लाइव मौसम • 414105")
    val crowdStatusTitle = LocalizedText("Crowd Guidance", "गर्दीचा अंदाज", "भीड़ की स्थिति")
    val nextAarti = LocalizedText("Next Aarti Countdown", "पुढील आरतीसाठी वेळ", "अगली आरती का समय")
    val viewAll = LocalizedText("Open", "पहा", "देखें")
    val refresh = LocalizedText("Refresh", "ताजे करा", "रिफ्रेश करें")
    val retry = LocalizedText("Retry", "पुन्हा प्रयत्न करा", "पुनः प्रयास")
    val back = LocalizedText("Back", "मागे", "वापस")
    val searchPlacesHint = LocalizedText(
        "Search temple, hotels, parking, ATMs...",
        "मंदिर, हॉटेल, पार्किंग, एटीएम शोधा...",
        "मंदिर, होटल, पार्किंग, एटीएम खोजें..."
    )
    val walkingDirections = LocalizedText("Walk", "चालत मार्ग", "पैदल मार्ग")
    val drivingDirections = LocalizedText("Drive", "वाहनाने मार्ग", "ड्राइव मार्ग")
    val openInGoogleMaps = LocalizedText("Google Maps", "गुगल मॅप्स", "गूगल मैप्स")
    val fromTemple = LocalizedText("from temple", "मंदिरापासून", "मंदिर से")
    val awayFromYou = LocalizedText("from your location", "तुमच्यापासून", "आपके स्थान से")
    val enableLocation = LocalizedText("Locate Me", "माझे स्थान", "मेरा स्थान")
    val recenterTemple = LocalizedText("Temple", "मंदिर", "मंदिर")
    val officialWebsite = LocalizedText("Official Devasthan Website", "अधिकृत देवस्थान संकेतस्थळ", "आधिकारिक देवस्थान वेबसाइट")
    val callNow = LocalizedText("Call", "कॉल करा", "कॉल करें")

    // Crowd Transparency & Levels
    val crowdLiveUnavailableNote = LocalizedText(
        "Live crowd counter feed is not publicly published by the temple trust. Status below reflects typical IST day/time patterns — never fabricated numbers.",
        "मंदिर ट्रस्टकडून थेट गर्दी मोजणी डेटा सार्वजनिकरित्या उपलब्ध नाही. खालील स्थिती दिवस आणि वेळेच्या सामान्य अंदाजावर आधारित आहे.",
        "मंदिर ट्रस्ट द्वारा लाइव भीड़ सेंसर डेटा सार्वजनिक नहीं किया जाता है। नीचे दी गई स्थिति सामान्य दिन/समय के पैटर्न पर आधारित है।"
    )
    val saturdayAlertTitle = LocalizedText(
        "Saturday (Shaniwar) High Crowd Alert",
        "शनिवार महागर्दी इशारा",
        "शनिवार अधिक भीड़ चेतावनी"
    )
    val saturdayAlertBody = LocalizedText(
        "Saturdays and Shani Amavasya attract the largest number of devotees. Arrive before 5:30 AM or after 8:30 PM, carry water, and plan 2–4 hours for Darshan.",
        "शनिवारी आणि शनी अमावास्येला सर्वाधिक भाविक येतात. पहाटे ५:३० पूर्वी किंवा रात्री ८:३० नंतर येणे सोयीचे ठरते. दर्शनासाठी २ ते ४ तास लागू शकतात.",
        "शनिवार और शनि अमावस्या को सबसे अधिक श्रद्धालु आते हैं। सुबह 5:30 से पहले या रात 8:30 के बाद आएं और दर्शन के लिए 2–4 घंटे का समय रखें।"
    )
    val estimatedWaitLabel = LocalizedText("Typical Wait Time", "अंदाजित प्रतीक्षा वेळ", "अनुमानित प्रतीक्षा समय")
    val bestTimeLabel = LocalizedText("Best Time to Visit", "दर्शनाची उत्तम वेळ", "दर्शन का सर्वोत्तम समय")
    val weeklyCrowdPattern = LocalizedText("Weekly Crowd Pattern", "आठवड्याचा गर्दीचा कल", "साप्ताहिक भीड़ का पैटर्न")
    val lastUpdatedLabel = LocalizedText("Last checked (IST)", "शेवटची तपासणी (IST)", "अंतिम जांच (IST)")

    fun crowdLevelLabel(level: CrowdLevel, language: AppLanguage): String = when (level) {
        CrowdLevel.LOW -> LocalizedText("Low Crowd", "कमी गर्दी", "कम भीड़").get(language)
        CrowdLevel.MEDIUM -> LocalizedText("Medium Crowd", "मध्यम गर्दी", "मध्यम भीड़").get(language)
        CrowdLevel.HIGH -> LocalizedText("High Crowd", "जास्त गर्दी", "अधिक भीड़").get(language)
        CrowdLevel.VERY_HIGH -> LocalizedText("Very High Crowd", "अत्यंत जास्त गर्दी", "अत्यधिक भीड़").get(language)
    }

    // Aarti Section
    val aartiTimingsTitle = LocalizedText("Daily Aarti Timings", "दैनिक आरती वेळा", "दैनिक आरती समय")
    val aartiDisclaimer = LocalizedText(
        "Important Notice: Aarti and ritual schedules may change on Shani Amavasya, festivals, or eclipses. Please verify directly with Shri Shaneshwar Devasthan Trust authorities.",
        "महत्त्वाची सूचना: शनी अमावास्या, सण किंवा ग्रहणाच्या दिवशी आरतीच्या वेळेत बदल होऊ शकतो. कृपया श्री शनैश्वर देवस्थान ट्रस्टच्या अधिकाऱ्यांकडून खात्री करून घ्या.",
        "महत्वपूर्ण सूचना: शनि अमावस्या, त्योहारों या ग्रहण के दिन आरती के समय में बदलाव हो सकता है। कृपया श्री शनैश्वर देवस्थान ट्रस्ट से समय की पुष्टि अवश्य करें।"
    )
    val aartiAlertsTitle = LocalizedText("Aarti & Crowd Notifications", "आरती व गर्दी सूचना", "आरती व भीड़ अलर्ट")
    val testNotificationBtn = LocalizedText("Send Test Alert", "चाचणी सूचना पाठवा", "टेस्ट अलर्ट भेजें")
    val saturdaySpecialTitle = LocalizedText("Saturday Special Info", "शनिवार विशेष माहिती", "शनिवार विशेष जानकारी")
    val festivalSchedulesTitle = LocalizedText("Major Festivals & Occasions", "प्रमुख सण व उत्सव", "प्रमुख त्योहार एवं उत्सव")

    // Weather Labels
    val feelsLike = LocalizedText("Feels Like", "जाणवणारे तापमान", "महसूस तापमान")
    val humidity = LocalizedText("Humidity", "आर्द्रता", "नमी")
    val windSpeed = LocalizedText("Wind", "वारा", "हवा")
    val cloudCover = LocalizedText("Clouds", "ढगाळ वातावरण", "बादल")
    val rainChance = LocalizedText("Rain Chance", "पावसाची शक्यता", "बारिश की संभावना")
    val sunrise = LocalizedText("Sunrise", "सूर्योदय", "सूर्योदय")
    val sunset = LocalizedText("Sunset", "सूर्यास्त", "सूर्यास्त")
    val hourlyForecast = LocalizedText("24-Hour Forecast", "२४ तासांचा अंदाज", "24 घंटे का पूर्वानुमान")
    val sevenDayForecast = LocalizedText("7-Day Forecast", "७ दिवसांचा अंदाज", "7 दिन का पूर्वानुमान")
    val weatherSourceNote = LocalizedText(
        "Live meteorological data via Open-Meteo for Shani Shingnapur (19.3863°N, 74.8286°E • PIN 414105).",
        "ओपन-मेटिओ द्वारे शनी शिंगणापूरसाठी थेट हवामान माहिती (पिन ४१४१०५).",
        "ओपन-मेटियो द्वारा शनि शिंगणापुर का लाइव मौसम डेटा (पिन 414105)।"
    )

    // Hotels & Food
    val hotelsTab = LocalizedText("Hotels & Stay", "हॉटेल्स व निवास", "होटल व आवास")
    val foodTab = LocalizedText("Food & Bhojanalay", "अन्न व भोजनालय", "भोजन व भोजनालय")
    val pricingDisclaimer = LocalizedText(
        "Tariffs and menu prices are approximate and vary on Saturdays & festivals. Confirm directly at the property.",
        "खोल्यांचे दर व भोजनाचे दर अंदाजित आहेत आणि शनिवार/सणांना बदलू शकतात. कृपया थेट खात्री करा.",
        "कमरे और भोजन के मूल्य अनुमानित हैं तथा शनिवार व त्योहारों पर बदल सकते हैं। कृपया सीधे पुष्टि करें।"
    )
    val pureVegBadge = LocalizedText("Pure Veg", "शुद्ध शाकाहारी", "शुद्ध शाकाहारी")
    val maharashtrianBadge = LocalizedText("Maharashtrian", "महाराष्ट्रीयन", "महाराष्ट्रीयन")

    // History Fact Classification Badges
    fun classificationLabel(type: FactClassification, language: AppLanguage): String = when (type) {
        FactClassification.RELIGIOUS_TRADITION -> LocalizedText(
            "Religious Tradition & Belief",
            "धार्मिक परंपरा व श्रद्धा",
            "धार्मिक परंपरा एवं आस्था"
        ).get(language)
        FactClassification.DOCUMENTED_CONTEXT -> LocalizedText(
            "Documented Local Context",
            "नोंदवलेली स्थानिक माहिती",
            "दस्तावेजी स्थानीय संदर्भ"
        ).get(language)
    }

    fun mapCategoryLabel(cat: MapCategory, language: AppLanguage): String = when (cat) {
        MapCategory.ALL -> LocalizedText("All", "सर्व", "सभी").get(language)
        MapCategory.TEMPLE -> LocalizedText("Temple", "मंदिर", "मंदिर").get(language)
        MapCategory.HOTEL -> LocalizedText("Hotels", "हॉटेल्स", "होटल").get(language)
        MapCategory.FOOD -> LocalizedText("Food", "भोजनालय", "भोजन").get(language)
        MapCategory.PARKING -> LocalizedText("Parking", "पार्किंग", "पार्किंग").get(language)
        MapCategory.FACILITIES -> LocalizedText("Facilities", "सुविधा", "सुविधाएं").get(language)
        MapCategory.MEDICAL -> LocalizedText("Medical", "वैद्यकीय", "चिकित्सा").get(language)
        MapCategory.TRANSIT -> LocalizedText("Bus Stop", "बस स्थानक", "बस स्टॉप").get(language)
        MapCategory.ATTRACTION -> LocalizedText("Nearby", "जवळची ठिकाणे", "आसपास").get(language)
    }

    fun galleryCategoryLabel(cat: GalleryCategory, language: AppLanguage): String = when (cat) {
        GalleryCategory.ALL -> LocalizedText("All", "सर्व", "सभी").get(language)
        GalleryCategory.TEMPLE -> LocalizedText("Temple", "मंदिर", "मंदिर").get(language)
        GalleryCategory.SHANI_DEV -> LocalizedText("Shani Dev", "शनी देव", "शनि देव").get(language)
        GalleryCategory.SURROUNDINGS -> LocalizedText("Village", "गाव व परिसर", "गांव व परिसर").get(language)
        GalleryCategory.FOOD -> LocalizedText("Food", "भोजनालय", "भोजन").get(language)
        GalleryCategory.HOTELS -> LocalizedText("Hotels", "हॉटेल्स", "होटल").get(language)
        GalleryCategory.FESTIVALS -> LocalizedText("Festivals", "उत्सव", "उत्सव").get(language)
    }

    fun weatherConditionText(code: Int, language: AppLanguage): String = when (code) {
        0 -> LocalizedText("Clear Sky", "स्वच्छ आकाश", "साफ आसमान").get(language)
        1, 2 -> LocalizedText("Partly Cloudy", "अंशतः ढगाळ", "आंशिक बादल").get(language)
        3 -> LocalizedText("Overcast", "दाट ढगाळ", "घने बादल").get(language)
        45, 48 -> LocalizedText("Misty / Foggy", "धुके", "कोहरा / धुंध").get(language)
        51, 53, 55 -> LocalizedText("Light Drizzle", "हलकी रिमझिम", "हल्की बूंदाबांदी").get(language)
        61, 63 -> LocalizedText("Rain Showers", "पाऊस", "बारिश").get(language)
        65, 81, 82 -> LocalizedText("Heavy Rain", "मुसळधार पाऊस", "भारी बारिश").get(language)
        80 -> LocalizedText("Passing Showers", "पावसाच्या सरी", "बौछारें").get(language)
        95, 96, 99 -> LocalizedText("Thunderstorm", "मेघगर्जनेसह पाऊस", "आंधी-तूफान").get(language)
        else -> LocalizedText("Fair Weather", "सामान्य हवामान", "सामान्य मौसम").get(language)
    }
}
