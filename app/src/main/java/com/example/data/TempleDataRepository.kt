package com.example.data

import com.example.R
import com.example.model.AartiTimingItem
import com.example.model.CrowdAssessment
import com.example.model.CrowdLevel
import com.example.model.FactClassification
import com.example.model.FestivalScheduleItem
import com.example.model.FoodPlaceItem
import com.example.model.GalleryCategory
import com.example.model.GalleryPhotoItem
import com.example.model.HistoryChapter
import com.example.model.HotelItem
import com.example.model.LocalizedText
import com.example.model.MapCategory
import com.example.model.MapPinItem
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

object TempleDataRepository {
    const val TEMPLE_LAT = 19.3863
    const val TEMPLE_LON = 74.8286
    const val PIN_CODE = "414105"
    const val OFFICIAL_DEVASTHAN_URL = "https://www.shanishingnapur.com/"

    val dailyAartiSchedule: List<AartiTimingItem> = listOf(
        AartiTimingItem(
            id = "morning_aarti",
            name = LocalizedText("Morning Aarti (Kakad Aarti)", "पहाटेची आरती (काकड आरती)", "प्रातः आरती (काकड़ आरती)"),
            displayTime = "4:00 AM",
            hour24 = 4,
            minute = 0,
            description = LocalizedText(
                "Sacred dawn awakening prayers and oil abhishek before sunrise at the open-air Swayambhu Shila.",
                "सूर्योदयापूर्वी उघड्या स्वयंभू शिळेवर पहाटेची पवित्र काकड आरती व तैलाभिषेक.",
                "सूर्योदय से पूर्व खुले स्वयंभू शिला पर पवित्र प्रातःकालीन आरती एवं तैलाभिषेक।"
            )
        ),
        AartiTimingItem(
            id = "midday_aarti",
            name = LocalizedText("Midday Aarti (Madhyanha Aarti)", "दुपारची आरती (मध्यान्ह आरती)", "मध्याह्न आरती"),
            displayTime = "11:55 AM",
            hour24 = 11,
            minute = 55,
            description = LocalizedText(
                "Noon Mahapuja, Naivedya offering, and traditional Marathi Aarti chants.",
                "दुपारची महापूजा, नैवेद्य अर्पण आणि पारंपरिक आरती.",
                "दोपहर की महापूजा, नैवेद्य अर्पण और पारंपरिक आरती गान।"
            )
        ),
        AartiTimingItem(
            id = "evening_aarti",
            name = LocalizedText("Evening Aarti (Dhoop / Sandhya Aarti)", "संध्याकाळची आरती (धूप आरती)", "सायं आरती (धूप / संध्या आरती)"),
            displayTime = "6:00 PM",
            hour24 = 18,
            minute = 0,
            description = LocalizedText(
                "Twilight lamp lighting (Deepotsav) with brass bells, incense, and devotional chorus.",
                "संध्याकाळचे दीपप्रज्वलन, घंटानाद, धूप आणि भक्तिमय आरती.",
                "संध्याकाल में दीप प्रज्वलन, घंटानाद, धूप और भक्तिमय आरती।"
            )
        )
    )

    val festivals: List<FestivalScheduleItem> = listOf(
        FestivalScheduleItem(
            id = "shani_amavasya",
            title = LocalizedText("Shani Amavasya (New Moon Saturday)", "शनी अमावास्या", "शनि अमावस्या"),
            timingNote = LocalizedText("All-Day Continuous Darshan & Maha Abhishek", "अखंड २४ तास दर्शन व महाअभिषेक", "24 घंटे निरंतर दर्शन व महाभिषेक"),
            details = LocalizedText(
                "The single most auspicious day at Shani Shingnapur. Lakhs of devotees arrive; special extended queues, extra bus shuttles, and grand Palkhi procession are organized.",
                "शनी शिंगणापूरमधील सर्वात पवित्र दिवस. लाखो भाविक दर्शनासाठी येतात; विशेष दर्शन रांगा, जादा एसटी बसेस आणि पालखी सोहळा आयोजित केला जातो.",
                "शनि शिंगणापुर का सबसे पावन दिन। लाखों श्रद्धालु दर्शन हेतु आते हैं; विशेष कतारें, अतिरिक्त बसें और भव्य पालकी यात्रा आयोजित होती है।"
            )
        ),
        FestivalScheduleItem(
            id = "shani_jayanti",
            title = LocalizedText("Shani Jayanti (Vaishakh / Jyeshtha Amavasya)", "शनी जयंती उत्सव", "शनि जयंती महोत्सव"),
            timingNote = LocalizedText("Early Dawn Abhishek, Tailabhishek & Bhajan Sandhya", "पहाटे महाभिषेक, भजन संध्या व महाप्रसाद", "प्रातः महाभिषेक, भजन संध्या व महाप्रसाद"),
            details = LocalizedText(
                "Celebrated as the sacred birth anniversary of Lord Shani Dev with Rudrabhishek, Shani Chalisa recitations, and village-wide Mahaprasad.",
                "श्री शनी देवाचा जन्मोत्सव रुद्राभिषेक, शनी चालीसा पठण आणि महाप्रसादाने भक्तिभावाने साजरा केला जातो.",
                "भगवान शनि देव के जन्मोत्सव पर रुद्राभिषेक, शनि चालीसा पाठ और विशाल महाप्रसाद का आयोजन होता है।"
            )
        ),
        FestivalScheduleItem(
            id = "gudhi_padwa",
            title = LocalizedText("Gudhi Padwa & Diwali Padwa", "गुढीपाडवा व दिवाळी पाडवा", "गुड़ी पड़वा एवं दीपावली पड़वा"),
            timingNote = LocalizedText("Festive Floral Decoration & Deepotsav", "फुलांची सजावट व दीपोत्सव", "पुष्प शृंगार एवं दीपोत्सव"),
            details = LocalizedText(
                "The open-air temple courtyard glows with thousands of earthen oil lamps and marigold torans.",
                "मंदिराचा उघडा परिसर हजारो पणत्यांनी आणि झेंडूच्या तोरणांनी उजळून निघतो.",
                "मंदिर का खुला प्रांगण हजारों मिट्टी के दीपों और गेंदे की मालाओं से जगमगा उठता है।"
            )
        )
    )

