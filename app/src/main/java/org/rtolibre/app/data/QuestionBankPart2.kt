package org.rtolibre.app.data

/**
 * Additional 75 bilingual (English & Hindi) questions grounded in the
 * Ministry of Road Transport and Highways (MoRTH) Rules of the Road Regulations,
 * Motor Vehicles Act, 1988 (as amended in 2019), and Central Motor Vehicles Rules (CMVR).
 */
internal object QuestionBankPart2 {
    val questions: List<Question> = listOf(
        // --- HAND SIGNALS (CMVR) ---
        Question(
            id = 46,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "A driver extending the right arm straight out horizontally with the palm facing forward signals:",
                "चालक द्वारा अपना दायाँ हाथ सीधा बाहर फैलाकर हथेली सामने की ओर रखने का संकेत है:"
            ),
            options = listOf(
                LocalizedText("Intention to turn right or pull out", "दाएँ मुड़ने या बाहर निकलने का संकेत"),
                LocalizedText("Intention to turn left", "बाएँ मुड़ने का संकेत"),
                LocalizedText("Intention to slow down", "गति धीमी करने का संकेत")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under CMVR hand signals, extending the right arm horizontally indicates turning right or moving out to the right.",
                "CMVR के अनुसार दायाँ हाथ सीधा फैलाना दाएँ मुड़ने या दाईं ओर जाने का संकेत है।"
            )
        ),
        Question(
            id = 47,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Extending the right arm out and moving it up and down with the palm facing downward means:",
                "दायाँ हाथ बाहर फैलाकर हथेली नीचे की ओर रखते हुए ऊपर-नीचे हिलाने का क्या अर्थ है?"
            ),
            options = listOf(
                LocalizedText("Overtake me", "मुझे ओवरटेक करें"),
                LocalizedText("I am slowing down", "मैं गति धीमी कर रहा हूँ"),
                LocalizedText("Turn left", "बाएँ मुड़ें")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Moving the right arm up and down with palm facing downward signals trailing drivers that you are slowing down.",
                "हथेली नीचे करके हाथ ऊपर-नीचे हिलाना पीछे आने वाले वाहनों को गति धीमी करने की चेतावनी देता है।"
            )
        ),
        Question(
            id = 48,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Raising the right forearm vertically upward with the palm facing forward indicates:",
                "दाएँ हाथ को कोहनी से सीधा ऊपर उठाकर हथेली सामने रखने का संकेत है:"
            ),
            options = listOf(
                LocalizedText("I am about to stop", "मैं वाहन रोकने वाला हूँ"),
                LocalizedText("Go ahead quickly", "तेज़ी से आगे बढ़ें"),
                LocalizedText("Turn right", "दाएँ मुड़ें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A vertically raised right forearm with palm forward is the standard hand signal for stopping.",
                "दायाँ हाथ ऊपर उठाकर हथेली सामने रखना रुकने का मानक हस्त संकेत है।"
            )
        ),
        Question(
            id = 49,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Rotating the extended right arm in an anti-clockwise circular motion signals:",
                "फैले हुए दाएँ हाथ को वामावर्त (गोल) घुमाने का क्या अर्थ है?"
            ),
            options = listOf(
                LocalizedText("Intention to turn left", "बाएँ मुड़ने का संकेत"),
                LocalizedText("Engine failure", "इंजन खराब होने का संकेत"),
                LocalizedText("Proceed straight", "सीधे आगे बढ़ें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Rotating the extended right arm anti-clockwise indicates the driver intends to turn left.",
                "दाएँ हाथ को गोल घुमाना बाएँ मुड़ने के इरादे को दर्शाता है।"
            )
        ),
        Question(
            id = 50,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Swinging the extended right arm backward and forward from the elbow tells the vehicle behind:",
                "दाएँ हाथ को कोहनी से आगे-पीछे झुलाने से पीछे वाले वाहन को क्या संकेत मिलता है?"
            ),
            options = listOf(
                LocalizedText("Stop immediately", "तुरंत रुकें"),
                LocalizedText("You may overtake me safely", "आप सुरक्षित रूप से ओवरटेक कर सकते हैं"),
                LocalizedText("Do not honk", "हॉर्न न बजाएँ")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "When the road ahead is clear, swinging the right arm forward and back invites the trailing driver to overtake safely.",
                "आगे रास्ता साफ होने पर हाथ को आगे-पीछे हिलाकर पीछे वाले वाहन को ओवरटेक करने का संकेत दिया जाता है।"
            )
        ),

        // --- TOWING & LOADING RULES (CMVR) ---
        Question(
            id = 51,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What is the maximum permitted distance between a towing vehicle and a towed vehicle?",
                "टो (खींचने) वाले वाहन और खींचे जाने वाले वाहन के बीच अधिकतम अनुमत दूरी कितनी है?"
            ),
            options = listOf(
                LocalizedText("5 metres", "5 मीटर"),
                LocalizedText("10 metres", "10 मीटर"),
                LocalizedText("15 metres", "15 मीटर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under CMVR, the distance between the towing vehicle and the towed vehicle must not exceed 5 metres.",
                "CMVR के अनुसार दोनों वाहनों के बीच की दूरी 5 मीटर से अधिक नहीं होनी चाहिए।"
            )
        ),
        Question(
            id = 52,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What is the maximum speed limit when towing another disabled vehicle?",
                "किसी खराब वाहन को टो करके ले जाते समय अधिकतम गति सीमा क्या है?"
            ),
            options = listOf(
                LocalizedText("24 km/h", "24 किमी/घंटा"),
                LocalizedText("40 km/h", "40 किमी/घंटा"),
                LocalizedText("60 km/h", "60 किमी/घंटा")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "The Rules of the Road Regulations restrict towing speed to a maximum of 24 km/h for safety.",
                "सुरक्षा के लिए किसी खराब वाहन को टो करते समय अधिकतम गति 24 किमी/घंटा निर्धारित है।"
            )
        ),
        Question(
            id = 53,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When a vehicle is being towed on a public road, what should be displayed clearly?",
                "सार्वजनिक सड़क पर वाहन टो करते समय क्या स्पष्ट रूप से प्रदर्शित होना चाहिए?"
            ),
            options = listOf(
                LocalizedText("A 'TOWED VEHICLE' sign / red warning flag", "'TOWED VEHICLE' पट्टिका / लाल चेतावनी झंडा"),
                LocalizedText("Only the front headlights", "केवल आगे की हेडलाइट"),
                LocalizedText("No warning is needed", "किसी चेतावनी की आवश्यकता नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A visible red flag or 'TOWED VEHICLE' warning alerts following traffic to maintain extra distance.",
                "लाल झंडा या चेतावनी बोर्ड पीछे आने वाले वाहनों को सावधान करता है।"
            )
        ),
        Question(
            id = 54,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "If goods protrude beyond the rear of a vehicle in daylight, what must be tied at the end?",
                "यदि दिन में वाहन के पीछे से सामान बाहर निकला हो, तो उसके सिरे पर क्या बाँधना आवश्यक है?"
            ),
            options = listOf(
                LocalizedText("A red flag or bright warning cloth", "एक लाल झंडा या चमकदार चेतावनी कपड़ा"),
                LocalizedText("A black cloth", "काला कपड़ा"),
                LocalizedText("Nothing if driving slowly", "धीरे चलने पर कुछ नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Overhanging loads must be marked with a red flag in daytime and a red light/reflector at night.",
                "बाहर निकले हुए सामान के सिरे पर दिन में लाल झंडा और रात में लाल बत्ती/रिफ्लेक्टर लगाना अनिवार्य है।"
            )
        ),
        Question(
            id = 55,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "When carrying a load in a goods vehicle, how should the driver ensure it is safe?",
                "मालवाहक वाहन में सामान ले जाते समय चालक को सुरक्षा कैसे सुनिश्चित करनी चाहिए?"
            ),
            options = listOf(
                LocalizedText("Load must be securely fastened and not exceed permitted height or weight", "सामान सुरक्षित रूप से बँधा हो और अनुमत ऊँचाई व भार से अधिक न हो"),
                LocalizedText("Stack as high as possible to save trips", "चक्कर बचाने के लिए जितना संभव हो ऊँचा रखें"),
                LocalizedText("Allow load to hang loosely on one side", "एक ओर ढीला लटकने दें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Overloaded or unsecured cargo can shift during braking/turning and cause serious crashes.",
                "अधिक भार या खुला सामान मोड़ या ब्रेक के समय गिरकर गंभीर दुर्घटना कर सकता है।"
            )
        ),

        // --- NUMBER PLATE COLORS & HSRP ---
        Question(
            id = 56,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What colour scheme is used on number plates for private (non-transport) petrol/diesel vehicles?",
                "निजी (गैर-व्यावसायिक) पेट्रोल/डीज़ल वाहनों की नंबर प्लेट का रंग संयोजन क्या होता है?"
            ),
            options = listOf(
                LocalizedText("Black letters on a white background", "सफेद पृष्ठभूमि पर काले अक्षर"),
                LocalizedText("Black letters on a yellow background", "पीली पृष्ठभूमि पर काले अक्षर"),
                LocalizedText("White letters on a green background", "हरी पृष्ठभूमि पर सफेद अक्षर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Private non-transport vehicles carry black registration numbers on a white background.",
                "निजी वाहनों की नंबर प्लेट पर सफेद पृष्ठभूमि पर काले अक्षर होते हैं।"
            )
        ),
        Question(
            id = 57,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "A vehicle with black letters on a yellow number plate is a:",
                "पीली नंबर प्लेट पर काले अक्षरों वाला वाहन होता है:"
            ),
            options = listOf(
                LocalizedText("Private car", "निजी कार"),
                LocalizedText("Commercial / transport vehicle", "व्यावसायिक / परिवहन वाहन"),
                LocalizedText("Electric private vehicle", "निजी इलेक्ट्रिक वाहन")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Yellow plates with black text denote commercial/transport vehicles such as taxis, autos, buses, and trucks.",
                "पीली प्लेट पर काले अक्षर टैक्सी, बस, ट्रक जैसे व्यावसायिक वाहनों को दर्शाते हैं।"
            )
        ),
        Question(
            id = 58,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What does a green number plate indicate on an Indian vehicle?",
                "भारतीय वाहन पर हरी नंबर प्लेट क्या दर्शाती है?"
            ),
            options = listOf(
                LocalizedText("Electric (zero-emission) vehicle", "इलेक्ट्रिक (शून्य उत्सर्जन) वाहन"),
                LocalizedText("Army vehicle", "सेना का वाहन"),
                LocalizedText("Rental car", "किराए की कार")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Green plates identify electric vehicles — white text for private EVs and yellow text for commercial EVs.",
                "हरी प्लेट इलेक्ट्रिक वाहन की पहचान है: निजी EV पर सफेद और व्यावसायिक EV पर पीले अक्षर।"
            )
        ),
        Question(
            id = 59,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "Yellow letters on a black number plate are used for:",
                "काली नंबर प्लेट पर पीले अक्षरों का उपयोग किसके लिए किया जाता है?"
            ),
            options = listOf(
                LocalizedText("Self-drive rental / commercial vehicles", "सेल्फ-ड्राइव किराए के व्यावसायिक वाहन"),
                LocalizedText("Government ambulances", "सरकारी एम्बुलेंस"),
                LocalizedText("Agricultural tractors", "कृषि ट्रैक्टर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Black background with yellow letters identifies self-drive rental cars and certain commercial vehicles.",
                "काली पृष्ठभूमि पर पीले अक्षर सेल्फ-ड्राइव किराए के वाहनों के लिए निर्धारित हैं।"
            )
        ),
        Question(
            id = 60,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "From what distance in clear daylight should an applicant be able to read a number plate for driving eligibility?",
                "ड्राइविंग पात्रता के लिए दिन के उजाले में कितनी दूरी से नंबर प्लेट पढ़ना आवश्यक है?"
            ),
            options = listOf(
                LocalizedText("10 metres", "10 मीटर"),
                LocalizedText("25 metres", "25 मीटर"),
                LocalizedText("50 metres", "50 मीटर")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Under standard eyesight screening rules, a driver must be able to read a vehicle number plate clearly from 25 metres.",
                "नेत्र जाँच मानकों के अनुसार चालक को 25 मीटर की दूरी से नंबर प्लेट स्पष्ट दिखनी चाहिए।"
            )
        ),

        // --- LICENCE VALIDITY, RENEWAL & AGE MILESTONES ---
        Question(
            id = 61,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "After receiving a Learner's Licence, how many days must pass before you can apply for a Permanent DL?",
                "लर्नर लाइसेंस मिलने के कितने दिन बाद स्थायी ड्राइविंग लाइसेंस (DL) के लिए आवेदन किया जा सकता है?"
            ),
            options = listOf(
                LocalizedText("15 days", "15 दिन"),
                LocalizedText("30 days", "30 दिन"),
                LocalizedText("90 days", "90 दिन")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "You must hold a Learner's Licence for at least 30 days (and within its 6-month validity) before taking the permanent DL test.",
                "स्थायी DL परीक्षा देने के लिए लर्नर लाइसेंस धारण किए कम से कम 30 दिन पूरे होना आवश्यक है।"
            )
        ),
        Question(
            id = 62,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What is the standard validity period of a commercial (transport) driving licence in India?",
                "भारत में व्यावसायिक (ट्रांसपोर्ट) ड्राइविंग लाइसेंस की सामान्य वैधता अवधि कितनी होती है?"
            ),
            options = listOf(
                LocalizedText("3 years", "3 वर्ष"),
                LocalizedText("5 years", "5 वर्ष"),
                LocalizedText("10 years", "10 वर्ष")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Under the amended MV Act, a transport driving licence is valid for 5 years (3 years for hazardous goods).",
                "संशोधित MV अधिनियम के तहत ट्रांसपोर्ट लाइसेंस 5 वर्ष तक वैध होता है (खतरनाक माल हेतु 3 वर्ष)।"
            )
        ),
        Question(
            id = 63,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What is the validity of a driving licence for vehicles carrying dangerous or hazardous goods?",
                "खतरनाक या ज्वलनशील सामग्री ढोने वाले वाहनों के ड्राइविंग लाइसेंस की वैधता कितनी होती है?"
            ),
            options = listOf(
                LocalizedText("1 year", "1 वर्ष"),
                LocalizedText("3 years", "3 वर्ष"),
                LocalizedText("5 years", "5 वर्ष")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Licences endorsed for hazardous goods are valid for 3 years and require refresher training.",
                "खतरनाक माल वाहनों का लाइसेंस 3 वर्षों के लिए वैध होता है और नवीनीकरण पर प्रशिक्षण आवश्यक है।"
            )
        ),
        Question(
            id = 64,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "For a private (non-transport) driving licence renewed between ages 40 and 50, what is the validity?",
                "40 से 50 वर्ष की आयु के बीच नवीनीकृत निजी ड्राइविंग लाइसेंस की वैधता कितनी होती है?"
            ),
            options = listOf(
                LocalizedText("10 years (or until age 50)", "10 वर्ष (या 50 वर्ष की आयु तक)"),
                LocalizedText("3 years", "3 वर्ष"),
                LocalizedText("20 years", "20 वर्ष")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Private licences are renewed for 10 years if aged 40–50, and in 5-year blocks after age 50.",
                "40–50 वर्ष की आयु में निजी DL 10 वर्ष के लिए और 50 के बाद हर 5 वर्ष में नवीनीकृत होता है।"
            )
        ),
        Question(
            id = 65,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "When is a medical certificate (Form 1A) mandatory for a private driving licence holder?",
                "निजी ड्राइविंग लाइसेंस धारक के लिए मेडिकल प्रमाण पत्र (Form 1A) कब अनिवार्य होता है?"
            ),
            options = listOf(
                LocalizedText("After attaining the age of 40 years", "40 वर्ष की आयु पूरी करने के बाद"),
                LocalizedText("Only after 65 years", "केवल 65 वर्ष के बाद"),
                LocalizedText("Never required", "कभी आवश्यक नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Form 1A signed by a registered medical practitioner is mandatory for applicants aged 40+ and all transport DL holders.",
                "40 वर्ष से अधिक आयु के आवेदकों और सभी व्यावसायिक DL धारकों के लिए Form 1A अनिवार्य है।"
            )
        ),
        Question(
            id = 66,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What is the grace period for renewing an expired driving licence without additional late fee?",
                "लाइसेंस समाप्त होने के बाद बिना अतिरिक्त विलंब शुल्क के नवीनीकरण की छूट अवधि क्या है?"
            ),
            options = listOf(
                LocalizedText("15 days", "15 दिन"),
                LocalizedText("30 days", "30 दिन"),
                LocalizedText("90 days", "90 दिन")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "The MV Act provides a 30-day grace period after expiry, though driving with an expired licence is not allowed.",
                "नवीनीकरण हेतु 30 दिन की छूट अवधि है, लेकिन समाप्त लाइसेंस पर वाहन चलाना वर्जित है।"
            )
        ),
        Question(
            id = 67,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What is the initial registration validity period for a new private non-transport car?",
                "एक नई निजी गैर-व्यावसायिक कार के पंजीकरण (RC) की प्रारंभिक वैधता अवधि कितनी होती है?"
            ),
            options = listOf(
                LocalizedText("5 years", "5 वर्ष"),
                LocalizedText("10 years", "10 वर्ष"),
                LocalizedText("15 years", "15 वर्ष")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Private motor vehicles are initially registered for 15 years, subject to fitness renewal and local emission rules.",
                "निजी वाहनों का प्रारंभिक पंजीकरण 15 वर्षों के लिए होता है।"
            )
        ),
        Question(
            id = 68,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "If you change your residential address permanently, within how many days must you inform the RTO?",
                "स्थायी पता बदलने पर कितने दिनों के भीतर RTO को सूचित करना अनिवार्य है?"
            ),
            options = listOf(
                LocalizedText("15 days", "15 दिन"),
                LocalizedText("30 days", "30 दिन"),
                LocalizedText("180 days", "180 दिन")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Under the MV Act, a change of address must be reported to the registering authority within 30 days.",
                "पता बदलने की सूचना 30 दिनों के भीतर संबंधित RTO को देना अनिवार्य है।"
            )
        ),
        Question(
            id = 69,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "Are digital copies of DL, RC, Insurance, and PUC on DigiLocker/mParivahan legally valid in India?",
                "क्या डिजिलॉकर/mParivahan में मौजूद DL, RC, बीमा और PUC की डिजिटल प्रतियाँ कानूनी रूप से मान्य हैं?"
            ),
            options = listOf(
                LocalizedText("Yes, treated at par with original physical documents", "हाँ, ये मूल दस्तावेज़ों के बराबर मान्य हैं"),
                LocalizedText("No, only laminated paper copies are accepted", "नहीं, केवल कागज़ की प्रतियाँ मान्य हैं"),
                LocalizedText("Only on national highways", "केवल राष्ट्रीय राजमार्गों पर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under amended CMVR rules, official digital documents on DigiLocker and mParivahan are legally valid nationwide.",
                "संशोधित CMVR नियमों के अनुसार डिजिलॉकर और mParivahan पर डिजिटल दस्तावेज़ पूरे देश में मान्य हैं।"
            )
        ),

        // --- SPEED LIMITS ---
        Question(
            id = 70,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What is the maximum recommended speed when passing a school or a marching procession?",
                "स्कूल या जुलूस के पास से गुजरते समय अधिकतम गति सीमा क्या होनी चाहिए?"
            ),
            options = listOf(
                LocalizedText("25 km/h", "25 किमी/घंटा"),
                LocalizedText("50 km/h", "50 किमी/घंटा"),
                LocalizedText("60 km/h", "60 किमी/घंटा")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Near schools, hospitals, and processions, keep speed at or below 25 km/h to protect pedestrians.",
                "स्कूल, अस्पताल और जुलूस के पास पैदल यात्रियों की सुरक्षा हेतु गति 25 किमी/घंटा या उससे कम रखें।"
            )
        ),
        Question(
            id = 71,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When driving near a blind curve or hill crest, you should:",
                "अंधे मोड़ या पहाड़ी चोटी के पास वाहन चलाते समय आपको:"
            ),
            options = listOf(
                LocalizedText("Reduce speed, stay left, and avoid overtaking", "गति धीमी करें, बाईं ओर रहें और ओवरटेक न करें"),
                LocalizedText("Overtake quickly before oncoming traffic arrives", "सामने से वाहन आने से पहले तेज़ी से ओवरटेक करें"),
                LocalizedText("Drive in the centre for better visibility", "बेहतर दिखने के लिए बीच में चलें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Limited sightlines require slower speeds, keeping strictly to the left, and zero overtaking.",
                "कम दृश्यता के कारण गति धीमी रखना, बाईं ओर रहना और ओवरटेक न करना अनिवार्य है।"
            )
        ),
        Question(
            id = 72,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "On a multi-lane expressway, which lane should slower or heavy vehicles use?",
                "मल्टी-लेन एक्सप्रेसवे पर धीमे या भारी वाहनों को किस लेन का उपयोग करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("The rightmost overtaking lane", "सबसे दाईं ओवरटेकिंग लेन"),
                LocalizedText("The leftmost lane", "सबसे बाईं लेन"),
                LocalizedText("Any lane freely", "कोई भी लेन")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "In India's left-hand traffic system, the rightmost lane is reserved for overtaking; heavy/slow vehicles stay left.",
                "सबसे दाईं लेन केवल ओवरटेकिंग के लिए होती है; भारी और धीमे वाहनों को बाईं लेन में चलना चाहिए।"
            )
        ),

        // --- PARKING PROHIBITIONS ---
        Question(
            id = 73,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Can you park your vehicle in front of a hospital entrance or fire hydrant?",
                "क्या आप अस्पताल के प्रवेश द्वार या फायर हाइड्रेंट के सामने वाहन पार्क कर सकते हैं?"
            ),
            options = listOf(
                LocalizedText("Yes, for up to 10 minutes", "हाँ, 10 मिनट तक"),
                LocalizedText("No, parking there is strictly prohibited", "नहीं, वहाँ पार्किंग सख्त मना है"),
                LocalizedText("Yes, if hazard lights are on", "हाँ, यदि हैज़र्ड लाइट चालू हों")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Blocking emergency entrances or fire hydrants can delay life-saving response and is strictly illegal.",
                "अस्पताल के गेट या फायर हाइड्रेंट को रोकना आपातकालीन सेवाओं में बाधा डालता है और सख्त मना है।"
            )
        ),
        Question(
            id = 74,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Parking on a footpath/sidewalk meant for pedestrians is:",
                "पैदल यात्रियों के फुटपाथ पर वाहन पार्क करना:"
            ),
            options = listOf(
                LocalizedText("Permitted if the road is narrow", "सड़क संकरी होने पर मान्य है"),
                LocalizedText("Prohibited and punishable by fine/towing", "वर्जित है और जुर्माने/टोइंग का दंड है"),
                LocalizedText("Permitted for two-wheelers only", "केवल दोपहिया वाहनों के लिए मान्य है")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Footpaths are exclusively for pedestrians. Parking there forces people onto live traffic lanes.",
                "फुटपाथ केवल पैदल यात्रियों के लिए हैं; वहाँ पार्किंग करना कानूनन अपराध है।"
            )
        ),
        Question(
            id = 75,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "How should you park on a downhill slope facing downward?",
                "नीचे की ओर ढलान पर वाहन पार्क करते समय क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Apply handbrake, engage reverse gear, and turn front wheels toward the kerb", "हैंडब्रेक लगाएँ, रिवर्स गियर डालें और आगे के पहिए किनारे की ओर मोड़ें"),
                LocalizedText("Leave in neutral without handbrake", "बिना हैंडब्रेक न्यूट्रल में छोड़ दें"),
                LocalizedText("Turn front wheels toward the centre of the road", "पहिए सड़क के बीच की ओर मोड़ें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Turning wheels toward the kerb, engaging reverse gear, and setting the handbrake prevents runaway rolling.",
                "हैंडब्रेक, रिवर्स गियर और पहियों को किनारे की ओर मोड़ने से वाहन फिसलता नहीं है।"
            )
        ),
        Question(
            id = 76,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What is 'double parking'?",
                "'डबल पार्किंग' किसे कहते हैं?"
            ),
            options = listOf(
                LocalizedText("Parking two scooters in one bay", "एक स्थान पर दो स्कूटर खड़े करना"),
                LocalizedText("Parking alongside another vehicle already parked at the kerb", "किनारे खड़े वाहन के बगल में दूसरा वाहन खड़ा करना"),
                LocalizedText("Parking inside a multi-level lot", "मल्टी-लेवल पार्किंग में खड़ा करना")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Double parking blocks active lanes and traps kerbside vehicles, and is strictly prohibited.",
                "पहले से खड़े वाहन के बगल में पार्क करना यातायात रोकता है और यह सख्त मना है।"
            )
        ),

        // --- OVERTAKING & INTERSECTIONS ---
        Question(
            id = 77,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What should you do when another driver safely begins overtaking you?",
                "जब कोई अन्य चालक आपको सुरक्षित रूप से ओवरटेक कर रहा हो, तो आपको क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Speed up so they cannot pass", "गति बढ़ा दें ताकि वह आगे न निकल सके"),
                LocalizedText("Do not increase speed; keep left and allow safe passage", "गति न बढ़ाएँ; बाईं ओर रहकर सुरक्षित रास्ता दें"),
                LocalizedText("Move toward the centre of the road", "सड़क के बीच में आ जाएँ")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Speeding up while being overtaken is dangerous and violates Rules of the Road Regulations.",
                "ओवरटेक किए जाते समय गति बढ़ाना खतरनाक और नियमों के विरुद्ध है।"
            )
        ),
        Question(
            id = 78,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When may you overtake a vehicle from its left side?",
                "आप किसी वाहन को उसके बाईं ओर से कब ओवरटेक कर सकते हैं?"
            ),
            options = listOf(
                LocalizedText("When the driver ahead has signalled a right turn and moved to the centre", "जब आगे वाला वाहन दाएँ मुड़ने का संकेत देकर बीच में आ गया हो"),
                LocalizedText("Whenever you are in a hurry", "जब भी आपको जल्दी हो"),
                LocalizedText("Through a footpath or unpaved shoulder", "फुटपाथ या कच्चे किनारे से")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Left-side overtaking is only allowed when the lead vehicle clearly intends to turn right, leaving safe space on the left.",
                "केवल तभी बाएँ से ओवरटेक करें जब आगे वाला वाहन दाएँ मुड़ने का स्पष्ट संकेत दे और बाईं ओर पर्याप्त जगह हो।"
            )
        ),
        Question(
            id = 79,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When approaching an uncontrolled intersection with no traffic lights or signs, who has priority?",
                "बिना सिग्नल या चिन्ह वाले चौराहे पर किसे प्राथमिकता दी जानी चाहिए?"
            ),
            options = listOf(
                LocalizedText("Traffic approaching from your right", "आपके दाईं ओर से आ रहे वाहनों को"),
                LocalizedText("Whichever vehicle honks louder", "जो वाहन तेज़ हॉर्न बजाए"),
                LocalizedText("Smaller vehicles always", "हमेशा छोटे वाहनों को")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under Indian right-of-way rules, yield to vehicles approaching from your right at uncontrolled junctions.",
                "अनियंत्रित चौराहे पर हमेशा अपने दाईं ओर से आने वाले वाहनों को पहले जाने दें।"
            )
        ),
        Question(
            id = 80,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When a vehicle ahead is overtaking another vehicle, you should:",
                "जब आपके आगे वाला वाहन किसी अन्य वाहन को ओवरटेक कर रहा हो, तो आपको:"
            ),
            options = listOf(
                LocalizedText("Wait until it completes the manoeuvre before attempting to overtake", "उसके ओवरटेक पूरा करने तक प्रतीक्षा करें"),
                LocalizedText("Overtake both at once on the right", "दोनों को एक साथ ओवरटेक करें"),
                LocalizedText("Honk continuously behind them", "लगातार हॉर्न बजाएँ")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Never start overtaking while the vehicle immediately ahead is already overtaking.",
                "यदि आगे वाला वाहन स्वयं ओवरटेक कर रहा हो, तो कभी भी ओवरटेक शुरू न करें।"
            )
        ),
        Question(
            id = 81,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "If a traffic police officer's hand signal conflicts with an automatic traffic light, which must you obey?",
                "यदि ट्रैफिक पुलिस का संकेत और ट्रैफिक लाइट आपस में मेल न खाएँ, तो किसे मानना चाहिए?"
            ),
            options = listOf(
                LocalizedText("The traffic light", "ट्रैफिक लाइट को"),
                LocalizedText("The traffic police officer's signal", "ट्रैफिक पुलिस अधिकारी के संकेत को"),
                LocalizedText("Proceed whichever way is faster", "जो रास्ता तेज़ हो")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Manual directions from an on-duty traffic police officer always override automatic traffic signals.",
                "ड्यूटी पर तैनात ट्रैफिक पुलिस अधिकारी का निर्देश हमेशा ट्रैफिक लाइट से ऊपर होता है।"
            )
        ),
        Question(
            id = 82,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What does a flashing red traffic light signify?",
                "झपकती (जलती-बुझती) लाल बत्ती का क्या अर्थ है?"
            ),
            options = listOf(
                LocalizedText("Treat it like a STOP sign: halt completely and proceed when safe", "इसे स्टॉप चिन्ह की तरह मानें: पूरी तरह रुकें और सुरक्षित होने पर आगे बढ़ें"),
                LocalizedText("Slow down only without stopping", "बिना रुके केवल धीरे चलें"),
                LocalizedText("Signal is broken; speed up", "सिग्नल खराब है; तेज़ चलें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A blinking red signal requires a full stop before entering the junction, proceeding only when clear.",
                "झपकती लाल बत्ती पर पूरी तरह रुककर रास्ता साफ होने पर ही आगे बढ़ना चाहिए।"
            )
        ),

        // --- MORE VECTOR ROAD SIGN QUESTIONS ---
        Question(
            id = 83,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue circular sign indicate?", "यह नीला गोलाकार चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Compulsory Turn Left", "बाएँ मुड़ना अनिवार्य"),
                LocalizedText("Left Turn Prohibited", "बाएँ मुड़ना मना"),
                LocalizedText("Left Hand Curve Ahead", "आगे बायाँ मोड़")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Blue circular signs with white arrows show compulsory actions; here you must turn left.",
                "नीले गोले में सफेद बायाँ तीर अनिवार्य रूप से बाएँ मुड़ने का निर्देश देता है।"
            ),
            signId = RoadSignId.COMPULSORY_LEFT
        ),
        Question(
            id = 84,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this mandatory sign mean?", "इस अनिवार्य चिन्ह का क्या अर्थ है?"),
            options = listOf(
                LocalizedText("Left Turn Prohibited", "बाएँ मुड़ना मना"),
                LocalizedText("Right Turn Prohibited", "दाएँ मुड़ना मना"),
                LocalizedText("Compulsory Turn Left", "बाएँ मुड़ना अनिवार्य")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A left-turn arrow crossed by a red slash inside a red circle means turning left is prohibited.",
                "लाल गोले में कटा हुआ बायाँ तीर दर्शाता है कि बाएँ मुड़ना मना है।"
            ),
            signId = RoadSignId.NO_LEFT_TURN
        ),
        Question(
            id = 85,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this mandatory sign prohibit?", "यह अनिवार्य चिन्ह क्या मना करता है?"),
            options = listOf(
                LocalizedText("Right Turn Prohibited", "दाएँ मुड़ना मना"),
                LocalizedText("Left Turn Prohibited", "बाएँ मुड़ना मना"),
                LocalizedText("U-Turn Prohibited", "यू-टर्न मना")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A right-turn arrow crossed out inside a red circle prohibits turning right.",
                "लाल गोले में कटा हुआ दायाँ तीर दर्शाता है कि दाएँ मुड़ना मना है।"
            ),
            signId = RoadSignId.NO_RIGHT_TURN
        ),
        Question(
            id = 86,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this red circular mandatory sign:", "इस लाल गोलाकार अनिवार्य चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("Overtaking Prohibited", "ओवरटेकिंग मना"),
                LocalizedText("No Entry", "प्रवेश निषेध"),
                LocalizedText("Parking Allowed", "पार्किंग स्थान")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Two side-by-side vehicles with a red slash indicate that overtaking is prohibited on this stretch.",
                "दो वाहनों के ऊपर लाल तिरछी रेखा बताती है कि इस स्थान पर ओवरटेक करना मना है।"
            ),
            signId = RoadSignId.NO_OVERTAKING
        ),
        Question(
            id = 87,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue circular horn sign instruct?", "नीले गोले में बना यह हॉर्न चिन्ह क्या निर्देश देता है?"),
            options = listOf(
                LocalizedText("Compulsory Sound Horn", "हॉर्न बजाना अनिवार्य"),
                LocalizedText("Horn Prohibited", "हॉर्न बजाना मना"),
                LocalizedText("Hospital Nearby", "पास में अस्पताल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Unlike the red-bordered prohibited sign, a blue circle horn sign instructs drivers to sound the horn.",
                "नीले गोले वाला हॉर्न चिन्ह अंधे मोड़ या संकरी सड़क पर हॉर्न बजाने का अनिवार्य निर्देश देता है।"
            ),
            signId = RoadSignId.COMPULSORY_HORN
        ),
        Question(
            id = 88,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this cautionary road sign:", "इस चेतावनी सड़क चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("Right Hand Curve", "दायाँ मोड़"),
                LocalizedText("Left Hand Curve", "बायाँ मोड़"),
                LocalizedText("Narrow Road Ahead", "आगे संकरी सड़क")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "The arrow curving right warns drivers of an upcoming right-hand bend; slow down before entering.",
                "दाईं ओर मुड़ता तीर आगे दायाँ मोड़ होने की चेतावनी देता है।"
            ),
            signId = RoadSignId.RIGHT_HAND_CURVE
        ),
        Question(
            id = 89,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this warning triangle signify?", "यह चेतावनी त्रिकोण क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Narrow Road Ahead", "आगे संकरी सड़क"),
                LocalizedText("One Way Road", "एकतरफ़ा रास्ता"),
                LocalizedText("Dual Carriageway", "दोहरी सड़क")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Two lines converging inward warn that the carriageway narrows ahead.",
                "अंदर की ओर संकरी होती दो रेखाएँ आगे सड़क संकरी होने की चेतावनी देती हैं।"
            ),
            signId = RoadSignId.NARROW_ROAD
        ),
        Question(
            id = 90,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What should drivers do on seeing this sign?", "यह चिन्ह देखकर चालकों को क्या करना चाहिए?"),
            options = listOf(
                LocalizedText("Slow down and watch for road maintenance workers", "गति धीमी करें और सड़क निर्माण कर्मियों से सावधान रहें"),
                LocalizedText("Speed up past the work zone", "कार्य क्षेत्र से तेज़ी से निकलें"),
                LocalizedText("Stop and park immediately", "तुरंत रुककर पार्क करें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Men at Work warns of active construction or repair personnel on or near the roadway.",
                "आगे कार्य प्रगति पर है; धीरे चलें और श्रमिकों की सुरक्षा का ध्यान रखें।"
            ),
            signId = RoadSignId.MEN_AT_WORK
        ),
        Question(
            id = 91,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this cautionary triangle:", "इस चेतावनी त्रिकोण को पहचानें:"),
            options = listOf(
                LocalizedText("Roundabout Ahead", "आगे गोलचक्कर"),
                LocalizedText("No Stopping", "रुकना मना"),
                LocalizedText("Speed Limit", "गति सीमा")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Slow down ahead of the roundabout and yield to vehicles already circulating from your right.",
                "आगे गोलचक्कर है; गति कम करें और दाईं ओर से आ रहे वाहनों को रास्ता दें।"
            ),
            signId = RoadSignId.ROUNDABOUT
        ),
        Question(
            id = 92,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What hazard does this sign warn about?", "यह चिन्ह किस खतरे की चेतावनी देता है?"),
            options = listOf(
                LocalizedText("Slippery Road", "फिसलन भरी सड़क"),
                LocalizedText("Winding Mountain Road", "घुमावदार पहाड़ी सड़क"),
                LocalizedText("Speed Breaker", "स्पीड ब्रेकर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Avoid harsh braking or sudden steering on slippery surfaces.",
                "फिसलन भरी सड़क पर अचानक ब्रेक लगाने या तेज़ मोड़ने से बचें।"
            ),
            signId = RoadSignId.SLIPPERY_ROAD
        ),
        Question(
            id = 93,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue informatory board show?", "यह नीला सूचनात्मक बोर्ड क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Petrol Pump / Fuel Station nearby", "पास में पेट्रोल पंप"),
                LocalizedText("Parking Lot", "पार्किंग स्थल"),
                LocalizedText("Hospital", "अस्पताल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "The fuel dispenser icon indicates a petrol/diesel station ahead or nearby.",
                "यह चिन्ह आगे या पास में ईंधन स्टेशन (पेट्रोल पंप) की सूचना देता है।"
            ),
            signId = RoadSignId.PETROL_PUMP
        ),
        Question(
            id = 94,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this green informatory sign indicate?", "यह हरा सूचनात्मक चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("First Aid Post nearby", "पास में प्राथमिक उपचार केंद्र"),
                LocalizedText("Parking Allowed", "पार्किंग स्थान"),
                LocalizedText("Give Way", "रास्ता दें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A white cross on a green board marks a nearby First Aid Post for emergency care.",
                "हरे बोर्ड पर सफेद क्रॉस प्राथमिक उपचार केंद्र की उपलब्धता दर्शाता है।"
            ),
            signId = RoadSignId.FIRST_AID
        ),
        Question(
            id = 95,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue 'P' sign indicate?", "यह नीला 'P' चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Parking Allowed", "पार्किंग स्थान"),
                LocalizedText("Pedestrian Zone", "पैदल क्षेत्र"),
                LocalizedText("No Parking", "पार्किंग निषेध")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A white 'P' on a blue board without a red slash marks a designated parking area.",
                "बिना लाल रेखा वाले नीले बोर्ड पर सफेद 'P' अधिकृत पार्किंग स्थान दर्शाता है।"
            ),
            signId = RoadSignId.PARKING
        ),

        // --- SAFETY, VEHICLE CONTROLS & CONDUCT ---
        Question(
            id = 96,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What does 'hydroplaning' (aquaplaning) mean while driving on wet roads?",
                "गीली सड़क पर ड्राइविंग के दौरान 'हाइड्रोप्लेनिंग' (एक्वाप्लेनिंग) का क्या अर्थ है?"
            ),
            options = listOf(
                LocalizedText("Tyres lose contact with the road and skim on a thin film of water", "टायरों का सड़क से संपर्क टूट जाना और पानी की परत पर फिसलना"),
                LocalizedText("Water entering the exhaust pipe", "साइलेंसर में पानी जाना"),
                LocalizedText("Headlights dimming automatically", "हेडलाइट का अपने आप धीमा होना")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Slow down in heavy rain and maintain good tyre tread depth to prevent hydroplaning.",
                "तेज़ बारिश में गति कम रखें और टायर की ग्रिप सही रखें ताकि वाहन फिसले नहीं।"
            )
        ),
        Question(
            id = 97,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "Which lights should you use when driving in thick fog?",
                "घने कोहरे में वाहन चलाते समय कौन-सी लाइटों का उपयोग करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Low-beam headlights and fog lamps", "लो-बीम हेडलाइट और फॉग लैंप"),
                LocalizedText("High-beam headlights only", "केवल हाई-बीम हेडलाइट"),
                LocalizedText("No lights during morning fog", "सुबह के कोहरे में कोई लाइट नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "High beams bounce off fog droplets causing glare; low beams and fog lamps illuminate the road closer ahead.",
                "हाई बीम कोहरे से टकराकर चमक पैदा करती है; लो-बीम और फॉग लैंप अधिक सुरक्षित हैं।"
            )
        ),
        Question(
            id = 98,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "If your brakes suddenly fail while driving, what should you do?",
                "यदि वाहन चलाते समय अचानक ब्रेक फेल हो जाएँ, तो आपको क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Stay calm, downshift gradually, pump the brake pedal, and apply handbrake gently", "शांत रहें, धीरे-धीरे निचले गियर में आएँ, ब्रेक पंप करें और हैंडब्रेक धीरे से लगाएँ"),
                LocalizedText("Turn off the ignition immediately on a busy road", "व्यस्त सड़क पर तुरंत इंजन बंद कर दें"),
                LocalizedText("Steer sharply into the opposite lane", "तेज़ी से विपरीत लेन में मोड़ दें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Engine braking plus gentle, progressive use of the handbrake brings the vehicle safely to a halt without losing steering.",
                "इंजन ब्रेकिंग और धीरे से हैंडब्रेक का उपयोग करके वाहन को सुरक्षित रोका जा सकता है।"
            )
        ),
        Question(
            id = 99,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "How do you safely handle a sudden front tyre blowout at highway speed?",
                "हाईवे पर अचानक अगला टायर फटने पर सुरक्षित रूप से क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Slam the brakes hard immediately", "तुरंत पूरी ताकत से ब्रेक दबाएँ"),
                LocalizedText("Grip the steering firmly, ease off the accelerator, and let the vehicle slow down straight", "स्टीयरिंग मजबूती से पकड़ें, एक्सीलरेटर छोड़ें और वाहन को सीधी रेखा में धीमा होने दें"),
                LocalizedText("Swerve quickly onto the shoulder", "तेज़ी से किनारे की ओर मोड़ें")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Hard braking during a blowout can cause a rollover or skid. Keep straight and decelerate smoothly.",
                "अचानक ब्रेक लगाने से वाहन पलट सकता है। स्टीयरिंग सीधा रखकर धीरे-धीरे रोकें।"
            )
        ),
        Question(
            id = 100,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What does the 'Good Samaritan' law in India protect?",
                "भारत में 'गुड समेरिटन' (नेक मददगार) कानून किसे सुरक्षा देता है?"
            ),
            options = listOf(
                LocalizedText("Bystanders who voluntarily help road accident victims in good faith", "सड़क दुर्घटना घायलों की स्वेच्छा से मदद करने वाले नागरिकों को"),
                LocalizedText("Drivers who flee an accident scene", "दुर्घटना स्थल से भागने वाले चालकों को"),
                LocalizedText("Commercial toll operators", "टोल संचालकों को")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Section 134A of the MV Act protects Good Samaritans from civil or criminal liability and unnecessary harassment.",
                "धारा 134A घायलों की मदद करने वाले नागरिकों को कानूनी परेशानी और दायित्व से सुरक्षा प्रदान करती है।"
            )
        ),
        Question(
            id = 101,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "How many persons are legally permitted to ride on a two-wheeler motorcycle/scooter?",
                "दोपहिया वाहन (मोटरसाइकिल/स्कूटर) पर कानूनी रूप से कितने व्यक्ति बैठ सकते हैं?"
            ),
            options = listOf(
                LocalizedText("Only 2 (the rider and 1 pillion)", "केवल 2 (चालक और पीछे 1 सवारी)"),
                LocalizedText("3 adults", "3 वयस्क"),
                LocalizedText("Up to 4 if travelling slowly", "धीरे चलने पर 4 तक")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Triple riding is unsafe, unbalances the two-wheeler, and is punishable under the Motor Vehicles Act.",
                "तीन सवारी (ट्रिपल राइडिंग) असुरक्षित और मोटर वाहन अधिनियम के तहत दंडनीय है।"
            )
        ),
        Question(
            id = 102,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "Why is keeping tyres properly inflated important?",
                "टायरों में सही हवा का दबाव बनाए रखना क्यों महत्वपूर्ण है?"
            ),
            options = listOf(
                LocalizedText("Better grip, shorter braking distance, safer handling, and better fuel efficiency", "बेहतर पकड़, कम ब्रेकिंग दूरी, सुरक्षित नियंत्रण और बेहतर माइलेज"),
                LocalizedText("It makes the horn louder", "इससे हॉर्न तेज़ बजता है"),
                LocalizedText("It only affects paint life", "यह केवल पेंट को प्रभावित करता है")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Both under-inflated and over-inflated tyres reduce traction, increase wear, and raise blowout risk.",
                "कम या अधिक हवा टायर की पकड़ घटाती है और टायर फटने का जोखिम बढ़ाती है।"
            )
        ),
        Question(
            id = 103,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "When using hazard warning lights, you should switch them on:",
                "हैज़र्ड (चेतावनी) लाइटों का उपयोग कब करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("When your vehicle is stopped/disabled and poses a hazard to traffic", "जब आपका वाहन खराब या रुककर यातायात के लिए खतरा हो"),
                LocalizedText("While driving fast through a green light", "हरी बत्ती पर तेज़ चलते समय"),
                LocalizedText("To park illegally in a No Parking zone", "नो पार्किंग में गलत पार्किंग करने के लिए")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Hazard lights warn other drivers of a stationary obstruction or emergency — not for routine driving or illegal parking.",
                "हैज़र्ड लाइट केवल आपात स्थिति या खराब वाहन की चेतावनी के लिए है।"
            )
        ),
        Question(
            id = 104,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What should you always check before reversing your vehicle?",
                "वाहन को रिवर्स (पीछे) करने से पहले आपको हमेशा क्या जाँचना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Check all mirrors and look directly behind for children, pedestrians, or obstacles", "सभी शीशे देखें और पीछे सीधे मुड़कर बच्चों/पैदल यात्रियों की जाँच करें"),
                LocalizedText("Just reverse quickly if the road seems quiet", "सड़क शांत लगे तो तेज़ी से पीछे ले लें"),
                LocalizedText("Sound the horn continuously instead of looking", "देखने के बजाय केवल हॉर्न बजाएँ")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Mirrors have blind spots directly behind a vehicle; always visually confirm the area is clear.",
                "शीशों में ब्लाइंड स्पॉट होते हैं; रिवर्स से पहले पीछे सीधे देखकर सुनिश्चित करें।"
            )
        ),
        Question(
            id = 105,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What does 'defensive driving' primarily mean?",
                "'डिफेंसिव ड्राइविंग' (सुरक्षात्मक चालन) का मुख्य अर्थ क्या है?"
            ),
            options = listOf(
                LocalizedText("Anticipating hazards and mistakes of other road users to avoid crashes", "अन्य चालकों की संभावित गलतियों का अनुमान लगाकर दुर्घटना से बचना"),
                LocalizedText("Driving extremely slowly in the fast lane", "तेज़ लेन में बहुत धीरे चलना"),
                LocalizedText("Never using mirrors or indicators", "शीशों और इंडिकेटर का उपयोग न करना")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Defensive drivers stay alert, keep safe margins, and react calmly even when others break rules.",
                "सुरक्षात्मक चालक सतर्क रहता है, सुरक्षित दूरी बनाए रखता है और संभावित खतरों से पहले ही बचता है।"
            )
        ),
        Question(
            id = 106,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "When riding a motorcycle at night, wearing light-coloured or reflective clothing helps:",
                "रात में दोपहिया चलाते समय हल्के रंग या रिफ्लेक्टिव कपड़े पहनने से क्या लाभ है?"
            ),
            options = listOf(
                LocalizedText("Other drivers spot you earlier from a greater distance", "अन्य चालक आपको दूर से ही स्पष्ट देख सकते हैं"),
                LocalizedText("It increases engine speed", "इससे इंजन की गति बढ़ती है"),
                LocalizedText("No effect on safety", "सुरक्षा पर कोई प्रभाव नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "High visibility is vital for two-wheeler riders in low-light, rain, or unlit highway conditions.",
                "रात या खराब मौसम में रिफ्लेक्टिव कपड़े दुर्घटना की संभावना को काफी कम करते हैं।"
            )
        ),

        // --- FINES, PENALTIES & MV ACT ---
        Question(
            id = 107,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What is the penalty for unauthorized racing or trials of speed on public roads (Sec. 189)?",
                "सार्वजनिक सड़क पर अवैध रेसिंग या गति परीक्षण (धारा 189) करने पर क्या दंड है?"
            ),
            options = listOf(
                LocalizedText("₹5,000 fine and/or up to 3 months jail (1st offence)", "₹5,000 जुर्माना और/या 3 माह तक सजा (प्रथम अपराध)"),
                LocalizedText("₹500 warning fine only", "केवल ₹500 जुर्माना"),
                LocalizedText("No penalty on empty roads", "खाली सड़क पर कोई दंड नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Section 189 penalizes racing on public roads with ₹5,000 fine and/or imprisonment; repeat offences attract ₹10,000.",
                "धारा 189 के तहत सार्वजनिक सड़क पर रेसिंग पर ₹5,000 जुर्माना और/या जेल की सजा हो सकती है।"
            )
        ),
        Question(
            id = 108,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What is the fine for driving an overloaded passenger two-wheeler (triple riding) under Sec. 194C?",
                "दोपहिया पर तीन सवारी (ओवरलोडिंग) करने पर धारा 194C के तहत क्या दंड है?"
            ),
            options = listOf(
                LocalizedText("₹2,000 fine + 3-month licence disqualification", "₹2,000 जुर्माना + 3 माह लाइसेंस निलंबन"),
                LocalizedText("₹100 fine only", "केवल ₹100 जुर्माना"),
                LocalizedText("₹10,000 fine", "₹10,000 जुर्माना")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under Section 194C of the MV (Amendment) Act 2019, overloading a two-wheeler carries a ₹2,000 fine and 3-month licence disqualification.",
                "संशोधित MV अधिनियम 2019 की धारा 194C के तहत दोपहिया ओवरलोडिंग पर ₹2,000 जुर्माना और 3 माह का लाइसेंस निलंबन है।"
            )
        ),
        Question(
            id = 109,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Using a multi-toned, excessively loud, or prohibited pressure horn in a silent zone violates:",
                "शांत क्षेत्र में तेज़ या प्रतिबंधित प्रेशर हॉर्न बजाना किसका उल्लंघन है?"
            ),
            options = listOf(
                LocalizedText("Road safety and noise pollution norms under the MV Act", "MV अधिनियम के ध्वनि प्रदूषण व सड़क सुरक्षा नियमों का"),
                LocalizedText("No law restricts horns", "कोई कानून हॉर्न पर रोक नहीं लगाता"),
                LocalizedText("Only municipal tax rules", "केवल नगर निगम कर नियमों का")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under CMVR and Section 190/194F, excessive or prohibited horns attract fines for noise pollution.",
                "CMVR व धारा 194F के अंतर्गत प्रतिबंधित या अनावश्यक तेज़ हॉर्न बजाने पर जुर्माना लगता है।"
            )
        ),
        Question(
            id = 110,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What happens if a vehicle is driven by a minor (under 18 for geared/LMV) under Sec. 199A?",
                "धारा 199A के तहत नाबालिग द्वारा वाहन चलाने पर क्या कार्रवाई होती है?"
            ),
            options = listOf(
                LocalizedText("Guardian/owner faces ₹25,000 fine, up to 3 years jail, and RC cancelled for 12 months", "अभिभावक पर ₹25,000 जुर्माना, 3 वर्ष तक सजा व 12 माह RC रद्द"),
                LocalizedText("Only a written warning to the minor", "केवल नाबालिग को लिखित चेतावनी"),
                LocalizedText("₹200 challan", "₹200 चालान")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "The guardian or owner is held legally responsible and the minor becomes ineligible for a DL until age 25.",
                "अभिभावक/मालिक उत्तरदायी होते हैं और नाबालिग 25 वर्ष की आयु तक लाइसेंस के अयोग्य हो सकता है।"
            )
        ),
        Question(
            id = 111,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "When can a police officer seize/suspend a driving licence for serious offences?",
                "गंभीर अपराधों में पुलिस अधिकारी ड्राइविंग लाइसेंस कब निलंबन हेतु जब्त कर सकते हैं?"
            ),
            options = listOf(
                LocalizedText("Drunk driving, dangerous driving, red-light jumping, over-speeding, mobile use", "नशे में ड्राइविंग, खतरनाक ड्राइविंग, लाल बत्ती तोड़ना, तेज़ गति, मोबाइल उपयोग"),
                LocalizedText("Never under any circumstance", "किसी भी परिस्थिति में नहीं"),
                LocalizedText("Only if the car is dirty", "केवल कार गंदी होने पर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under Section 206 of the MV Act, authorities may impound the DL for specified safety violations and send it for disqualification.",
                "धारा 206 के अंतर्गत गंभीर यातायात उल्लंघनों पर DL निलंबन हेतु जब्त किया जा सकता है।"
            )
        ),
        Question(
            id = 112,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What is the penalty for driving an unregistered vehicle on a public road (Sec. 192)?",
                "बिना पंजीकरण (RC) वाले वाहन को सार्वजनिक सड़क पर चलाने (धारा 192) पर क्या जुर्माना है?"
            ),
            options = listOf(
                LocalizedText("₹5,000 (1st offence) / ₹10,000 (repeat offence)", "₹5,000 (प्रथम अपराध) / ₹10,000 (दोबारा)"),
                LocalizedText("₹500 only", "केवल ₹500"),
                LocalizedText("No fine for private cars", "निजी कारों के लिए कोई जुर्माना नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Every motor vehicle used in a public place must display valid registration under the MV Act.",
                "सार्वजनिक स्थान पर चलाए जाने वाले प्रत्येक वाहन का वैध पंजीकरण अनिवार्य है।"
            )
        ),

        // --- MORE RULES OF THE ROAD ---
        Question(
            id = 113,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What does a broken (dashed) white centre line on a road mean?",
                "सड़क के बीच में टूटी हुई (डैश वाली) सफेद रेखा का क्या अर्थ है?"
            ),
            options = listOf(
                LocalizedText("You may change lanes or overtake when it is safe and clear", "सुरक्षित और रास्ता साफ होने पर आप लेन बदल या ओवरटेक कर सकते हैं"),
                LocalizedText("Road is closed ahead", "आगे सड़क बंद है"),
                LocalizedText("Strictly no lane change", "लेन बदलना सख्त मना है")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Unlike a solid continuous line, a dashed line permits overtaking or lane changing with caution.",
                "टूटी हुई सफेद रेखा सावधानी के साथ लेन बदलने या ओवरटेक करने की अनुमति देती है।"
            )
        ),
        Question(
            id = 114,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Where should you stop your vehicle at a red traffic signal?",
                "लाल ट्रैफिक सिग्नल पर आपको वाहन कहाँ रोकना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Behind the stop line and before the zebra crossing", "स्टॉप लाइन के पीछे और ज़ेब्रा क्रॉसिंग से पहले"),
                LocalizedText("On top of the zebra crossing", "ज़ेब्रा क्रॉसिंग के ऊपर"),
                LocalizedText("Slightly inside the intersection", "चौराहे के थोड़ा अंदर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Keeping behind the stop line keeps the pedestrian crossing completely free and safe.",
                "स्टॉप लाइन के पीछे रुकने से पैदल यात्री क्रॉसिंग पूरी तरह सुरक्षित और खाली रहती है।"
            )
        ),
        Question(
            id = 115,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When turning right from a main road into a side street, you should:",
                "मुख्य सड़क से दाईं ओर की गली में मुड़ते समय आपको:"
            ),
            options = listOf(
                LocalizedText("Signal early, move near the centre line, yield to oncoming traffic, and turn carefully", "पहले इंडिकेटर दें, बीच वाली रेखा के पास आएँ, सामने के वाहनों को रास्ता देकर सुरक्षित मुड़ें"),
                LocalizedText("Turn sharply from the leftmost lane", "सबसे बाईं लेन से अचानक मुड़ें"),
                LocalizedText("Turn without checking mirrors", "शीशे देखे बिना मुड़ें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Wait for a safe gap in oncoming traffic before crossing their path to turn right.",
                "दाएँ मुड़ते समय सामने से आने वाले यातायात के सुरक्षित गुज़रने की प्रतीक्षा करें।"
            )
        ),
        Question(
            id = 116,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "If a traffic signal turns green while a pedestrian is still crossing in front of you, you must:",
                "यदि सिग्नल हरा हो जाए लेकिन कोई पैदल यात्री अभी भी सड़क पार कर रहा हो, तो आपको:"
            ),
            options = listOf(
                LocalizedText("Wait patiently until the pedestrian reaches safety", "पैदल यात्री के सुरक्षित पार होने तक धैर्य से प्रतीक्षा करें"),
                LocalizedText("Honk loudly and move forward", "ज़ोर से हॉर्न बजाकर आगे बढ़ें"),
                LocalizedText("Swerve closely behind them", "उनके बिल्कुल पास से निकालें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A green light allows you to proceed only when the intersection is clear of pedestrians and vehicles.",
                "हरी बत्ती का अर्थ सुरक्षित होने पर आगे बढ़ना है; पहले पैदल यात्री को पार करने दें।"
            )
        ),
        Question(
            id = 117,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "Why is tailgating (driving too close behind another vehicle) dangerous?",
                "आगे वाले वाहन के बहुत पास चलना (टेलगेटिंग) क्यों खतरनाक है?"
            ),
            options = listOf(
                LocalizedText("It leaves insufficient time and distance to stop if they brake suddenly", "अचानक ब्रेक लगने पर रुकने के लिए पर्याप्त समय और दूरी नहीं बचती"),
                LocalizedText("It reduces tyre tread noise", "इससे टायर का शोर कम होता है"),
                LocalizedText("It improves visibility of road signs", "इससे सड़क संकेत बेहतर दिखते हैं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Always maintain a safe stopping gap, especially on highways and wet surfaces.",
                "अचानक ब्रेक की स्थिति में टक्कर से बचने के लिए हमेशा सुरक्षित दूरी बनाए रखें।"
            )
        ),
        Question(
            id = 118,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What does 'LMV' stand for on an Indian driving licence?",
                "भारतीय ड्राइविंग लाइसेंस पर 'LMV' का क्या अर्थ होता है?"
            ),
            options = listOf(
                LocalizedText("Light Motor Vehicle", "लाइट मोटर व्हीकल (हल्का मोटर वाहन)"),
                LocalizedText("Large Moving Van", "लार्ज मूविंग वैन"),
                LocalizedText("Licensed Motor Vendor", "लाइसेंस्ड मोटर वेंडर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "LMV authorizes driving cars, jeeps, and light vehicles up to 7,500 kg gross vehicle weight.",
                "LMV श्रेणी के तहत कार, जीप और 7,500 किग्रा तक के हल्के वाहन चलाए जा सकते हैं।"
            )
        ),
        Question(
            id = 119,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What does 'MCWG' stand for on an Indian driving licence?",
                "भारतीय ड्राइविंग लाइसेंस पर 'MCWG' का क्या अर्थ होता है?"
            ),
            options = listOf(
                LocalizedText("Motorcycle With Gear", "गियर वाली मोटरसाइकिल"),
                LocalizedText("Motor Car With Gear", "गियर वाली मोटर कार"),
                LocalizedText("Heavy Commercial Goods", "भारी व्यावसायिक माल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "MCWG covers geared motorcycles (and generally gearless scooters too); MCWOG covers gearless two-wheelers only.",
                "MCWG गियर वाली मोटरसाइकिल के लिए है, जबकि MCWOG केवल बिना गियर वाले दोपहिया के लिए है।"
            )
        ),
        Question(
            id = 120,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What should you do if a police officer asks to inspect your driving licence or vehicle documents?",
                "यदि कोई अधिकृत पुलिस अधिकारी आपके ड्राइविंग लाइसेंस या वाहन दस्तावेज़ माँगे, तो आपको:"
            ),
            options = listOf(
                LocalizedText("Produce valid physical or DigiLocker/mParivahan documents politely", "विनम्रता से वैध मूल या डिजिलॉकर/mParivahan दस्तावेज़ दिखाएँ"),
                LocalizedText("Refuse and drive away", "मना कर आगे बढ़ जाएँ"),
                LocalizedText("Hand over a photocopy of a friend's licence", "किसी मित्र के लाइसेंस की फोटोकॉपी दें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under Section 130 of the MV Act, drivers must produce valid DL, RC, Insurance, and PUC when demanded by an authorized officer.",
                "धारा 130 के अनुसार अधिकृत अधिकारी द्वारा माँगने पर वैध DL, RC, बीमा और PUC दिखाना अनिवार्य है।"
            )
        )
    )
}
