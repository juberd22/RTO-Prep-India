package org.rtolibre.app.data

object QuestionBank {
    private val coreQuestions: List<Question> = listOf(
        // --- TRAFFIC RULES ---
        Question(
            id = 1,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Near a pedestrian crossing, when people are waiting to cross the road, you should:",
                "पैदल यात्री क्रॉसिंग के पास जब लोग सड़क पार करने का इंतज़ार कर रहे हों, तो आपको:"
            ),
            options = listOf(
                LocalizedText("Sound the horn and proceed", "हॉर्न बजाकर आगे बढ़ जाना चाहिए"),
                LocalizedText("Slow down, sound the horn, and proceed", "गति धीमी कर हॉर्न बजाकर आगे बढ़ें"),
                LocalizedText("Stop the vehicle and wait till pedestrians cross", "वाहन रोककर पैदल यात्रियों के पार करने की प्रतीक्षा करें")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Pedestrians always have right of way at zebra crossings. Stop before the stop line until they cross safely.",
                "ज़ेब्रा क्रॉसिंग पर पैदल यात्रियों को हमेशा प्राथमिकता होती है। उन्हें सुरक्षित पार करने दें।"
            )
        ),
        Question(
            id = 2,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "You are approaching a narrow bridge and another vehicle is about to enter from the opposite side. You should:",
                "आप एक संकरे पुल के पास पहुँच रहे हैं और सामने से एक अन्य वाहन आने वाला है। आपको:"
            ),
            options = listOf(
                LocalizedText("Increase speed and try to cross first", "गति बढ़ाकर पहले पुल पार करने का प्रयास करें"),
                LocalizedText("Switch on headlights and cross", "हेडलाइट जलाकर पार करें"),
                LocalizedText("Wait until the other vehicle crosses the bridge", "दूसरा वाहन पुल पार कर ले, तब तक प्रतीक्षा करें")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "On a narrow bridge, only one vehicle can pass safely at a time. Wait for the vehicle already crossing or closer to pass first.",
                "संकरे पुल पर एक समय में एक ही वाहन सुरक्षित रूप से निकल सकता है। दूसरे वाहन के निकलने की प्रतीक्षा करें।"
            )
        ),
        Question(
            id = 3,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "On a two-way road, you should always drive on the:",
                "दो-तरफ़ा सड़क पर आपको हमेशा किस ओर वाहन चलाना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Left side of the road", "सड़क के बाईं ओर"),
                LocalizedText("Right side of the road", "सड़क के दाईं ओर"),
                LocalizedText("Centre of the road", "सड़क के बीच में")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "India follows left-hand traffic rules; always keep to the left side of the road except when overtaking.",
                "भारत में बाएँ हाथ का यातायात नियम लागू है; ओवरटेक करते समय को छोड़कर हमेशा बाईं ओर चलें।"
            )
        ),
        Question(
            id = 4,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When overtaking another vehicle, you must generally overtake from the:",
                "किसी अन्य वाहन को ओवरटेक करते समय, सामान्यतः किस ओर से ओवरटेक करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Left side of that vehicle", "उस वाहन के बाईं ओर से"),
                LocalizedText("Right side of that vehicle", "उस वाहन के दाईं ओर से"),
                LocalizedText("Either side if the road is wide", "सड़क चौड़ी होने पर किसी भी ओर से")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Always overtake from the right side, except when the vehicle ahead is clearly signalling a right turn.",
                "हमेशा दाईं ओर से ओवरटेक करें, सिवाय तब जब आगे वाला वाहन दाएँ मुड़ने का संकेत दे रहा हो।"
            )
        ),
        Question(
            id = 5,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When a vehicle approaches an unguarded level crossing, the driver should:",
                "मानवरहित रेलवे क्रॉसिंग पर पहुँचने पर वाहन चालक को क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Stop on the left, ensure no train is approaching, then cross", "बाईं ओर रुककर सुनिश्चित करें कि कोई ट्रेन नहीं आ रही है, फिर पार करें"),
                LocalizedText("Sound the horn continuously and cross fast", "लगातार हॉर्न बजाते हुए तेज़ी से पार करें"),
                LocalizedText("Wait for another vehicle to go first", "किसी अन्य वाहन के पहले जाने की प्रतीक्षा करें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Stop safely before the track, look both ways and listen carefully for any approaching train before crossing.",
                "पटरी से पहले सुरक्षित रूप से रुकें, दोनों ओर देखें और सुनें कि कोई ट्रेन तो नहीं आ रही।"
            )
        ),
        Question(
            id = 6,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When turning left at a junction, you should:",
                "चौराहे पर बाएँ मुड़ते समय आपको:"
            ),
            options = listOf(
                LocalizedText("Keep to the left and turn carefully using the indicator", "इंडिकेटर देकर बाईं ओर रहते हुए सावधानी से मुड़ें"),
                LocalizedText("Move to the right lane first", "पहले दाईं लेन में जाएँ"),
                LocalizedText("Turn sharply without signalling", "बिना संकेत दिए तेज़ी से मुड़ जाएँ")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Always indicate in advance, move into the left lane, slow down, and watch for pedestrians and cyclists.",
                "पहले से इंडिकेटर दें, बाईं लेन में रहें, गति धीमी करें और पैदल यात्रियों का ध्यान रखें।"
            )
        ),
        Question(
            id = 7,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What does a continuous yellow or white centre line on a road indicate?",
                "सड़क के बीच में लगातार पीली या सफेद रेखा का क्या अर्थ है?"
            ),
            options = listOf(
                LocalizedText("Overtaking is encouraged", "ओवरटेक करने की अनुमति है"),
                LocalizedText("Do not cross the line to overtake", "ओवरटेक करने के लिए इस रेखा को पार न करें"),
                LocalizedText("Parking zone ahead", "आगे पार्किंग क्षेत्र है")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A solid/continuous line means lane changing or crossing into the opposite lane to overtake is prohibited.",
                "लगातार सीधी रेखा का अर्थ है कि ओवरटेक या लेन बदलने के लिए इसे पार करना मना है।"
            )
        ),
        Question(
            id = 8,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Which vehicles must always be given free passage?",
                "किन वाहनों को हमेशा बिना रुके रास्ता दिया जाना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Heavy goods trucks", "भारी मालवाहक ट्रक"),
                LocalizedText("Ambulances and fire service vehicles", "एम्बुलेंस और फायर ब्रिगेड वाहन"),
                LocalizedText("Express buses", "एक्सप्रेस बसें")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Emergency vehicles such as ambulances and fire engines have priority at all times under the MV Act.",
                "मोटर वाहन अधिनियम के तहत एम्बुलेंस और दमकल जैसे आपातकालीन वाहनों को हमेशा प्राथमिकता दें।"
            )
        ),
        Question(
            id = 9,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When entering a roundabout, you must give way to:",
                "गोलचक्कर में प्रवेश करते समय किसे प्राथमिकता देनी चाहिए?"
            ),
            options = listOf(
                LocalizedText("Traffic coming from your right (already in the roundabout)", "आपके दाईं ओर से आ रहे (गोलचक्कर में मौजूद) यातायात को"),
                LocalizedText("Traffic coming from your left", "आपके बाईं ओर से आ रहे यातायात को"),
                LocalizedText("Larger vehicles only", "केवल बड़े वाहनों को")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "In India, traffic inside a roundabout moves clockwise; always yield to vehicles approaching from your right.",
                "भारत में गोलचक्कर में यातायात घड़ी की दिशा में चलता है; दाईं ओर से आने वाले वाहनों को रास्ता दें।"
            )
        ),
        Question(
            id = 10,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "A flashing amber (yellow) traffic light at an intersection means:",
                "चौराहे पर जलती-बुझती पीली (अंबर) बत्ती का क्या अर्थ है?"
            ),
            options = listOf(
                LocalizedText("Stop immediately and wait for green", "तुरंत रुकें और हरी बत्ती की प्रतीक्षा करें"),
                LocalizedText("Slow down and proceed with caution", "गति धीमी करें और सावधानी से आगे बढ़ें"),
                LocalizedText("Speed up to clear the junction", "चौराहा पार करने के लिए गति बढ़ाएँ")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A blinking yellow signal cautions drivers to slow down, check for crossing traffic, and proceed safely.",
                "झपकती पीली बत्ती चालकों को धीरे चलने और सावधानी से चौराहा पार करने की चेतावनी देती है।"
            )
        ),
        Question(
            id = 11,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When parking your vehicle at night on a road where there is no street light, you should:",
                "रात में बिना स्ट्रीट लाइट वाली सड़क पर वाहन पार्क करते समय आपको:"
            ),
            options = listOf(
                LocalizedText("Keep parking lights switched on", "पार्किंग लाइट चालू रखनी चाहिए"),
                LocalizedText("Lock the vehicle and turn off all lights", "सभी लाइट बंद कर वाहन लॉक कर देना चाहिए"),
                LocalizedText("Leave the high beam on", "हाई बीम चालू रखनी चाहिए")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Parking lights make your stationary vehicle visible to oncoming traffic in the dark.",
                "पार्किंग लाइट अंधेरे में अन्य वाहनों को आपके खड़े वाहन की स्थिति दिखाती है।"
            )
        ),
        Question(
            id = 12,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Where is U-turning strictly prohibited?",
                "कहाँ पर यू-टर्न लेना सख्त मना है?"
            ),
            options = listOf(
                LocalizedText("On a road with a solid white line or 'No U-Turn' sign", "लगातार सफेद रेखा या 'यू-टर्न मना' चिन्ह वाली सड़क पर"),
                LocalizedText("At a permitted median opening", "अनुमत डिवाइडर कट पर"),
                LocalizedText("On an empty residential street", "खाली आवासीय सड़क पर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Never make a U-turn where prohibited by road markings, signs, bridges, curves, or busy intersections.",
                "जहाँ चिन्ह या सड़क की रेखा से मना किया गया हो वहाँ कभी यू-टर्न न लें।"
            )
        ),

        // --- ROAD SIGNS ---
        Question(
            id = 13,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this road sign mean?", "इस सड़क चिन्ह का क्या अर्थ है?"),
            options = listOf(
                LocalizedText("Stop", "रुकें"),
                LocalizedText("No Parking", "पार्किंग निषेध"),
                LocalizedText("Hospital Ahead", "आगे अस्पताल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "An octagonal red sign means STOP. Come to a complete halt before the stop line.",
                "अष्टकोणीय लाल चिन्ह का अर्थ है रुकें। स्टॉप लाइन से पहले पूरी तरह रुकें।"
            ),
            signId = RoadSignId.STOP
        ),
        Question(
            id = 14,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this triangular sign indicate?", "यह त्रिकोणीय चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("School Ahead", "आगे स्कूल"),
                LocalizedText("Give Way", "रास्ता दें"),
                LocalizedText("Speed Breaker", "स्पीड ब्रेकर")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "An inverted triangle with a red border means Give Way to traffic on the priority road.",
                "उल्टा लाल किनारे वाला त्रिकोण का अर्थ है अन्य वाहनों को रास्ता दें।"
            ),
            signId = RoadSignId.GIVE_WAY
        ),
        Question(
            id = 15,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this road sign:", "इस सड़क चिन्ह की पहचान करें:"),
            options = listOf(
                LocalizedText("One Way", "एकतरफ़ा रास्ता"),
                LocalizedText("No Entry", "प्रवेश निषेध"),
                LocalizedText("Overtaking Prohibited", "ओवरटेकिंग मना")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A red circle with a white horizontal bar indicates No Entry for all vehicles.",
                "लाल गोले में सफेद क्षैतिज पट्टी का अर्थ सभी वाहनों के लिए प्रवेश निषेध है।"
            ),
            signId = RoadSignId.NO_ENTRY
        ),
        Question(
            id = 16,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this sign instruct?", "यह चिन्ह क्या निर्देश देता है?"),
            options = listOf(
                LocalizedText("No Stopping", "रुकना मना"),
                LocalizedText("No Parking", "पार्किंग निषेध"),
                LocalizedText("Parking Allowed", "पार्किंग स्थान")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A single diagonal red slash over 'P' means No Parking.",
                "'P' पर एक तिरछी लाल रेखा का अर्थ पार्किंग निषेध है।"
            ),
            signId = RoadSignId.NO_PARKING
        ),
        Question(
            id = 17,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this sign with two red diagonals indicate?", "दो लाल तिरछी रेखाओं वाला यह चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("No Parking", "पार्किंग निषेध"),
                LocalizedText("No Stopping or Standing", "रुकना या खड़ा होना मना"),
                LocalizedText("First Aid Post", "प्राथमिक उपचार केंद्र")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A red cross inside a blue/red circle means neither stopping nor parking is permitted.",
                "लाल क्रॉस वाले इस चिन्ह का अर्थ है कि यहाँ रुकना और खड़ा होना दोनों वर्जित हैं।"
            ),
            signId = RoadSignId.NO_STOPPING
        ),
        Question(
            id = 18,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this warning sign:", "इस चेतावनी चिन्ह की पहचान करें:"),
            options = listOf(
                LocalizedText("Pedestrian Crossing Ahead", "आगे पैदल यात्री क्रॉसिंग"),
                LocalizedText("Men at Work", "आगे कार्य प्रगति पर"),
                LocalizedText("Narrow Road Ahead", "आगे संकरी सड़क")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "This cautionary sign warns drivers of a zebra crossing ahead where pedestrians may cross.",
                "यह चेतावनी चिन्ह आगे ज़ेब्रा क्रॉसिंग होने की सूचना देता है।"
            ),
            signId = RoadSignId.PEDESTRIAN_CROSSING
        ),
        Question(
            id = 19,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this mandatory sign mean?", "इस अनिवार्य चिन्ह का क्या अर्थ है?"),
            options = listOf(
                LocalizedText("Compulsory Sound Horn", "हॉर्न बजाना अनिवार्य"),
                LocalizedText("Horn Prohibited", "हॉर्न बजाना मना"),
                LocalizedText("Silent Zone Ends", "शांत क्षेत्र समाप्त")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A horn crossed out inside a red circle means Horn Prohibited (Silent Zone).",
                "लाल गोले में कटा हुआ हॉर्न दर्शाता है कि हॉर्न बजाना मना है।"
            ),
            signId = RoadSignId.NO_HORN
        ),
        Question(
            id = 20,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue circular sign require?", "यह नीला गोलाकार चिन्ह क्या अनिवार्य करता है?"),
            options = listOf(
                LocalizedText("Turn left compulsory", "बाएँ मुड़ना अनिवार्य"),
                LocalizedText("Keep straight ahead only", "केवल सीधे आगे बढ़ना अनिवार्य"),
                LocalizedText("One way traffic ends", "एकतरफ़ा रास्ता समाप्त")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Blue circular signs with white arrows indicate compulsory directions.",
                "नीले गोले में सफेद तीर अनिवार्य दिशा दर्शाते हैं; यहाँ केवल सीधे जाना अनिवार्य है।"
            ),
            signId = RoadSignId.COMPULSORY_STRAIGHT
        ),
        Question(
            id = 21,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this informatory sign indicate?", "यह सूचनात्मक चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Hospital nearby", "पास में अस्पताल"),
                LocalizedText("First Aid Post", "प्राथमिक उपचार केंद्र"),
                LocalizedText("Parking Lot", "पार्किंग स्थल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A blue rectangle with a white 'H' and bed/cross symbol denotes a Hospital nearby.",
                "नीले आयत में सफेद 'H' और क्रॉस अस्पताल की सूचना देता है।"
            ),
            signId = RoadSignId.HOSPITAL
        ),
        Question(
            id = 22,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this cautionary sign:", "इस चेतावनी चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("Right Hand Curve", "दायाँ मोड़"),
                LocalizedText("Left Hand Curve", "बायाँ मोड़"),
                LocalizedText("Hairpin Bend", "हेयरपिन मोड़")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "The arrow curving left inside a red triangle warns of a left-hand curve ahead.",
                "लाल त्रिकोण में बाईं ओर मुड़ता तीर आगे बायाँ मोड़ होने की चेतावनी देता है।"
            ),
            signId = RoadSignId.LEFT_HAND_CURVE
        ),
        Question(
            id = 23,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this sign tell drivers?", "यह चिन्ह चालकों को क्या बताता है?"),
            options = listOf(
                LocalizedText("School Ahead", "आगे स्कूल"),
                LocalizedText("Roundabout Ahead", "आगे गोलचक्कर"),
                LocalizedText("Slippery Road", "फिसलन भरी सड़क")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Slow down and drive carefully when approaching a school zone.",
                "स्कूल क्षेत्र के पास पहुँचने पर गति कम करें और सावधानी से चलें।"
            ),
            signId = RoadSignId.SCHOOL_AHEAD
        ),
        Question(
            id = 24,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this red circular sign with '50' mean?", "'50' लिखा हुआ यह लाल गोलाकार चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Minimum speed 50 km/h", "न्यूनतम गति 50 किमी/घंटा"),
                LocalizedText("Maximum speed limit 50 km/h", "अधिकतम गति सीमा 50 किमी/घंटा"),
                LocalizedText("Distance to next city is 50 km", "अगले शहर की दूरी 50 किमी")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Red circular signs displaying a number set the mandatory maximum speed limit in km/h.",
                "लाल गोले में लिखी संख्या किमी/घंटा में अधिकतम अनुमत गति सीमा दर्शाती है।"
            ),
            signId = RoadSignId.SPEED_LIMIT_50
        ),
        Question(
            id = 25,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this cautionary sign:", "इस चेतावनी चिन्ह की पहचान करें:"),
            options = listOf(
                LocalizedText("Speed Breaker / Hump ahead", "आगे स्पीड ब्रेकर"),
                LocalizedText("Narrow Bridge ahead", "आगे संकरा पुल"),
                LocalizedText("Men at Work", "आगे कार्य प्रगति पर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Slow down gently before reaching the speed hump.",
                "स्पीड ब्रेकर पर पहुँचने से पहले धीरे-धीरे गति कम करें।"
            ),
            signId = RoadSignId.SPEED_BREAKER
        ),
        Question(
            id = 26,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this sign prohibit?", "यह चिन्ह क्या वर्जित करता है?"),
            options = listOf(
                LocalizedText("Right turn prohibited", "दाएँ मुड़ना मना"),
                LocalizedText("U-turn prohibited", "यू-टर्न मना"),
                LocalizedText("Overtaking prohibited", "ओवरटेकिंग मना")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A U-turn arrow crossed with a red line means U-turns are strictly prohibited.",
                "लाल रेखा से कटा हुआ यू-टर्न तीर दर्शाता है कि यू-टर्न लेना मना है।"
            ),
            signId = RoadSignId.NO_U_TURN
        ),

        // --- SAFETY & CONDUCT ---
        Question(
            id = 27,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "Is it safe to use a handheld mobile phone while driving?",
                "क्या वाहन चलाते समय हाथ में मोबाइल फोन पकड़कर उपयोग करना सुरक्षित है?"
            ),
            options = listOf(
                LocalizedText("Yes, if driving slowly", "हाँ, यदि धीरे चल रहे हों"),
                LocalizedText("No, it causes distraction and is punishable by law", "नहीं, यह ध्यान भटकाता है और कानूनन दंडनीय है"),
                LocalizedText("Yes, on empty highways", "हाँ, खाली हाईवे पर")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Using a handheld phone while driving severely slows reaction time and attracts penalties under Sec. 184 MV Act.",
                "ड्राइविंग के दौरान मोबाइल फोन का उपयोग दुर्घटना का बड़ा कारण है और दंडनीय अपराध है।"
            )
        ),
        Question(
            id = 28,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What should you do when driving behind a vehicle in heavy rain or fog?",
                "तेज़ बारिश या कोहरे में किसी वाहन के पीछे चलते समय आपको क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Drive very close to see its tail lights", "उसकी टेल लाइट देखने के लिए बिल्कुल पास चलें"),
                LocalizedText("Increase following distance and use low-beam headlights", "सुरक्षित दूरी बढ़ाएँ और लो-बीम हेडलाइट चालू रखें"),
                LocalizedText("Switch on high beam continuously", "लगातार हाई बीम चालू रखें")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Wet roads increase stopping distance, and high beams reflect off fog/rain. Use low beams and leave extra space.",
                "गीली सड़क पर ब्रेक लगने में अधिक समय लगता है। लो-बीम का उपयोग करें और दूरी बढ़ाएँ।"
            )
        ),
        Question(
            id = 29,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "When descending a steep hill road, you should:",
                "खड़ी ढलान पर उतरते समय आपको क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Shift to neutral to save fuel", "ईंधन बचाने के लिए न्यूट्रल में रखें"),
                LocalizedText("Switch off the engine", "इंजन बंद कर दें"),
                LocalizedText("Use a lower gear for engine braking", "इंजन ब्रेकिंग के लिए निचले गियर का उपयोग करें")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Never coast in neutral downhill. A lower gear controls speed safely and prevents brakes from overheating.",
                "ढलान पर न्यूट्रल में न चलाएँ। निचले गियर का उपयोग करने से नियंत्रण बेहतर रहता है।"
            )
        ),
        Question(
            id = 30,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What is the safe minimum gap rule when following another vehicle in normal conditions?",
                "सामान्य स्थिति में आगे वाले वाहन से सुरक्षित दूरी रखने का नियम क्या है?"
            ),
            options = listOf(
                LocalizedText("Half a car length", "आधी कार की लंबाई"),
                LocalizedText("The 2–3 second rule", "2 से 3 सेकंड का नियम"),
                LocalizedText("Drive bumper to bumper", "बंपर से बंपर मिलाकर चलें")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Maintain at least a 2–3 second time gap (more in rain or fog) so you can stop safely if the lead vehicle brakes suddenly.",
                "कम से कम 2–3 सेकंड की दूरी रखें ताकि अचानक ब्रेक लगने पर आप सुरक्षित रुक सकें।"
            )
        ),
        Question(
            id = 31,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "Before opening a car door after parking along a road, you should:",
                "सड़क किनारे वाहन पार्क करने के बाद दरवाज़ा खोलने से पहले आपको:"
            ),
            options = listOf(
                LocalizedText("Open it quickly so traffic notices", "तेज़ी से खोल दें ताकि यातायात देख ले"),
                LocalizedText("Check mirrors and blind spots for cyclists or vehicles", "शीशे और ब्लाइंड स्पॉट देखकर साइकिल/वाहनों की जाँच करें"),
                LocalizedText("Sound the horn twice", "दो बार हॉर्न बजाएँ")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Always check mirrors and look over your shoulder before opening a door to avoid 'dooring' cyclists or riders.",
                "दरवाज़ा खोलने से पहले हमेशा पीछे से आने वाले दोपहिया या साइकिल सवारों को देख लें।"
            )
        ),
        Question(
            id = 32,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "Who must wear a seat belt in a passenger car fitted with seat belts?",
                "सीट बेल्ट लगी कार में किसे सीट बेल्ट पहनना अनिवार्य है?"
            ),
            options = listOf(
                LocalizedText("Only the driver", "केवल ड्राइवर"),
                LocalizedText("Driver and front passenger only", "केवल ड्राइवर और आगे बैठा यात्री"),
                LocalizedText("Driver and all passengers seated in seats with belts", "ड्राइवर और सीट बेल्ट वाली सीटों पर बैठे सभी यात्री")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Seat belts reduce fatal injuries significantly and are mandatory for both front and rear passengers where fitted.",
                "सीट बेल्ट आगे और पीछे दोनों सीटों के यात्रियों के लिए अनिवार्य और जीवनरक्षक है।"
            )
        ),
        Question(
            id = 33,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "If your vehicle breaks down on a highway at night, what should you do first?",
                "यदि रात में हाईवे पर आपका वाहन खराब हो जाए, तो सबसे पहले क्या करें?"
            ),
            options = listOf(
                LocalizedText("Move safely off the lane, turn on hazard lights, and place a warning triangle", "सुरक्षित किनारे लगाएँ, हैज़र्ड लाइट चालू करें और चेतावनी त्रिकोण रखें"),
                LocalizedText("Leave it in the fast lane and walk away", "तेज़ लेन में छोड़कर चले जाएँ"),
                LocalizedText("Turn off all lights to save battery", "बैटरी बचाने के लिए सारी लाइटें बंद कर दें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Visibility prevents secondary collisions. Always activate hazard lights and set a reflective warning triangle behind the vehicle.",
                "हैज़र्ड लाइट चालू कर रिफ्लेक्टिव त्रिकोण रखने से पीछे से आने वाले वाहन समय पर सावधान हो जाते हैं।"
            )
        ),
        Question(
            id = 34,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "When driving at night and an oncoming vehicle approaches with high beam lights, you should:",
                "रात में सामने से कोई वाहन हाई बीम के साथ आ रहा हो, तो आपको:"
            ),
            options = listOf(
                LocalizedText("Stare directly at its headlights", "सीधे उसकी हेडलाइट की ओर देखें"),
                LocalizedText("Dim your lights and look slightly toward the left edge of the road", "अपनी लाइट डिम करें और सड़क के बाएँ किनारे की ओर देखें"),
                LocalizedText("Flash continuously and speed up", "लगातार लाइट चमकाते हुए गति बढ़ाएँ")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Looking slightly to the left edge prevents temporary glare blindness while keeping your vehicle safely in its lane.",
                "बाएँ किनारे की ओर देखने से आँखें चौंधियाती नहीं हैं और आप अपनी लेन में सुरक्षित रहते हैं।"
            )
        ),

        // --- DOCUMENTS & LICENCE ---
        Question(
            id = 35,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "How long is a Learner's Licence valid in India?",
                "भारत में लर्नर लाइसेंस कितने समय के लिए वैध होता है?"
            ),
            options = listOf(
                LocalizedText("3 months", "3 महीने"),
                LocalizedText("6 months", "6 महीने"),
                LocalizedText("1 year", "1 वर्ष")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "A Learner's Licence is valid for 6 months from the date of issue. You can apply for a permanent DL after 30 days.",
                "लर्नर लाइसेंस जारी होने की तारीख से 6 महीने तक वैध होता है। 30 दिनों के बाद स्थायी DL के लिए आवेदन किया जा सकता है।"
            )
        ),
        Question(
            id = 36,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What is the minimum age to obtain a driving licence for a gearless motorcycle up to 50cc?",
                "50cc तक की बिना गियर वाली मोटरसाइकिल के लाइसेंस के लिए न्यूनतम आयु क्या है?"
            ),
            options = listOf(
                LocalizedText("16 years (with guardian consent)", "16 वर्ष (अभिभावक की सहमति से)"),
                LocalizedText("18 years", "18 वर्ष"),
                LocalizedText("20 years", "20 वर्ष")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "At age 16, one may apply for an MCWOG (50cc max) licence with written consent from a parent/guardian.",
                "अभिभावक की लिखित सहमति से 16 वर्ष की आयु में 50cc तक बिना गियर वाहन का लाइसेंस मिल सकता है।"
            )
        ),
        Question(
            id = 37,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What is the minimum age to obtain a driving licence for a private car (LMV)?",
                "निजी कार (LMV) का ड्राइविंग लाइसेंस प्राप्त करने के लिए न्यूनतम आयु क्या है?"
            ),
            options = listOf(
                LocalizedText("16 years", "16 वर्ष"),
                LocalizedText("18 years", "18 वर्ष"),
                LocalizedText("21 years", "21 वर्ष")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "You must be at least 18 years old for a private Light Motor Vehicle (LMV) or geared motorcycle licence.",
                "निजी कार या गियर वाले दोपहिया वाहन के लाइसेंस के लिए न्यूनतम आयु 18 वर्ष है।"
            )
        ),
        Question(
            id = 38,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "Which documents must a driver carry (physically or digitally via DigiLocker/mParivahan)?",
                "वाहन चालक के पास कौन-से दस्तावेज़ (भौतिक या डिजिलॉकर/mParivahan में) होने आवश्यक हैं?"
            ),
            options = listOf(
                LocalizedText("Driving Licence only", "केवल ड्राइविंग लाइसेंस"),
                LocalizedText("DL, RC, Insurance certificate, and valid PUC", "DL, RC, बीमा प्रमाण पत्र और वैध PUC"),
                LocalizedText("Passport and Aadhaar card", "पासपोर्ट और आधार कार्ड")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Under CMVR, valid DL, RC, Insurance, and PUC certificates (digital via DigiLocker/mParivahan accepted) are required.",
                "नियमों के अनुसार DL, RC, बीमा और PUC प्रमाण पत्र (डिजिलॉकर/mParivahan में भी मान्य) आवश्यक हैं।"
            )
        ),
        Question(
            id = 39,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What must a Learner's Licence holder display on the vehicle?",
                "लर्नर लाइसेंस धारक को वाहन पर क्या प्रदर्शित करना अनिवार्य है?"
            ),
            options = listOf(
                LocalizedText("A red letter 'L' on a white background in front and rear", "आगे और पीछे सफेद पृष्ठभूमि पर लाल रंग का 'L'"),
                LocalizedText("A green sticker on the windshield", "विंडशील्ड पर हरा स्टिकर"),
                LocalizedText("No display is required", "किसी चिन्ह की आवश्यकता नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Displaying 'L' plates alerts other road users that the driver is learning and may need extra space.",
                "'L' प्लेट अन्य चालकों को सावधान करती है कि वाहन एक सीखने वाला चालक चला रहा है।"
            )
        ),
        Question(
            id = 40,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "A Pollution Under Control (PUC) certificate becomes mandatory for a new private vehicle after:",
                "एक नए निजी वाहन के लिए PUC प्रमाण पत्र कितने समय बाद अनिवार्य होता है?"
            ),
            options = listOf(
                LocalizedText("3 months from registration", "पंजीकरण के 3 महीने बाद"),
                LocalizedText("1 year from registration", "पंजीकरण के 1 वर्ष बाद"),
                LocalizedText("5 years from registration", "पंजीकरण के 5 वर्ष बाद")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "New vehicles are exempt for the first year; thereafter a valid PUC certificate must be renewed periodically.",
                "नए वाहन पहले वर्ष के लिए छूट प्राप्त होते हैं; उसके बाद वैध PUC आवश्यक है।"
            )
        ),

        // --- PENALTIES & LAWS ---
        Question(
            id = 41,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What is the maximum legal blood alcohol content (BAC) limit for driving in India?",
                "भारत में वाहन चलाने के लिए रक्त में अल्कोहल की अधिकतम कानूनी सीमा क्या है?"
            ),
            options = listOf(
                LocalizedText("30 mg per 100 ml of blood", "प्रति 100 मि.ली. रक्त में 30 मि.ग्रा."),
                LocalizedText("50 mg per 100 ml of blood", "प्रति 100 मि.ली. रक्त में 50 मि.ग्रा."),
                LocalizedText("80 mg per 100 ml of blood", "प्रति 100 मि.ली. रक्त में 80 मि.ग्रा.")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under Section 185 of the Motor Vehicles Act, driving with BAC over 30 mg/100 ml is a punishable offence.",
                "मोटर वाहन अधिनियम की धारा 185 के तहत 30 मि.ग्रा./100 मि.ली. से अधिक अल्कोहल दंडनीय है।"
            )
        ),
        Question(
            id = 42,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What is the fine for riding a two-wheeler without a helmet under the amended MV Act?",
                "संशोधित मोटर वाहन अधिनियम के तहत बिना हेलमेट दोपहिया चलाने पर क्या जुर्माना है?"
            ),
            options = listOf(
                LocalizedText("₹100", "₹100"),
                LocalizedText("₹500", "₹500"),
                LocalizedText("₹1,000 and 3-month licence disqualification", "₹1,000 और 3 माह का लाइसेंस निलंबन")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Section 194D imposes a ₹1,000 fine and up to 3 months disqualification of the driving licence.",
                "धारा 194D के अनुसार ₹1,000 जुर्माना और 3 माह तक लाइसेंस निलंबित हो सकता है।"
            )
        ),
        Question(
            id = 43,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What is the penalty for failing to give way to an emergency vehicle like an ambulance?",
                "एम्बुलेंस जैसे आपातकालीन वाहन को रास्ता न देने पर क्या जुर्माना है?"
            ),
            options = listOf(
                LocalizedText("₹500", "₹500"),
                LocalizedText("₹2,000", "₹2,000"),
                LocalizedText("₹10,000 and/or imprisonment up to 6 months", "₹10,000 और/या 6 माह तक की सजा")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Under Section 194E, blocking emergency vehicles carries a heavy fine of ₹10,000 and/or up to 6 months jail.",
                "धारा 194E के तहत आपातकालीन वाहन का रास्ता रोकने पर ₹10,000 जुर्माना और/या 6 माह की सजा हो सकती है।"
            )
        ),
        Question(
            id = 44,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "What is the fine for driving without a valid driving licence under Section 181?",
                "धारा 181 के तहत बिना वैध ड्राइविंग लाइसेंस वाहन चलाने पर कितना जुर्माना है?"
            ),
            options = listOf(
                LocalizedText("₹500", "₹500"),
                LocalizedText("₹5,000", "₹5,000"),
                LocalizedText("₹1,000", "₹1,000")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Driving without a valid licence for that class of vehicle attracts a ₹5,000 fine under the amended MV Act.",
                "बिना वैध लाइसेंस वाहन चलाने पर ₹5,000 का जुर्माना है।"
            )
        ),
        Question(
            id = 45,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "In the event of a road accident, what is a driver's first legal and moral duty?",
                "सड़क दुर्घटना होने पर वाहन चालक का पहला कानूनी और नैतिक कर्तव्य क्या है?"
            ),
            options = listOf(
                LocalizedText("Leave the spot immediately", "तुरंत घटनास्थल से भाग जाएँ"),
                LocalizedText("Secure medical aid for the injured and inform the nearest police station", "घायलों को चिकित्सा सहायता दिलाएँ और नज़दीकी पुलिस को सूचित करें"),
                LocalizedText("Move the vehicle away before anyone sees", "किसी के देखने से पहले वाहन हटा दें")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Section 134 mandates securing immediate medical assistance for injured persons and reporting the incident to police within 24 hours.",
                "धारा 134 के अनुसार घायलों को तुरंत चिकित्सा सहायता दिलाना और पुलिस को सूचित करना अनिवार्य है।"
            )
        )
    )

    val allQuestions: List<Question> =
        coreQuestions +
            QuestionBankPart2.questions +
            QuestionBankPart3.questions +
            QuestionBankPart4.questions +
            QuestionBankPart5.questions +
            QuestionBankPart6.questions
}