    fun evaluateCurrentCrowd(istNow: Calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Kolkata"))): CrowdAssessment {
        val dayOfWeek = istNow.get(Calendar.DAY_OF_WEEK)
        val hour = istNow.get(Calendar.HOUR_OF_DAY)
        val isSaturday = dayOfWeek == Calendar.SATURDAY
        val isSunday = dayOfWeek == Calendar.SUNDAY

        val lastChecked = SimpleDateFormat("hh:mm a, EEE dd MMM", Locale.ENGLISH).apply {
            timeZone = TimeZone.getTimeZone("Asia/Kolkata")
        }.format(istNow.time)

        val level = when {
            isSaturday && hour in 6..13 -> CrowdLevel.VERY_HIGH
            isSaturday && hour in 17..21 -> CrowdLevel.VERY_HIGH
            isSaturday -> CrowdLevel.HIGH
            isSunday && hour in 8..13 -> CrowdLevel.HIGH
            isSunday && hour in 16..20 -> CrowdLevel.MEDIUM
            hour in 9..13 || hour in 17..20 -> CrowdLevel.MEDIUM
            else -> CrowdLevel.LOW
        }

        val waitText = when (level) {
            CrowdLevel.LOW -> LocalizedText("15 – 30 mins (typical)", "१५ – ३० मिनिटे (अंदाजे)", "15 – 30 मिनट (अनुमानित)")
            CrowdLevel.MEDIUM -> LocalizedText("40 – 75 mins (typical)", "४० – ७५ मिनिटे (अंदाजे)", "40 – 75 मिनट (अनुमानित)")
            CrowdLevel.HIGH -> LocalizedText("1.5 – 2.5 hours (typical)", "१.५ – २.५ तास (अंदाजे)", "1.5 – 2.5 घंटे (अनुमानित)")
            CrowdLevel.VERY_HIGH -> LocalizedText("2.5 – 4+ hours (Saturday peak)", "२.५ – ४+ तास (शनिवार गर्दी)", "2.5 – 4+ घंटे (शनिवार भीड़)")
        }

        val summaryText = when (level) {
            CrowdLevel.LOW -> LocalizedText(
                "Peaceful darshan window on typical weekdays and late/early hours.",
                "सध्या शांत व सुलभ दर्शनाची वेळ आहे.",
                "इस समय शांतिपूर्ण और सुगम दर्शन की संभावना है।"
            )
            CrowdLevel.MEDIUM -> LocalizedText(
                "Steady flow of devotees around midday or evening Aarti.",
                "दुपार किंवा संध्याकाळच्या आरतीमुळे मध्यम गर्दी अपेक्षित आहे.",
                "दोपहर या शाम की आरती के कारण मध्यम भीड़ अपेक्षित है।"
            )
            CrowdLevel.HIGH -> LocalizedText(
                "Heavy devotee footfall expected. Keep drinking water and allow extra queue time.",
                "भाविकांची चांगली गर्दी अपेक्षित आहे. रांगेसाठी जादा वेळ ठेवा.",
                "श्रद्धालुओं की अच्छी भीड़ अपेक्षित है। कतार के लिए अतिरिक्त समय रखें।"
            )
            CrowdLevel.VERY_HIGH -> LocalizedText(
                "Peak Saturday rush window at Shri Shani Shingnapur. Expect extended darshan queues and busy parking.",
                "शनिवारची सर्वाधिक गर्दीची वेळ. दर्शनाच्या लांब रांगा व पार्किंगमध्ये गर्दी अपेक्षित आहे.",
                "शनिवार का सर्वाधिक भीड़ वाला समय। लंबी कतारों और पार्किंग में व्यस्तता की उम्मीद रखें।"
            )
        }

        val bestTime = if (isSaturday) {
            LocalizedText(
                "On Saturdays: Arrive before 5:30 AM or after 9:00 PM for shorter queues. Weekdays (Tue–Thu) offer the calmest darshan.",
                "शनिवारी: पहाटे ५:३० पूर्वी किंवा रात्री ९ नंतर दर्शन घ्या. मंगळवार ते गुरुवार सर्वात कमी गर्दी असते.",
                "शनिवार को सुबह 5:30 से पहले या रात 9 बजे के बाद आएं। मंगलवार से गुरुवार सबसे शांत दर्शन होते हैं।"
            )
        } else {
            LocalizedText(
                "Best Darshan Window: 4:30 AM – 7:00 AM or 8:00 PM – 10:00 PM (Mon–Fri).",
                "उत्तम दर्शन वेळ: पहाटे ४:३० – ७:०० किंवा रात्री ८:०० – १०:०० (सोमवार–शुक्रवार).",
                "सर्वोत्तम दर्शन समय: सुबह 4:30 – 7:00 या रात 8:00 – 10:00 (सोमवार–शुक्रवार)।"
            )
        }

        return CrowdAssessment(
            level = level,
            isSaturday = isSaturday,
            estimatedWait = waitText,
            summary = summaryText,
            bestTimeRecommendation = bestTime,
            lastCheckedIst = lastChecked,
            isLiveSensorAvailable = false
        )
    }

    val hotels: List<HotelItem> = listOf(
        HotelItem(
            id = "hotel_shani_swagat",
            name = LocalizedText("Hotel Shani Swagat", "हॉटेल शनी स्वागत", "होटल शनि स्वागत"),
            category = LocalizedText("Featured Hotel & Family Stay", "प्रमुख हॉटेल व कौटुंबिक निवास", "प्रमुख होटल एवं पारिवारिक आवास"),
            distanceMeters = 190,
            latitude = 19.3849,
            longitude = 74.8272,
            priceGuidance = LocalizedText(
                "Approx. ₹1,200 – ₹2,800 / night (varies on Saturdays)",
                "अंदाजे ₹१,२०० – ₹२,८०० / रात्र (शनिवारी बदलू शकते)",
                "अनुमानित ₹1,200 – ₹2,800 / रात (शनिवार को परिवर्तन संभव)"
            ),
            contactNote = LocalizedText(
                "Reception desk on Temple Main Road • Verify current availability on arrival or Google Maps",
                "मंदिर मुख्य रस्त्यावर स्वागत कक्ष • आगमनापूर्वी उपलब्धता तपासा",
                "मंदिर मुख्य मार्ग पर रिसेप्शन • आगमन से पहले उपलब्धता की पुष्टि करें"
            ),
            phoneNumber = null,
            amenities = listOf(
                LocalizedText("AC & Non-AC Rooms", "एसी व नॉन-एसी खोल्या", "एसी व नॉन-एसी कमरे"),
                LocalizedText("Pure Veg Dining", "शुद्ध शाकाहारी भोजन", "शुद्ध शाकाहारी भोजन"),
                LocalizedText("Car Parking", "कार पार्किंग", "कार पार्किंग"),
                LocalizedText("2 Min Walk", "२ मिनिटे चालत", "2 मिनट पैदल")
            ),
            description = LocalizedText(
                "Well-known devotee-friendly hotel located steps away from Shri Shani Shingnapur Temple with clean family rooms, hot water for early 4:00 AM Kakad Aarti, and pure vegetarian dining.",
                "श्री शनी शिंगणापूर मंदिरापासून हाकेच्या अंतरावर असलेले प्रसिद्ध हॉटेल. पहाटेच्या आरतीसाठी गरम पाणी, स्वच्छ खोल्या आणि शुद्ध शाकाहारी भोजन उपलब्ध.",
                "श्री शनि शिंगणापुर मंदिर के निकट स्थित प्रसिद्ध होटल। सुबह 4 बजे की आरती हेतु गर्म पानी, स्वच्छ पारिवारिक कमरे और शुद्ध शाकाहारी भोजन उपलब्ध।"
            ),
            imageRes = R.drawable.img_hotel_shani_swagat_1796524071649,
            isFeatured = true
        ),
        HotelItem(
            id = "devasthan_bhakta_niwas",
            name = LocalizedText("Shri Shaneshwar Bhakta Niwas (Trust)", "श्री शनैश्वर भक्त निवास (देवस्थान)", "श्री शनैश्वर भक्त निवास (ट्रस्ट)"),
            category = LocalizedText("Devasthan Trust Guest House", "देवस्थान ट्रस्ट भक्त निवास", "देवस्थान ट्रस्ट भक्त निवास"),
            distanceMeters = 280,
            latitude = 19.3878,
            longitude = 74.8265,
            priceGuidance = LocalizedText(
                "Budget Trust Tariff (Nominal donation-based rooms; verify at Trust office)",
                "माफक देवस्थान दर (ट्रस्ट कार्यालयात खात्री करा)",
                "किफायती ट्रस्ट शुल्क (देवस्थान कार्यालय में पुष्टि करें)"
            ),
            contactNote = LocalizedText(
                "Managed by Shri Shaneshwar Devasthan Trust • Carry valid Govt Photo ID",
                "श्री शनैश्वर देवस्थान ट्रस्ट संचलित • वैध ओळखपत्र आवश्यक",
                "श्री शनैश्वर देवस्थान ट्रस्ट द्वारा संचालित • वैध पहचान पत्र अनिवार्य"
            ),
            phoneNumber = null,
            amenities = listOf(
                LocalizedText("Trust Managed", "देवस्थान संचलित", "ट्रस्ट संचालित"),
                LocalizedText("Family & Dormitory", "कौटुंबिक व हॉल", "परिवार व डॉर्मिटरी"),
                LocalizedText("Near Prasadalay", "प्रसादालयाजवळ", "प्रसादालय के पास")
            ),
            description = LocalizedText(
                "Official pilgrim accommodation managed by the temple trust offering modest, hygienic rooms and dormitory halls close to the temple and Bhojanalay.",
                "मंदिर ट्रस्टद्वारे संचालित स्वच्छ व सुरक्षित भक्त निवास. मंदिर आणि भोजनालयाच्या अगदी जवळ.",
                "मंदिर ट्रस्ट द्वारा संचालित स्वच्छ और सुरक्षित यात्री निवास, मंदिर व भोजनालय के निकट।"
            ),
            imageRes = R.drawable.img_shani_temple_hero_1796524068108
        ),
        HotelItem(
            id = "hotel_shani_krupa",
            name = LocalizedText("Hotel Shani Krupa & Lodge", "हॉटेल शनी कृपा व लॉज", "होटल शनि कृपा एवं लॉज"),
            category = LocalizedText("Budget Lodge & Guest House", "बजेट लॉज व गेस्ट हाऊस", "बजट लॉज एवं गेस्ट हाउस"),
            distanceMeters = 260,
            latitude = 19.3842,
            longitude = 74.8298,
            priceGuidance = LocalizedText(
                "Approx. ₹800 – ₹1,800 / night (verify directly)",
                "अंदाजे ₹८०० – ₹१,८०० / रात्र",
                "अनुमानित ₹800 – ₹1,800 / रात"
            ),
            contactNote = LocalizedText(
                "East Approach Road, Shingnapur • Walk-in & direct booking",
                "पूर्व रस्ता, शिंगणापूर • थेट बुकिंग उपलब्ध",
                "पूर्व मार्ग, शिंगणापुर • सीधी बुकिंग उपलब्ध"
            ),
            phoneNumber = null,
            amenities = listOf(
                LocalizedText("Budget Friendly", "किफायतशीर", "बजट अनुकूल"),
                LocalizedText("24x7 Check-in", "२४ तास चेक-इन", "24x7 चेक-इन"),
                LocalizedText("Group Rooms", "गट खोल्या", "समूह कमरे")
            ),
            description = LocalizedText(
                "Practical overnight and freshen-up lodge popular with travelling families and groups visiting from Pune, Shirdi, and Chhatrapati Sambhajinagar.",
                "पुणे, शिर्डी आणि छत्रपती संभाजीनगर येथून येणाऱ्या कुटुंबांसाठी व गटांसाठी सोयीचे लॉज.",
                "पुणे, शिरडी और छत्रपति संभाजीनगर से आने वाले परिवारों व समूहों के लिए सुविधाजनक लॉज।"
            ),
            imageRes = R.drawable.img_hotel_shani_swagat_1796524071649
        ),
        HotelItem(
            id = "hotel_sai_shani_residency",
            name = LocalizedText("Hotel Sai Shani Residency", "हॉटेल साई शनी रेसिडेन्सी", "होटल साईं शनि रेजीडेंसी"),
            category = LocalizedText("Comfort Hotel & Parking", "कम्फर्ट हॉटेल व पार्किंग", "कम्फर्ट होटल एवं पार्किंग"),
            distanceMeters = 510,
            latitude = 19.3828,
            longitude = 74.8255,
            priceGuidance = LocalizedText(
                "Approx. ₹1,500 – ₹3,200 / night (verify directly)",
                "अंदाजे ₹१,५०० – ₹३,२०० / रात्र",
                "अनुमानित ₹1,500 – ₹3,200 / रात"
            ),
            contactNote = LocalizedText(
                "Sonai–Shingnapur Approach Road • Spacious vehicle parking",
                "सोनई–शिंगणापूर रस्ता • प्रशस्त वाहन पार्किंग",
                "सोनई–शिंगणापुर मुख्य मार्ग • विशाल वाहन पार्किंग"
            ),
            phoneNumber = null,
            amenities = listOf(
                LocalizedText("Spacious Parking", "प्रशस्त पार्किंग", "विशाल पार्किंग"),
                LocalizedText("AC Deluxe", "एसी डिलक्स", "एसी डीलक्स"),
                LocalizedText("Hot Water", "गरम पाणी", "गर्म पानी")
            ),
            description = LocalizedText(
                "Quiet, comfortable rooms slightly outside the crowded main market lane with easy car and bus access toward Shirdi and Ahilyanagar.",
                "मुख्य बाजारपेठेतील गर्दीपासून थोडे दूर शांत खोल्या आणि शिर्डी-अहिल्यानगर महामार्गासाठी सुलभ प्रवेश.",
                "मुख्य बाजार की भीड़ से थोड़ा दूर शांत कमरे, शिरडी और अहिल्यानगर मार्ग से सुगम पहुंच।"
            ),
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        )
    )

    val foodPlaces: List<FoodPlaceItem> = listOf(
        FoodPlaceItem(
            id = "bhojanalay_shingnapur",
            name = LocalizedText("Bhojanalay of Shingnapur (Prasadalay)", "शिंगणापूर भोजनालय (प्रसादालय)", "शिंगणापुर भोजनालय (प्रसादालय)"),
            category = LocalizedText("Temple Community Dining Hall", "मंदिर देवस्थान प्रसादालय", "मंदिर देवस्थान प्रसादालय"),
            distanceMeters = 140,
            latitude = 19.3872,
            longitude = 74.8295,
            mealAvailability = listOf(
                LocalizedText("Lunch", "दुपारचे जेवण", "दोपहर भोजन"),
                LocalizedText("Dinner", "रात्रीचे जेवण", "रात्रि भोजन")
            ),
            specialties = listOf(
                LocalizedText("Sattvik Mahaprasad Thali", "सात्त्विक महाप्रसाद थाळी", "सात्विक महाप्रसाद थाली"),
                LocalizedText("Dal, Bhaji, Chapati & Rice", "वरण-भात, भाजी, पोळी", "दाल, सब्जी, रोटी व चावल")
            ),
            priceGuidance = LocalizedText(
                "Nominal Prasad Coupon / Annadaan (verify coupon counter timings)",
                "माफक प्रसाद कूपन (कूपन काउंटरवर वेळ तपासा)",
                "न्यूनतम प्रसाद कूपन (काउंटर पर समय की पुष्टि करें)"
            ),
            timings = LocalizedText("Typically 11:00 AM – 3:00 PM & 6:30 PM – 9:30 PM", "साधारण ११:०० – ३:०० व सायं ६:३० – ९:३०", "सामान्यतः सुबह 11:00 – 3:00 व शाम 6:30 – 9:30"),
            isPureVeg = true,
            isMaharashtrian = true,
            description = LocalizedText(
                "Hygienic, devotional sattvik dining hall serving freshly prepared pure vegetarian Mahaprasad meals to thousands of visiting devotees daily.",
                "दररोज हजारो भाविकांसाठी ताजे, स्वच्छ व सात्त्विक शुद्ध शाकाहारी महाप्रसाद भोजन.",
                "प्रतिदिन हजारों श्रद्धालुओं के लिए ताजा, स्वच्छ और सात्विक शुद्ध शाकाहारी महाप्रसाद भोजन।"
            ),
            imageRes = R.drawable.img_maharashtrian_bhojanalay_1796524071516,
            isFeatured = true
        ),
        FoodPlaceItem(
            id = "hotel_shani_swagat_restaurant",
            name = LocalizedText("Hotel Shani Swagat Pure Veg Dining", "हॉटेल शनी स्वागत शुद्ध शाकाहारी", "होटल शनि स्वागत शुद्ध शाकाहारी"),
            category = LocalizedText("Family Pure Veg Restaurant", "कौटुंबिक शुद्ध शाकाहारी उपहारगृह", "पारिवारिक शुद्ध शाकाहारी रेस्तरां"),
            distanceMeters = 185,
            latitude = 19.3850,
            longitude = 74.8273,
            mealAvailability = listOf(
                LocalizedText("Breakfast", "नाश्ता", "नाश्ता"),
                LocalizedText("Lunch", "दुपारचे जेवण", "दोपहर भोजन"),
                LocalizedText("Dinner", "रात्रीचे जेवण", "रात्रि भोजन")
            ),
            specialties = listOf(
                LocalizedText("Maharashtrian Thali", "महाराष्ट्रीयन थाळी", "महाराष्ट्रीयन थाली"),
                LocalizedText("Poha, Misal & South Indian", "पोहे, मिसळ व दाक्षिणात्य", "पोहा, मिसल व साउथ इंडियन"),
                LocalizedText("Upvas (Fasting) Dishes", "उपवासाचे पदार्थ", "उपवास (व्रत) भोजन")
            ),
            priceGuidance = LocalizedText("Approx. ₹60 – ₹240 per meal", "अंदाजे ₹६० – ₹२४० प्रति व्यक्ती", "अनुमानित ₹60 – ₹240 प्रति व्यक्ति"),
            timings = LocalizedText("7:00 AM – 10:30 PM", "सकाळी ७:०० – रात्री १०:३०", "सुबह 7:00 – रात 10:30"),
            isPureVeg = true,
            isMaharashtrian = true,
            description = LocalizedText(
                "Convenient dining attached to Hotel Shani Swagat offering clean family seating, early breakfast after morning Darshan, Maharashtrian thalis, and fasting-friendly Sabudana Khichdi.",
                "सकाळच्या दर्शनानंतर स्वच्छ नाश्ता, महाराष्ट्रीयन थाळी आणि उपवासाचे पदार्थ उपलब्ध असलेले कौटुंबिक हॉटेल.",
                "सुबह के दर्शन के बाद स्वच्छ नाश्ता, महाराष्ट्रीयन थाली और व्रत हेतु साबूदाना खिचड़ी उपलब्ध।"
            ),
            imageRes = R.drawable.img_hotel_shani_swagat_1796524071649,
            isFeatured = true
        ),
        FoodPlaceItem(
            id = "shingnapur_maharashtrian_khanaval",
            name = LocalizedText("Shingnapur Traditional Maharashtrian Khanaval", "शिंगणापूर पारंपरिक महाराष्ट्रीयन खानावळ", "शिंगणापुर पारंपरिक महाराष्ट्रीयन खानावळ"),
            category = LocalizedText("Authentic Rural Maharashtrian Meals", "अस्सल ग्रामीण महाराष्ट्रीयन जेवण", "असली ग्रामीण महाराष्ट्रीयन भोजन"),
            distanceMeters = 205,
            latitude = 19.3856,
            longitude = 74.8304,
            mealAvailability = listOf(
                LocalizedText("Lunch", "दुपारचे जेवण", "दोपहर भोजन"),
                LocalizedText("Dinner", "रात्रीचे जेवण", "रात्रि भोजन")
            ),
            specialties = listOf(
                LocalizedText("Jowar / Bajra Bhakri & Pithla", "ज्वारी-बाजरी भाकरी व पिठलं", "ज्वार-बाजरा भाकरी व पिठला"),
                LocalizedText("Shengdana Chutney & Thecha", "शेंगदाणा चटणी व ठेचा", "मूंगफली चटनी व ठेचा"),
                LocalizedText("Puran Poli (Weekends)", "पुरणपोळी", "पूरन पोली")
            ),
            priceGuidance = LocalizedText("Approx. ₹120 – ₹200 / thali", "अंदाजे ₹१२० – ₹२०० / थाळी", "अनुमानित ₹120 – ₹200 / थाली"),
            timings = LocalizedText("11:30 AM – 3:30 PM & 7:00 PM – 10:00 PM", "११:३० – ३:३० व ७:०० – १०:००", "11:30 – 3:30 व शाम 7:00 – 10:00"),
            isPureVeg = true,
            isMaharashtrian = true,
            description = LocalizedText(
                "Home-style Ahilyanagar district flavors with hot hand-patted jowar bhakri, rustic pithla, matki usal, and cooling buttermilk (Taak).",
                "गरमागरम ज्वारीची भाकरी, झणझणीत पिठलं, मटकी उसळ आणि ताक असलेले घरगुती अस्सल महाराष्ट्रीयन जेवण.",
                "गरमा-गरम ज्वार भाकरी, पारंपरिक पिठला, मटकी उसल और ठंडे छाछ के साथ घरेलू महाराष्ट्रीयन भोजन।"
            ),
            imageRes = R.drawable.img_maharashtrian_bhojanalay_1796524071516
        ),
        FoodPlaceItem(
            id = "shri_shani_nashta_upvas",
            name = LocalizedText("Temple Market Nashta & Upvas Stalls", "मंदिर परिसर नाश्ता व उपवास केंद्र", "मंदिर बाजार नाश्ता एवं उपवास केंद्र"),
            category = LocalizedText("Quick Breakfast & Fasting Food", "त्वरित नाश्ता व फराळ", "त्वरित नाश्ता एवं फलाहार"),
            distanceMeters = 120,
            latitude = 19.3854,
            longitude = 74.8283,
            mealAvailability = listOf(
                LocalizedText("Breakfast", "नाश्ता", "नाश्ता"),
                LocalizedText("Evening Snacks", "संध्याकाळचा खाऊ", "शाम का नाश्ता")
            ),
            specialties = listOf(
                LocalizedText("Kanda Poha & Upma", "कांदेपोहे व उपमा", "कांदा पोहा व उपमा"),
                LocalizedText("Sabudana Khichdi & Vada", "साबुदाणा खिचडी व वडा", "साबूदाना खिचड़ी व बड़ा"),
                LocalizedText("Fresh Sugarcane Juice & Tea", "ताजा ऊसाचा रस व चहा", "ताजा गन्ने का रस व चाय")
            ),
            priceGuidance = LocalizedText("Approx. ₹20 – ₹80 per item", "अंदाजे ₹२० – ₹८०", "अनुमानित ₹20 – ₹80"),
            timings = LocalizedText("5:30 AM – 9:00 PM", "पहाटे ५:३० – रात्री ९:००", "सुबह 5:30 – रात 9:00"),
            isPureVeg = true,
            isMaharashtrian = true,
            description = LocalizedText(
                "Ideal for Saturday fasting devotees seeking warm Sabudana Khichdi, peanuts, curd, fresh tea, and sugarcane juice right outside the darshan complex.",
                "शनिवारी उपवास करणाऱ्या भाविकांसाठी साबुदाणा खिचडी, दही, ताजा ऊसाचा रस आणि गरम चहाची सोय.",
                "शनिवार व्रत रखने वाले श्रद्धालुओं के लिए साबूदाना खिचड़ी, दही, ताजा गन्ने का रस और चाय उपलब्ध।"
            ),
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        )
    )

    val mapPins: List<MapPinItem> = listOf(
        MapPinItem(
            id = "pin_temple",
            name = LocalizedText("Shri Shani Shingnapur Temple", "श्री शनी शिंगणापूर मंदिर", "श्री शनि शिंगणापुर मंदिर"),
            category = MapCategory.TEMPLE,
            latitude = TEMPLE_LAT,
            longitude = TEMPLE_LON,
            address = LocalizedText("Shani Shingnapur, Tal. Newasa, Ahilyanagar, MH 414105", "शनी शिंगणापूर, ता. नेवासा, अहिल्यानगर ४१४१०५", "शनि शिंगणापुर, ता. नेवासा, अहिल्यानगर 414105"),
            details = LocalizedText("Open-air Swayambhu black stone shrine (Chautara) of Lord Shani Dev. Open 24 hours for Darshan.", "श्री शनी देवाचा उघडा स्वयंभू चौथरा. २४ तास दर्शनासाठी खुले.", "भगवान शनि देव का खुला स्वयंभू शिला चबूतरा। दर्शन हेतु 24 घंटे खुला।"),
            distanceFromTempleMeters = 0,
            imageRes = R.drawable.img_shani_temple_hero_1796524068108
        ),
        MapPinItem(
            id = "pin_hotel_swagat",
            name = LocalizedText("Hotel Shani Swagat", "हॉटेल शनी स्वागत", "होटल शनि स्वागत"),
            category = MapCategory.HOTEL,
            latitude = 19.3849,
            longitude = 74.8272,
            address = LocalizedText("Temple Main Approach Road, Shingnapur 414105", "मंदिर मुख्य रस्ता, शिंगणापूर ४१४१०५", "मंदिर मुख्य मार्ग, शिंगणापुर 414105"),
            details = LocalizedText("Featured pilgrimage hotel & pure veg dining ~190m from temple gate.", "मंदिरापासून अवघ्या १९० मीटरवर प्रमुख हॉटेल व शुद्ध शाकाहारी भोजन.", "मंदिर से लगभग 190 मीटर दूर प्रमुख होटल व शुद्ध शाकाहारी भोजन।"),
            distanceFromTempleMeters = 190,
            imageRes = R.drawable.img_hotel_shani_swagat_1796524071649
        ),
        MapPinItem(
            id = "pin_bhojanalay",
            name = LocalizedText("Bhojanalay of Shingnapur", "शिंगणापूर भोजनालय (प्रसादालय)", "शिंगणापुर भोजनालय (प्रसादालय)"),
            category = MapCategory.FOOD,
            latitude = 19.3872,
            longitude = 74.8295,
            address = LocalizedText("North Temple Complex, Shani Shingnapur", "उत्तर मंदिर परिसर, शनी शिंगणापूर", "उत्तर मंदिर परिसर, शनि शिंगणापुर"),
            details = LocalizedText("Pure vegetarian sattvik Mahaprasad dining hall for visiting devotees.", "भाविकांसाठी सात्त्विक शुद्ध शाकाहारी महाप्रसाद भोजनालय.", "श्रद्धालुओं के लिए सात्विक शुद्ध शाकाहारी महाप्रसाद भोजनालय।"),
            distanceFromTempleMeters = 140,
            imageRes = R.drawable.img_maharashtrian_bhojanalay_1796524071516
        ),
        MapPinItem(
            id = "pin_bhakta_niwas",
            name = LocalizedText("Shri Shaneshwar Bhakta Niwas", "श्री शनैश्वर भक्त निवास", "श्री शनैश्वर भक्त निवास"),
            category = MapCategory.HOTEL,
            latitude = 19.3878,
            longitude = 74.8265,
            address = LocalizedText("Devasthan Trust Campus, Shingnapur", "देवस्थान ट्रस्ट परिसर, शिंगणापूर", "देवस्थान ट्रस्ट परिसर, शिंगणापुर"),
            details = LocalizedText("Temple trust pilgrim guest rooms and family halls.", "देवस्थान ट्रस्टचे भाविक निवास व कौटुंबिक खोल्या.", "देवस्थान ट्रस्ट के यात्री निवास एवं पारिवारिक कमरे।"),
            distanceFromTempleMeters = 280,
            imageRes = R.drawable.img_shani_temple_hero_1796524068108
        ),
        MapPinItem(
            id = "pin_hotel_krupa",
            name = LocalizedText("Hotel Shani Krupa & Lodge", "हॉटेल शनी कृपा व लॉज", "होटल शनि कृपा एवं लॉज"),
            category = MapCategory.HOTEL,
            latitude = 19.3842,
            longitude = 74.8298,
            address = LocalizedText("East Temple Road, Shingnapur 414105", "पूर्व मंदिर रस्ता, शिंगणापूर", "पूर्व मंदिर मार्ग, शिंगणापुर"),
            details = LocalizedText("Budget rooms and group stay ~260m from shrine.", "मंदिरापासून २६० मीटरवर बजेट खोल्या व लॉज.", "मंदिर से 260 मीटर दूर बजट कमरे और लॉज।"),
            distanceFromTempleMeters = 260,
            imageRes = R.drawable.img_hotel_shani_swagat_1796524071649
        ),
        MapPinItem(
            id = "pin_hotel_sai_shani",
            name = LocalizedText("Hotel Sai Shani Residency", "हॉटेल साई शनी रेसिडेन्सी", "होटल साईं शनि रेजीडेंसी"),
            category = MapCategory.HOTEL,
            latitude = 19.3828,
            longitude = 74.8255,
            address = LocalizedText("Sonai Road, Shani Shingnapur 414105", "सोनई रस्ता, शनी शिंगणापूर", "सोनई मार्ग, शनि शिंगणापुर"),
            details = LocalizedText("Comfort AC hotel with dedicated vehicle parking.", "प्रशस्त पार्किंगसह आरामदायक एसी हॉटेल.", "विशाल पार्किंग के साथ आरामदायक एसी होटल।"),
            distanceFromTempleMeters = 510,
            imageRes = R.drawable.img_hotel_shani_swagat_1796524071649
        ),
        MapPinItem(
            id = "pin_khanaval",
            name = LocalizedText("Maharashtrian Traditional Khanaval", "पारंपरिक महाराष्ट्रीयन खानावळ", "पारंपरिक महाराष्ट्रीयन खानावळ"),
            category = MapCategory.FOOD,
            latitude = 19.3856,
            longitude = 74.8304,
            address = LocalizedText("East Market Lane, Shingnapur", "पूर्व बाजार गल्ली, शिंगणापूर", "पूर्व बाजार गली, शिंगणापुर"),
            details = LocalizedText("Fresh jowar bhakri, pithla, sabzi, and pure veg Maharashtrian thali.", "गरम ज्वारी भाकरी, पिठलं आणि शुद्ध शाकाहारी थाळी.", "गरम ज्वार भाकरी, पिठला और शुद्ध शाकाहारी थाली।"),
            distanceFromTempleMeters = 205,
            imageRes = R.drawable.img_maharashtrian_bhojanalay_1796524071516
        ),
        MapPinItem(
            id = "pin_nashta_stalls",
            name = LocalizedText("Market Nashta & Upvas Stalls", "नाश्ता व उपवास केंद्र", "नाश्ता एवं उपवास केंद्र"),
            category = MapCategory.FOOD,
            latitude = 19.3854,
            longitude = 74.8283,
            address = LocalizedText("Main Temple Market Road", "मुख्य मंदिर बाजार रस्ता", "मुख्य मंदिर बाजार मार्ग"),
            details = LocalizedText("Morning poha, Sabudana Khichdi for fasting, tea & sugarcane juice.", "सकाळचे पोहे, उपवासाची साबुदाणा खिचडी, चहा व ऊसाचा रस.", "सुबह का पोहा, व्रत की साबूदाना खिचड़ी, चाय व गन्ने का रस।"),
            distanceFromTempleMeters = 120,
            imageRes = R.drawable.img_maharashtrian_bhojanalay_1796524071516
        ),
        MapPinItem(
            id = "pin_main_parking",
            name = LocalizedText("Devasthan Main Vehicle Parking", "देवस्थान मुख्य वाहन पार्किंग", "देवस्थान मुख्य वाहन पार्किंग"),
            category = MapCategory.PARKING,
            latitude = 19.3832,
            longitude = 74.8268,
            address = LocalizedText("South Approach Ground, Shingnapur", "दक्षिण प्रवेश मैदान, शिंगणापूर", "दक्षिण प्रवेश मैदान, शिंगणापुर"),
            details = LocalizedText("Large organized parking zone for cars, two-wheelers, and tourist buses.", "कार, दुचाकी आणि पर्यटक बसेससाठी मोठे पार्किंग.", "कार, दोपहिया और टूरिस्ट बसों के लिए बड़ी पार्किंग।"),
            distanceFromTempleMeters = 390,
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        ),
        MapPinItem(
            id = "pin_east_parking",
            name = LocalizedText("East Gate Overflow Parking", "पूर्व द्वार वाहन पार्किंग", "पूर्व द्वार पार्किंग"),
            category = MapCategory.PARKING,
            latitude = 19.3875,
            longitude = 74.8322,
            address = LocalizedText("East Bypass Road, Shingnapur", "पूर्व बायपास रस्ता, शिंगणापूर", "पूर्व बाईपास मार्ग, शिंगणापुर"),
            details = LocalizedText("Additional parking zone especially helpful on Saturdays and festivals.", "शनिवार व सणांच्या दिवशी उपयुक्त अतिरिक्त पार्किंग.", "शनिवार और त्योहारों के दिन उपयोगी अतिरिक्त पार्किंग।"),
            distanceFromTempleMeters = 400,
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        ),
        MapPinItem(
            id = "pin_toilets",
            name = LocalizedText("Public Restrooms & Washroom Complex", "सार्वजनिक स्वच्छतागृह संकुल", "सार्वजनिक शौचालय परिसर"),
            category = MapCategory.FACILITIES,
            latitude = 19.3869,
            longitude = 74.8276,
            address = LocalizedText("West Darshan Queue Courtyard", "पश्चिम दर्शन रांग परिसर", "पश्चिम दर्शन कतार परिसर"),
            details = LocalizedText("Maintained public toilets, hand-wash stations, and bathing area for devotees.", "भाविकांसाठी स्वच्छतागृह व स्नानगृह सुविधा.", "श्रद्धालुओं हेतु स्वच्छ शौचालय व स्नानागार सुविधा।"),
            distanceFromTempleMeters = 125,
            imageRes = R.drawable.img_shani_temple_hero_1796524068108
        ),
        MapPinItem(
            id = "pin_water",
            name = LocalizedText("RO Drinking Water Kendra", "शुद्ध पिण्याचे पाणी केंद्र (RO)", "आरओ पेयजल केंद्र"),
            category = MapCategory.FACILITIES,
            latitude = 19.3867,
            longitude = 74.8291,
            address = LocalizedText("Temple North Courtyard", "मंदिर उत्तर प्रांगण", "मंदिर उत्तर प्रांगण"),
            details = LocalizedText("Free filtered cool drinking water provided for all visiting devotees.", "सर्व भाविकांसाठी मोफत थंड शुद्ध पिण्याचे पाणी.", "सभी श्रद्धालुओं के लिए निःशुल्क शीतल शुद्ध पेयजल।"),
            distanceFromTempleMeters = 70,
            imageRes = R.drawable.img_shani_shila_sanctum_1796524068476
        ),
        MapPinItem(
            id = "pin_atm",
            name = LocalizedText("Bank & ATM Centre (Main Market)", "बँक व एटीएम केंद्र", "बैंक एवं एटीएम केंद्र"),
            category = MapCategory.FACILITIES,
            latitude = 19.3846,
            longitude = 74.8281,
            address = LocalizedText("Main Market Road, Shingnapur 414105", "मुख्य बाजार रस्ता, शिंगणापूर", "मुख्य बाजार मार्ग, शिंगणापुर"),
            details = LocalizedText("ATM cash withdrawal & UCO Bank lockless branch landmark nearby.", "एटीएम सुविधा व प्रसिद्ध कुलूपरहित बँक शाखा परिसर.", "एटीएम सुविधा और प्रसिद्ध बिना ताले वाली बैंक शाखा के निकट।"),
            distanceFromTempleMeters = 195,
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        ),
        MapPinItem(
            id = "pin_medical",
            name = LocalizedText("Primary Health Centre & First Aid", "प्राथमिक आरोग्य केंद्र व प्रथमोपचार", "प्राथमिक स्वास्थ्य केंद्र एवं प्राथमिक उपचार"),
            category = MapCategory.MEDICAL,
            latitude = 19.3822,
            longitude = 74.8289,
            address = LocalizedText("Hospital Road, Shani Shingnapur", "रुग्णालय रस्ता, शनी शिंगणापूर", "अस्पताल मार्ग, शनि शिंगणापुर"),
            details = LocalizedText("Local medical aid, pharmacy, and ambulance access (Emergency 108).", "स्थानिक वैद्यकीय मदत, औषधालय व रुग्णवाहिका (१०८).", "स्थानीय चिकित्सा सहायता, फार्मेसी और एंबुलेंस संपर्क (108)।"),
            distanceFromTempleMeters = 460,
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        ),
        MapPinItem(
            id = "pin_bus_stand",
            name = LocalizedText("Shani Shingnapur MSRTC Bus Stand", "शनी शिंगणापूर एसटी बस स्थानक", "शनि शिंगणापुर एसटी बस स्टैंड"),
            category = MapCategory.TRANSIT,
            latitude = 19.3836,
            longitude = 74.8285,
            address = LocalizedText("ST Stand Road, Shingnapur 414105", "बस स्थानक रस्ता, शिंगणापूर", "बस स्टैंड मार्ग, शिंगणापुर"),
            details = LocalizedText("Regular MSRTC buses to Ahilyanagar, Shirdi, Pune, Newasa, and Chhatrapati Sambhajinagar.", "अहिल्यानगर, शिर्डी, पुणे व नेवासा येथे नियमित एसटी बस सेवा.", "अहिल्यानगर, शिरडी, पुणे और नेवासा के लिए नियमित एसटी बसें।"),
            distanceFromTempleMeters = 300,
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        ),
        MapPinItem(
            id = "pin_udasin_math",
            name = LocalizedText("Udasin Maharaj Math & Village Walk", "उदासीन महाराज मठ व गाव परिसर", "उदासीन महाराज मठ एवं ग्राम दर्शन"),
            category = MapCategory.ATTRACTION,
            latitude = 19.3881,
            longitude = 74.8289,
            address = LocalizedText("Old Village Lane, Shani Shingnapur", "जुनी गाव गल्ली, शनी शिंगणापूर", "पुरानी ग्राम गली, शनि शिंगणापुर"),
            details = LocalizedText("Historic spiritual math and traditional village lanes known for doorless homes.", "ऐतिहासिक मठ आणि दरवाजे नसलेल्या पारंपरिक घरांची गल्ली.", "ऐतिहासिक मठ और बिना दरवाजे वाले पारंपरिक घरों की गली।"),
            distanceFromTempleMeters = 200,
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        ),
        MapPinItem(
            id = "pin_sonai_junction",
            name = LocalizedText("Sonai Town & Highway Junction", "सोनई शहर व महामार्ग जोडणी", "सोनई नगर एवं राजमार्ग जंक्शन"),
            category = MapCategory.ATTRACTION,
            latitude = 19.3715,
            longitude = 74.8190,
            address = LocalizedText("Sonai – Shingnapur Road (5 km)", "सोनई – शिंगणापूर रस्ता", "सोनई – शिंगणापुर मार्ग"),
            details = LocalizedText("Nearest major town junction connecting to Pune–Chhatrapati Sambhajinagar highway.", "पुणे–छत्रपती संभाजीनगर महामार्गाला जोडणारे जवळचे शहर.", "पुणे–छत्रपति संभाजीनगर राजमार्ग से जुड़ने वाला निकटतम कस्बा।"),
            distanceFromTempleMeters = 1950,
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        )
    )

    val historyChapters: List<HistoryChapter> = listOf(
        HistoryChapter(
            id = "discovery",
            number = 1,
            title = LocalizedText(
                "Discovery of the Sacred Swayambhu Idol",
                "स्वयंभू शनी शिळेचा प्रादुर्भाव",
                "स्वयंभू शनि शिला की प्राप्ति की कथा"
            ),
            classification = FactClassification.RELIGIOUS_TRADITION,
            summary = LocalizedText(
                "How a heavy black stone drifted down the Panashnala river during a great flood centuries ago.",
                "अनेक शतकांपूर्वी पानसनाला नदीच्या पुरात वाहून आलेली पवित्र काळी शिळा.",
                "सदियों पहले पानसनाला नदी की बाढ़ में बहकर आई पावन काली शिला की कथा।"
            ),
            body = LocalizedText(
                "According to cherished local oral tradition, after torrential monsoon rains flooded the Panashnala river, a large black stone slab washed ashore and rested against a berry tree. When a village shepherd poked the stone with an iron rod, sacred red liquid miraculously began to ooze from it. That night, Lord Shani Dev appeared in the dream of a devoted villager, revealing that the stone was His Swayambhu (self-manifested) form and instructing that He should be consecrated right in the village—with a specific condition: only maternal uncle and nephew pairs could lift and install the stone.",
                "परंपरेनुसार, मुसळधार पावसानंतर पानसनाला नदीला आलेल्या पुरात एक भव्य काळी शिळा वाहून आली व बोरीच्या झाडाजवळ अडकली. एका गुराख्याने लोखंडी काठीने तिला स्पर्श करताच त्यातून रक्तस्राव झाल्याची आख्यायिका आहे. त्याच रात्री भगवान शनी देवांनी गावातील एका भक्ताला स्वप्नात दृष्टांत देऊन ही आपली स्वयंभू शिळा असल्याचे सांगितले आणि फक्त मामा-भाच्याच्या जोडीनेच तिची प्रतिष्ठापना करावी अशी आज्ञा दिली.",
                "प्रचलित लोक-परंपरा के अनुसार, भारी वर्षा के बाद पानसनाला नदी की बाढ़ में एक विशाल काली शिला बहकर बेर के पेड़ के पास आ रुकी। जब एक चरवाहे ने लोहे की छड़ी से उसे छुआ, तो उसमें से रक्त की धार बहने लगी। उसी रात भगवान शनि देव ने एक श्रद्धालु ग्रामीण के स्वप्न में आकर बताया कि यह उनका स्वयंभू स्वरूप है और इसे केवल मामा-भांजे की जोड़ी ही उठाकर स्थापित कर सकती है।"
            ),
            imageRes = R.drawable.img_shani_shila_sanctum_1796524068476,
            imageCaption = LocalizedText("The revered Swayambhu black stone platform", "पवित्र स्वयंभू काळी शिळा चौथरा", "पावन स्वयंभू काली शिला चबूतरा")
        ),
        HistoryChapter(
            id = "swayambhu_significance",
            number = 2,
            title = LocalizedText(
                "Significance of the Swayambhu Black Stone",
                "स्वयंभू काळ्या शिळेचे धार्मिक महत्त्व",
                "स्वयंभू काली शिला का धार्मिक महत्व"
            ),
            classification = FactClassification.RELIGIOUS_TRADITION,
            summary = LocalizedText(
                "A five-and-a-half-foot tall uncarved black stone revered as a living presence of Lord Shani.",
                "साडेपाच फूट उंच, कोरीवकाम नसलेली काळी शिळा ही साक्षात शनी देवाचे जागृत स्वरूप मानली जाते.",
                "साढ़े पाँच फुट ऊँची बिना तराशी हुई काली शिला भगवान शनि देव का जागृत स्वरूप मानी जाती है।"
            ),
            body = LocalizedText(
                "Unlike temples with sculpted anthropomorphic idols, Shri Shani Shingnapur's sanctum centers on a natural, uncarved black rock (Shila) standing roughly 5.5 feet tall and 1.5 feet wide on a raised platform. In Hindu devotional belief, black stone, sesame (til), and mustard/sesame oil are deeply sacred to Lord Shani—the dispenser of Karma and righteous justice. Devotees offer oil abhishek seeking discipline, protection from hardships (Sade Sati), and spiritual clarity.",
                "इतर मंदिरांप्रमाणे येथे घडवलेली मूर्ती नसून सुमारे साडेपाच फूट उंच नैसर्गिक काळी शिळा आहे. हिंदू श्रद्धेनुसार काळा रंग, तीळ आणि तेल हे कर्मफलदाता भगवान शनी देवांना अत्यंत प्रिय आहेत. साडेसाती व संकट निवारणासाठी भाविक येथे भक्तिभावाने तैलाभिषेक करतात.",
                "अन्य मंदिरों के विपरीत यहाँ कोई तराशी हुई मूर्ति नहीं, बल्कि लगभग साढ़े पाँच फुट ऊँची प्राकृतिक काली शिला विराजमान है। हिंदू आस्था में काला पत्थर, तिल और तेल कर्मफलदाता शनि देव को अत्यंत प्रिय माने जाते हैं। श्रद्धालु साढ़ेसाती और कष्टों से रक्षा हेतु तैलाभिषेक करते हैं।"
            ),
            imageRes = R.drawable.img_shani_shila_sanctum_1796524068476,
            imageCaption = LocalizedText("Swayambhu Shila adorned with marigolds & oil lamps", "झेंडूची फुले व पणत्यांनी सजलेला चौथरा", "गेंदे के फूलों व दीपों से सुसज्जित शिला")
        ),
        HistoryChapter(
            id = "open_air_shrine",
            number = 3,
            title = LocalizedText(
                "The Open-Air Shrine Under the Sky",
                "खुल्या आकाशाखालील मंदिर (छत नसलेला चौथरा)",
                "खुले आसमान के नीचे स्थित मंदिर"
            ),
            classification = FactClassification.RELIGIOUS_TRADITION,
            summary = LocalizedText(
                "Why the temple has no roof, walls, or enclosed sanctum over Lord Shani Dev.",
                "भगवान शनी देवांच्या चौथऱ्यावर छत किंवा भिंती का नाहीत यामागील श्रद्धा.",
                "भगवान शनि देव के चबूतरे पर छत या दीवारें क्यों नहीं हैं, इसकी मान्यता।"
            ),
            body = LocalizedText(
                "In the foundational dream narrative, Lord Shani Dev declared that the entire sky is His canopy and He requires no roof or enclosure so that He may watch over the whole village without obstruction. To this day, the sacred Swayambhu Shila stands completely open to sun, rain, and starlight on a simple raised marble-and-stone platform (Chautara), accompanied by a Trident (Trishul) and a small image of Nandi nearby.",
                "दृष्टांतानुसार, भगवान शनी देवांनी सांगितले की संपूर्ण आकाश हेच माझे छत आहे; मला कोणत्याही बंदिस्त मंदिराची गरज नाही कारण येथून मला संपूर्ण गावावर नजर ठेवता येते. आजही उन्हाळा, पावसाळा व हिवाळ्यात ही स्वयंभू शिळा खुल्या आकाशाखाली विराजमान आहे.",
                "लोक-मान्यता के अनुसार भगवान शनि देव ने स्वप्न में कहा था कि पूरा आकाश ही उनका छत्र है और उन्हें किसी बंद गर्भगृह की आवश्यकता नहीं है, ताकि वे पूरे गाँव पर अपनी कृपा-दृष्टि रख सकें। आज भी यह पवित्र शिला खुले आसमान के नीचे चबूतरे पर स्थित है।"
            ),
            imageRes = R.drawable.img_shani_temple_hero_1796524068108,
            imageCaption = LocalizedText("Open-air twilight shrine glowing with diyas", "संध्याकाळच्या दीपप्रकाशातील उघडा चौथरा", "संध्याकाल में दीपों से प्रकाशित खुला प्रांगण")
        ),
        HistoryChapter(
            id = "houses_without_doors",
            number = 4,
            title = LocalizedText(
                "The Village of Houses Without Doors",
                "दरवाजे नसलेल्या घरांचे गाव",
                "बिना दरवाजों के घरों का गाँव"
            ),
            classification = FactClassification.DOCUMENTED_CONTEXT,
            summary = LocalizedText(
                "Documented architectural heritage, UCO Bank's lockless branch (2011), and modern village life.",
                "गावातील पारंपरिक दरवाजे नसलेली घरे, युको बँकेची कुलूपरहित शाखा व आधुनिक संदर्भ.",
                "गाँव की बिना दरवाजे की परंपरा, यूको बैंक की बिना ताले वाली शाखा और आधुनिक संदर्भ।"
            ),
            body = LocalizedText(
                "Historically documented across Maharashtra and national media, Shani Shingnapur became renowned for homes built with wooden doorframes (Chaukhat) but no hinged wooden doors—reflecting generations of deep faith that Lord Shani protects the village from theft. In 2011, UCO Bank famously opened a branch here with a transparent glass entrance and no external padlock, drawing worldwide attention. In documented recent years, while many heritage homes maintain the tradition, rapid pilgrim growth and modern administration have led some newer buildings, commercial shops, and village offices to adopt sliding glass or security provisions as needed.",
                "शनी शिंगणापूर गाव पारंपरिकरित्या दरवाजे नसलेल्या घरांसाठी जगभर ओळखले जाते—येथील जुन्या घरांना लाकडी चौकट असते पण दरवाजा नसतो. भगवान शनी देव गावाचे रक्षण करतात ही गावकऱ्यांची दृढ श्रद्धा आहे. २०११ मध्ये युको बँकेने येथे कुलूप नसलेली शाखा सुरू केल्याची अधिकृत नोंद आहे. अलीकडच्या काळात वाढत्या पर्यटनामुळे काही नवीन इमारती व दुकानांमध्ये आधुनिक सुरक्षेचे उपाय वापरले जातात, तरीही गावाची ही अनोखी ओळख आजही टिकून आहे.",
                "शनि शिंगणापुर देश-विदेश में ऐसे गाँव के रूप में प्रसिद्ध है जहाँ पारंपरिक घरों में चौखट तो होती है, परंतु दरवाजे नहीं लगाए जाते। ग्रामीणों का अटूट विश्वास है कि भगवान शनि देव स्वयं गाँव की रक्षा करते हैं। वर्ष 2011 में यूको बैंक ने यहाँ बिना ताले वाली शाखा खोली थी, जो ऐतिहासिक रूप से दर्ज है। हाल के वर्षों में बढ़ती आबादी व व्यवसाय के कारण कुछ नए भवनों व दुकानों में आधुनिक सुरक्षा व्यवस्था अपनाई गई है, फिर भी यह अद्भुत परंपरा गाँव की पहचान बनी हुई है।"
            ),
            imageRes = R.drawable.img_shingnapur_village_1796524071984,
            imageCaption = LocalizedText("Traditional village lane with open doorframes", "दरवाजे नसलेल्या पारंपरिक घरांची गल्ली", "बिना दरवाजे के पारंपरिक घरों की गली")
        ),
        HistoryChapter(
            id = "saturday_and_festivals",
            number = 5,
            title = LocalizedText(
                "Saturday Worship & Shani Amavasya",
                "शनिवारची उपासना व शनी अमावास्या",
                "शनिवार की उपासना और शनि अमावस्या"
            ),
            classification = FactClassification.RELIGIOUS_TRADITION,
            summary = LocalizedText(
                "Why Saturdays and New Moon Saturdays hold extraordinary spiritual significance.",
                "शनिवार आणि शनी अमावास्येला दर्शनाचे विशेष महत्त्व का मानले जाते.",
                "शनिवार और शनि अमावस्या पर दर्शन का विशेष आध्यात्मिक महत्व।"
            ),
            body = LocalizedText(
                "Saturday (Shaniwar) is dedicated to Lord Shani Dev in Vedic astronomy and Hindu devotion. Devotees observe fasts, recite the Shani Stotra or Hanuman Chalisa, donate black sesame or iron items, and visit Shani Shingnapur to offer pure sesame or mustard oil. When Amavasya (New Moon) falls on a Saturday—known as Shani Amavasya—it is considered doubly auspicious, drawing hundreds of thousands of pilgrims from across India for continuous all-night Darshan and ceremonial Palkhi processions.",
                "वैदिक परंपरेत शनिवार हा भगवान शनी देवाचा वार मानला जातो. भाविक या दिवशी उपवास करतात, शनी स्तोत्र व हनुमान चालीसा पठण करतात आणि काळे तीळ व तेल अर्पण करतात. जेव्हा अमावास्या शनिवारी येते (शनी अमावास्या), तेव्हा तिचे महत्त्व अनन्यसाधारण मानले जाते आणि देशभरातून लाखो भाविक दर्शनासाठी येतात.",
                "वैदिक परंपरा में शनिवार भगवान शनि देव को समर्पित है। इस दिन श्रद्धालु व्रत रखते हैं, शनि स्तोत्र व हनुमान चालीसा का पाठ करते हैं तथा तिल व तेल अर्पित करते हैं। जब अमावस्या शनिवार को पड़ती है (शनि अमावस्या), तो इसे अत्यंत पावन माना जाता है और देशभर से लाखों श्रद्धालु दर्शन व पालकी यात्रा के लिए आते हैं।"
            ),
            imageRes = R.drawable.img_shani_temple_hero_1796524068108,
            imageCaption = LocalizedText("Evening festival lamps during Saturday celebrations", "शनिवार व उत्सवातील संध्याकाळचा दीपोत्सव", "शनिवार और उत्सव का भव्य दीपोत्सव")
        )
    )

    val galleryPhotos: List<GalleryPhotoItem> = listOf(
        GalleryPhotoItem(
            id = "gal_temple_twilight",
            title = LocalizedText("Shri Shani Shingnapur Temple Courtyard", "श्री शनी शिंगणापूर मंदिर प्रांगण", "श्री शनि शिंगणापुर मंदिर प्रांगण"),
            description = LocalizedText(
                "Open-air temple courtyard illuminated by evening oil lamps and marigold garlands.",
                "संध्याकाळच्या पणत्या आणि झेंडूच्या फुलांनी उजळलेले उघडे मंदिर प्रांगण.",
                "शाम के दीपों और गेंदे के फूलों से जगमगाता खुला मंदिर प्रांगण।"
            ),
            category = GalleryCategory.TEMPLE,
            credit = LocalizedText("Illustrative Artwork • Shani Shingnapur Guide", "संकलित कलाचित्र • शनी शिंगणापूर मार्गदर्शक", "संग्रहित कलाचित्र • शनि शिंगणापुर गाइड"),
            imageRes = R.drawable.img_shani_temple_hero_1796524068108
        ),
        GalleryPhotoItem(
            id = "gal_shani_shila",
            title = LocalizedText("Sacred Swayambhu Black Stone (Shila)", "पवित्र स्वयंभू काळी शिळा", "पावन स्वयंभू काली शिला"),
            description = LocalizedText(
                "Morning darshan view of the open-air black stone shrine adorned with saffron tilak and bells.",
                "पहाटेच्या प्रकाशात फुलांनी व टिळ्याने सजलेली स्वयंभू काळी शिळा.",
                "प्रातःकालीन प्रकाश में पुष्प व तिलक से सुसज्जित स्वयंभू काली शिला।"
            ),
            category = GalleryCategory.SHANI_DEV,
            credit = LocalizedText("Illustrative Artwork • Shani Shingnapur Guide", "संकलित कलाचित्र • शनी शिंगणापूर मार्गदर्शक", "संग्रहित कलाचित्र • शनि शिंगणापुर गाइड"),
            imageRes = R.drawable.img_shani_shila_sanctum_1796524068476
        ),
        GalleryPhotoItem(
            id = "gal_village_doorless",
            title = LocalizedText("Traditional Doorless Village Homes", "दरवाजे नसलेली पारंपरिक गाव घरे", "बिना दरवाजे के पारंपरिक घर"),
            description = LocalizedText(
                "Peaceful heritage lane of Shani Shingnapur showcasing wooden doorframes without doors.",
                "लाकडी चौकटी असलेली परंतु दरवाजे नसलेली शिंगणापूरची पारंपरिक गल्ली.",
                "लकड़ी की चौखट पर बिना दरवाजे वाले शिंगणापुर गाँव की पारंपरिक गली।"
            ),
            category = GalleryCategory.SURROUNDINGS,
            credit = LocalizedText("Illustrative Artwork • Shani Shingnapur Guide", "संकलित कलाचित्र • शनी शिंगणापूर मार्गदर्शक", "संग्रहित कलाचित्र • शनि शिंगणापुर गाइड"),
            imageRes = R.drawable.img_shingnapur_village_1796524071984
        ),
        GalleryPhotoItem(
            id = "gal_bhojanalay_thali",
            title = LocalizedText("Bhojanalay Pure Veg Maharashtrian Thali", "भोजनालय शुद्ध शाकाहारी महाराष्ट्रीयन थाळी", "भोजनालय शुद्ध शाकाहारी महाराष्ट्रीयन थाली"),
            description = LocalizedText(
                "Traditional jowar bhakri, pithla, dal, rice, koshimbir, and puran poli served to devotees.",
                "ज्वारी भाकरी, पिठलं, वरण-भात, कोशिंबीर आणि पुरणपोळी असलेले अस्सल जेवण.",
                "ज्वार भाकरी, पिठला, दाल-चावल, कोशिंबीर और पूरन पोली की पारंपरिक थाली।"
            ),
            category = GalleryCategory.FOOD,
            credit = LocalizedText("Illustrative Artwork • Shani Shingnapur Guide", "संकलित कलाचित्र • शनी शिंगणापूर मार्गदर्शक", "संग्रहित कलाचित्र • शनि शिंगणापुर गाइड"),
            imageRes = R.drawable.img_maharashtrian_bhojanalay_1796524071516
        ),
        GalleryPhotoItem(
            id = "gal_hotel_stay",
            title = LocalizedText("Hotel Shani Swagat & Devotee Stay", "हॉटेल शनी स्वागत व भक्त निवास", "होटल शनि स्वागत एवं यात्री निवास"),
            description = LocalizedText(
                "Warm evening hospitality and family lodging near Shri Shani Shingnapur Temple.",
                "मंदिराजवळील स्वच्छ, आरामदायक कौटुंबिक निवास व्यवस्था.",
                "मंदिर के निकट स्वच्छ और आरामदायक पारिवारिक आवास सुविधा।"
            ),
            category = GalleryCategory.HOTELS,
            credit = LocalizedText("Illustrative Artwork • Shani Shingnapur Guide", "संकलित कलाचित्र • शनी शिंगणापूर मार्गदर्शक", "संग्रहित कलाचित्र • शनि शिंगणापुर गाइड"),
            imageRes = R.drawable.img_hotel_shani_swagat_1796524071649
        ),
        GalleryPhotoItem(
            id = "gal_saturday_celebration",
            title = LocalizedText("Saturday Evening Deepotsav & Aarti", "शनिवार सायं दीपोत्सव व आरती", "शनिवार संध्या दीपोत्सव एवं आरती"),
            description = LocalizedText(
                "Hundreds of flickering brass lamps illuminating the sacred courtyard during Saturday Sandhya Aarti.",
                "शनिवारी संध्याकाळच्या आरतीवेळी शेकडो दिव्यांनी उजळलेले मंदिर प्रांगण.",
                "शनिवार की संध्या आरती में सैकड़ों दीपों से प्रकाशित पावन प्रांगण।"
            ),
            category = GalleryCategory.FESTIVALS,
            credit = LocalizedText("Illustrative Artwork • Shani Shingnapur Guide", "संकलित कलाचित्र • शनी शिंगणापूर मार्गदर्शक", "संग्रहित कलाचित्र • शनि शिंगणापुर गाइड"),
            imageRes = R.drawable.img_shani_temple_hero_1796524068108
        )
    )
}
