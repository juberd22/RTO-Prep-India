package org.rtolibre.app.data

/**
 * Part 3: 60 additional verified bilingual (English & Hindi) questions covering
 * IRC:67 road signs, verified Motor Vehicles (Amendment) Act 2019 penalties,
 * hill driving, expressway rules, vehicle lighting, and CMVR safety norms.
 */
internal object QuestionBankPart3 {
    val questions: List<Question> = listOf(
        // --- NEW IRC:67 MANDATORY & CAUTIONARY & INFORMATORY SIGNS (30) ---
        Question(
            id = 121,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue circular sign require?", "यह नीला गोलाकार चिन्ह क्या अनिवार्य करता है?"),
            options = listOf(
                LocalizedText("Compulsory Turn Right", "दाएँ मुड़ना अनिवार्य"),
                LocalizedText("Right Turn Prohibited", "दाएँ मुड़ना मना"),
                LocalizedText("Right Hand Curve", "दायाँ मोड़")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A white right-turn arrow inside a solid blue circle mandates turning right at the junction.",
                "नीले गोले में सफेद दायाँ तीर आगे दाएँ मुड़ना अनिवार्य करता है।"
            ),
            signId = RoadSignId.COMPULSORY_RIGHT
        ),
        Question(
            id = 122,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this sign instruct drivers to do?", "यह चिन्ह चालकों को क्या निर्देश देता है?"),
            options = listOf(
                LocalizedText("Compulsory Keep Left", "बाएँ रहना अनिवार्य"),
                LocalizedText("Turn Left Prohibited", "बाएँ मुड़ना मना"),
                LocalizedText("One Way Ends", "एकतरफ़ा रास्ता समाप्त")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A downward-left arrow on a blue circle instructs traffic to keep to the left of a divider or island.",
                "नीले गोले में नीचे-बाएँ तीर डिवाइडर या आइलैंड के बाईं ओर चलने का निर्देश देता है।"
            ),
            signId = RoadSignId.COMPULSORY_KEEP_LEFT
        ),
        Question(
            id = 123,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this downward-right blue arrow sign mean?", "नीले गोले में नीचे-दाएँ तीर वाले इस चिन्ह का अर्थ है:"),
            options = listOf(
                LocalizedText("Compulsory Keep Right", "दाएँ रहना अनिवार्य"),
                LocalizedText("No Right Turn", "दाएँ मुड़ना मना"),
                LocalizedText("Side Road Right", "दाईं ओर सहायक सड़क")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Pass to the right side of the obstruction, bollard, or traffic island ahead.",
                "आगे अवरोध या आइलैंड के दाईं ओर से निकलना अनिवार्य है।"
            ),
            signId = RoadSignId.COMPULSORY_KEEP_RIGHT
        ),
        Question(
            id = 124,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this mandatory direction sign:", "इस अनिवार्य दिशा चिन्ह की पहचान करें:"),
            options = listOf(
                LocalizedText("Compulsory Ahead or Left", "सीधे या बाएँ जाना अनिवार्य"),
                LocalizedText("Compulsory Ahead or Right", "सीधे या दाएँ जाना अनिवार्य"),
                LocalizedText("One Way Only", "केवल एकतरफ़ा")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Traffic may only go straight or turn left; turning right is prohibited.",
                "केवल सीधे जाने या बाएँ मुड़ने की अनुमति है; दाएँ मुड़ना वर्जित है।"
            ),
            signId = RoadSignId.COMPULSORY_AHEAD_OR_LEFT
        ),
        Question(
            id = 125,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this blue direction sign:", "इस नीले दिशा चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("Compulsory Ahead or Right", "सीधे या दाएँ जाना अनिवार्य"),
                LocalizedText("Compulsory Ahead or Left", "सीधे या बाएँ जाना अनिवार्य"),
                LocalizedText("Parking Ahead", "आगे पार्किंग")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Traffic may go straight or turn right only; turning left is not permitted.",
                "केवल सीधे आगे बढ़ने या दाएँ मुड़ने की अनुमति है।"
            ),
            signId = RoadSignId.COMPULSORY_AHEAD_OR_RIGHT
        ),
        Question(
            id = 126,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this white circular sign with a black diagonal band mean?", "काली तिरछी पट्टी वाले इस सफेद गोलाकार चिन्ह का अर्थ है:"),
            options = listOf(
                LocalizedText("Restriction Ends", "प्रतिबंध समाप्त"),
                LocalizedText("No Stopping", "रुकना मना"),
                LocalizedText("Road Closed", "सड़क बंद")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under IRC:67, this sign marks the end of previously posted speed or overtaking restrictions.",
                "IRC:67 के अनुसार यह चिन्ह पहले लगाए गए गति या ओवरटेकिंग प्रतिबंध की समाप्ति दर्शाता है।"
            ),
            signId = RoadSignId.RESTRICTION_ENDS
        ),
        Question(
            id = 127,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this mandatory sign mean?", "इस अनिवार्य चिन्ह का क्या अर्थ है?"),
            options = listOf(
                LocalizedText("Pedestrians Prohibited", "पैदल यात्री वर्जित"),
                LocalizedText("Pedestrian Crossing Ahead", "आगे पैदल यात्री क्रॉसिंग"),
                LocalizedText("School Ahead", "आगे स्कूल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A walking figure crossed out inside a red circle prohibits pedestrians on that road.",
                "लाल गोले में कटी हुई पैदल यात्री आकृति दर्शाती है कि पैदल चलना वर्जित है।"
            ),
            signId = RoadSignId.PEDESTRIANS_PROHIBITED
        ),
        Question(
            id = 128,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this speed limit sign indicate?", "यह गति सीमा चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Maximum speed 30 km/h", "अधिकतम गति 30 किमी/घंटा"),
                LocalizedText("Minimum speed 30 km/h", "न्यूनतम गति 30 किमी/घंटा"),
                LocalizedText("Distance 30 km", "दूरी 30 किमी")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Do not exceed 30 km/h; commonly posted in crowded, school, or hospital areas.",
                "30 किमी/घंटा से अधिक गति से न चलें।"
            ),
            signId = RoadSignId.SPEED_LIMIT_30
        ),
        Question(
            id = 129,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this red circle showing '60' mean?", "'60' लिखे इस लाल गोलाकार चिन्ह का क्या अर्थ है?"),
            options = listOf(
                LocalizedText("Maximum speed limit 60 km/h", "अधिकतम गति सीमा 60 किमी/घंटा"),
                LocalizedText("Minimum speed limit 60 km/h", "न्यूनतम गति सीमा 60 किमी/घंटा"),
                LocalizedText("National Highway 60", "राष्ट्रीय राजमार्ग 60")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Red-bordered circular number signs legally cap maximum speed in km/h.",
                "लाल गोले में लिखी संख्या अधिकतम अनुमत गति सीमा दर्शाती है।"
            ),
            signId = RoadSignId.SPEED_LIMIT_60
        ),
        Question(
            id = 130,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this warning sign often found on hill roads:", "पहाड़ी रास्तों पर दिखने वाले इस चेतावनी चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("Left Hairpin Bend", "बायाँ हेयरपिन मोड़"),
                LocalizedText("U-Turn Prohibited", "यू-टर्न मना"),
                LocalizedText("Roundabout Ahead", "आगे गोलचक्कर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Slow down sharply and shift to a lower gear before entering a hairpin bend.",
                "तीव्र हेयरपिन मोड़ पर पहले ही गति कम कर निचला गियर लगाएँ।"
            ),
            signId = RoadSignId.LEFT_HAIRPIN_BEND
        ),
        Question(
            id = 131,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this sharp hill-bend warning sign:", "इस तीव्र पहाड़ी मोड़ चेतावनी चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("Right Hairpin Bend", "दायाँ हेयरपिन मोड़"),
                LocalizedText("Left Hairpin Bend", "बायाँ हेयरपिन मोड़"),
                LocalizedText("Right Hand Curve", "दायाँ मोड़")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A tight right-hand hairpin bend lies ahead; keep left and sound horn if blind.",
                "आगे दाईं ओर तीव्र हेयरपिन मोड़ है; बाईं ओर रहें और धीरे चलें।"
            ),
            signId = RoadSignId.RIGHT_HAIRPIN_BEND
        ),
        Question(
            id = 132,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this zig-zag warning triangle indicate?", "यह ज़िग-ज़ैग चेतावनी त्रिकोण क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Left Reverse Bend (S-curve)", "बायाँ उल्टा मोड़ (S-मोड़)"),
                LocalizedText("Slippery Road", "फिसलन भरी सड़क"),
                LocalizedText("Speed Breaker", "स्पीड ब्रेकर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Two consecutive opposite bends lie ahead starting to the left; avoid overtaking.",
                "आगे बाईं ओर से शुरू होने वाले लगातार दो विपरीत मोड़ हैं; ओवरटेक न करें।"
            ),
            signId = RoadSignId.LEFT_REVERSE_BEND
        ),
        Question(
            id = 133,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this reverse-bend sign warn of?", "यह उल्टा-मोड़ चिन्ह किसकी चेतावनी देता है?"),
            options = listOf(
                LocalizedText("Right Reverse Bend (S-curve)", "दायाँ उल्टा मोड़ (S-मोड़)"),
                LocalizedText("Narrow Bridge", "संकरा पुल"),
                LocalizedText("Steep Ascent", "खड़ी चढ़ाई")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "The road curves right and then quickly left; reduce speed before the first bend.",
                "आगे सड़क पहले दाएँ और फिर बाएँ मुड़ती है।"
            ),
            signId = RoadSignId.RIGHT_REVERSE_BEND
        ),
        Question(
            id = 134,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this gradient warning sign:", "इस ढलान/चढ़ाई चेतावनी चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("Steep Ascent", "खड़ी चढ़ाई"),
                LocalizedText("Steep Descent", "खड़ी ढलान"),
                LocalizedText("Road Widens", "आगे चौड़ी सड़क")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A slope rising from left to right warns of a steep uphill climb; engage a lower gear.",
                "बाएँ से दाएँ ऊपर उठती ढलान आगे खड़ी चढ़ाई को दर्शाती है।"
            ),
            signId = RoadSignId.STEEP_ASCENT
        ),
        Question(
            id = 135,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this downward-sloping warning sign mean?", "नीचे की ओर झुकती ढलान वाले इस चिन्ह का अर्थ है:"),
            options = listOf(
                LocalizedText("Steep Descent", "खड़ी ढलान"),
                LocalizedText("Steep Ascent", "खड़ी चढ़ाई"),
                LocalizedText("Speed Breaker", "स्पीड ब्रेकर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Use a lower gear for engine braking on steep descents; never coast in neutral.",
                "खड़ी ढलान पर निचला गियर उपयोग करें और कभी न्यूट्रल में न चलाएँ।"
            ),
            signId = RoadSignId.STEEP_DESCENT
        ),
        Question(
            id = 136,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this warning sign show?", "यह चेतावनी चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Road Widens Ahead", "आगे चौड़ी सड़क"),
                LocalizedText("Narrow Road Ahead", "आगे संकरी सड़क"),
                LocalizedText("Narrow Bridge Ahead", "आगे संकरा पुल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Lines diverging outward indicate the road becomes wider ahead.",
                "बाहर की ओर खुलती रेखाएँ आगे सड़क चौड़ी होने का संकेत देती हैं।"
            ),
            signId = RoadSignId.ROAD_WIDENS
        ),
        Question(
            id = 137,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this cautionary triangle:", "इस चेतावनी त्रिकोण को पहचानें:"),
            options = listOf(
                LocalizedText("Narrow Bridge Ahead", "आगे संकरा पुल"),
                LocalizedText("Cross Road Ahead", "आगे चौराहा"),
                LocalizedText("Y-Intersection", "Y-चौराहा")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A narrow bridge lies ahead; slow down and yield if another vehicle is already crossing.",
                "आगे संकरा पुल है; सामने से वाहन आ रहा हो तो प्रतीक्षा करें।"
            ),
            signId = RoadSignId.NARROW_BRIDGE
        ),
        Question(
            id = 138,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this '+' symbol inside a red triangle warn of?", "लाल त्रिकोण में बने इस '+' चिन्ह का क्या अर्थ है?"),
            options = listOf(
                LocalizedText("Cross Road / Intersection Ahead", "आगे चौराहा"),
                LocalizedText("Hospital Ahead", "आगे अस्पताल"),
                LocalizedText("First Aid Post", "प्राथमिक उपचार केंद्र")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Be alert for crossing traffic from both left and right at the upcoming intersection.",
                "आगे चौराहा है; दोनों ओर से आने वाले वाहनों से सावधान रहें।"
            ),
            signId = RoadSignId.CROSS_ROAD
        ),
        Question(
            id = 139,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this junction warning sign:", "इस जंक्शन चेतावनी चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("T-Intersection Ahead", "आगे T-चौराहा"),
                LocalizedText("Cross Road Ahead", "आगे चौराहा"),
                LocalizedText("No Through Road", "बंद रास्ता")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Your road ends ahead at a T-junction; slow down and turn either left or right.",
                "आगे सड़क T-जंक्शन पर समाप्त होती है; बाएँ या दाएँ मुड़ें।"
            ),
            signId = RoadSignId.T_INTERSECTION
        ),
        Question(
            id = 140,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this forked triangle warn drivers about?", "यह विभाजित त्रिकोण चालकों को किसकी चेतावनी देता है?"),
            options = listOf(
                LocalizedText("Y-Intersection Ahead", "आगे Y-चौराहा"),
                LocalizedText("T-Intersection Ahead", "आगे T-चौराहा"),
                LocalizedText("Narrow Road Ahead", "आगे संकरी सड़क")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "The roadway splits into two branches ahead; choose your lane early.",
                "आगे सड़क दो दिशाओं में बँटती है; पहले ही सही लेन चुनें।"
            ),
            signId = RoadSignId.Y_INTERSECTION
        ),
        Question(
            id = 141,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this side-road warning sign:", "इस सहायक सड़क चेतावनी चिन्ह को पहचानें:"),
            options = listOf(
                LocalizedText("Side Road Left", "बाईं ओर सहायक सड़क"),
                LocalizedText("Side Road Right", "दाईं ओर सहायक सड़क"),
                LocalizedText("No Left Turn", "बाएँ मुड़ना मना")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Traffic may join or exit from a connecting road on your left.",
                "बाईं ओर से एक सहायक सड़क मुख्य सड़क से जुड़ती है।"
            ),
            signId = RoadSignId.SIDE_ROAD_LEFT
        ),
        Question(
            id = 142,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this warning sign indicate?", "यह चेतावनी चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Side Road Right", "दाईं ओर सहायक सड़क"),
                LocalizedText("Side Road Left", "बाईं ओर सहायक सड़क"),
                LocalizedText("Compulsory Turn Right", "दाएँ मुड़ना अनिवार्य")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A side road meets the main carriageway from the right; watch for turning vehicles.",
                "दाईं ओर से एक सहायक सड़क मुख्य सड़क से मिलती है।"
            ),
            signId = RoadSignId.SIDE_ROAD_RIGHT
        ),
        Question(
            id = 143,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this cautionary sign with three coloured lights mean?", "तीन रंगीन बत्तियों वाला यह चेतावनी चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Traffic Signals Ahead", "आगे ट्रैफिक सिग्नल"),
                LocalizedText("Railway Crossing", "रेलवे क्रॉसिंग"),
                LocalizedText("Road Closed", "सड़क बंद")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Traffic lights are located ahead; ease off speed and be ready to stop.",
                "आगे ट्रैफिक लाइट सिग्नल है; रुकने के लिए तैयार रहें।"
            ),
            signId = RoadSignId.TRAFFIC_SIGNALS_AHEAD
        ),
        Question(
            id = 144,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What mountain hazard does this warning sign indicate?", "यह चेतावनी चिन्ह पहाड़ी क्षेत्र के किस खतरे को दर्शाता है?"),
            options = listOf(
                LocalizedText("Falling Rocks", "पत्थर गिरने का खतरा"),
                LocalizedText("Slippery Road", "फिसलन भरी सड़क"),
                LocalizedText("Men at Work", "कार्य प्रगति पर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Watch for loose stones or landslide debris on the roadway ahead.",
                "आगे सड़क पर गिरते पत्थरों या मलबे से सावधान रहें।"
            ),
            signId = RoadSignId.FALLING_ROCKS
        ),
        Question(
            id = 145,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("Identify this cautionary animal sign:", "इस पशु चेतावनी चिन्ह की पहचान करें:"),
            options = listOf(
                LocalizedText("Cattle Crossing", "मवेशी पार करने का क्षेत्र"),
                LocalizedText("Pedestrian Crossing", "पैदल यात्री क्रॉसिंग"),
                LocalizedText("School Ahead", "आगे स्कूल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Slow down as domestic or stray animals may unexpectedly cross the road.",
                "आगे सड़क पर मवेशी आ सकते हैं; धीमे और सावधानी से चलें।"
            ),
            signId = RoadSignId.CATTLE_CROSSING
        ),
        Question(
            id = 146,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue sign with a red bar on top indicate?", "ऊपर लाल पट्टी वाला यह नीला चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("No Through Road (Dead End)", "बंद रास्ता (आगे निकास नहीं)"),
                LocalizedText("No Entry", "प्रवेश निषेध"),
                LocalizedText("T-Intersection", "T-चौराहा")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "This road has no exit for through traffic; you will have to turn back.",
                "इस सड़क पर आगे निकलने का कोई रास्ता नहीं है।"
            ),
            signId = RoadSignId.NO_THROUGH_ROAD
        ),
        Question(
            id = 147,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What roadside facility does this informatory sign indicate?", "यह सूचनात्मक चिन्ह किस सुविधा की जानकारी देता है?"),
            options = listOf(
                LocalizedText("Eating Place / Restaurant", "भोजन स्थल / रेस्टोरेंट"),
                LocalizedText("Petrol Pump", "पेट्रोल पंप"),
                LocalizedText("Resting Place", "विश्राम स्थल")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A fork and spoon symbol indicates dining/restaurant facilities nearby.",
                "काँटा और चम्मच का चिन्ह पास में भोजन स्थल को दर्शाता है।"
            ),
            signId = RoadSignId.EATING_PLACE
        ),
        Question(
            id = 148,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does the cup-and-saucer informatory sign stand for?", "कप और प्लेट वाला यह सूचनात्मक चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Light Refreshment", "अल्पाहार स्थल"),
                LocalizedText("Hospital", "अस्पताल"),
                LocalizedText("Parking", "पार्किंग")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Indicates tea, coffee, or snacks available nearby.",
                "पास में चाय, कॉफी या हल्के नाश्ते की सुविधा उपलब्ध है।"
            ),
            signId = RoadSignId.LIGHT_REFRESHMENT
        ),
        Question(
            id = 149,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue sign showing a bed indicate?", "बिस्तर दर्शाने वाला यह नीला चिन्ह क्या बताता है?"),
            options = listOf(
                LocalizedText("Resting Place", "विश्राम स्थल"),
                LocalizedText("Hospital", "अस्पताल"),
                LocalizedText("First Aid Post", "प्राथमिक उपचार केंद्र")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Unlike Hospital (which has a red cross/H), a plain bed icon indicates a resting or lodging place.",
                "बिस्तर का चिन्ह विश्राम या ठहरने की सुविधा को दर्शाता है।"
            ),
            signId = RoadSignId.RESTING_PLACE
        ),
        Question(
            id = 150,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this informatory sign mean?", "इस सूचनात्मक चिन्ह का क्या अर्थ है?"),
            options = listOf(
                LocalizedText("Scooter / Motorcycle Parking", "दोपहिया वाहन पार्किंग"),
                LocalizedText("Cycle Parking", "साइकिल पार्किंग"),
                LocalizedText("General Car Parking", "सामान्य कार पार्किंग")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Parking area designated specifically for two-wheeler scooters and motorcycles.",
                "यह स्थान केवल स्कूटर व मोटरसाइकिल पार्किंग के लिए निर्धारित है।"
            ),
            signId = RoadSignId.PARKING_SCOOTER
        ),

        // --- VERIFIED MV ACT 2019 PENALTIES & LEGAL RULES (12) ---
        Question(
            id = 151,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Under Section 196 of the MV Act 2019, what is the fine for driving an uninsured vehicle (first offence)?",
                "MV अधिनियम 2019 की धारा 196 के अनुसार बिना बीमा वाहन चलाने पर प्रथम अपराध का जुर्माना क्या है?"
            ),
            options = listOf(
                LocalizedText("₹2,000 and/or up to 3 months jail", "₹2,000 और/या 3 माह तक सजा"),
                LocalizedText("₹500 only", "केवल ₹500"),
                LocalizedText("₹10,000 flat", "सीधे ₹10,000")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Section 196 prescribes ₹2,000 and/or up to 3 months imprisonment for the first offence, and ₹4,000 for repeat offences.",
                "धारा 196 में प्रथम अपराध पर ₹2,000 व/या 3 माह की सजा और दोबारा अपराध पर ₹4,000 जुर्माना है।"
            )
        ),
        Question(
            id = 152,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Under Section 185, what is the penalty for a SECOND drunk driving offence?",
                "धारा 185 के तहत दूसरी बार नशे में वाहन चलाने पर क्या दंड है?"
            ),
            options = listOf(
                LocalizedText("₹15,000 fine and/or up to 2 years imprisonment", "₹15,000 जुर्माना और/या 2 वर्ष तक की सजा"),
                LocalizedText("₹5,000 fine only", "केवल ₹5,000 जुर्माना"),
                LocalizedText("₹1,000 fine only", "केवल ₹1,000 जुर्माना")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "First offence carries ₹10,000 and/or 6 months jail; a repeat offence carries ₹15,000 and/or up to 2 years jail.",
                "प्रथम अपराध पर ₹10,000/6 माह सजा और दोबारा पर ₹15,000 व/या 2 वर्ष तक सजा है।"
            )
        ),
        Question(
            id = 153,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Under Section 194B, what is the fine for driving or riding without a seat belt?",
                "धारा 194B के तहत बिना सीट बेल्ट वाहन चलाने या यात्रा करने पर कितना जुर्माना है?"
            ),
            options = listOf(
                LocalizedText("₹1,000", "₹1,000"),
                LocalizedText("₹100", "₹100"),
                LocalizedText("₹5,000", "₹5,000")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Section 194B imposes a ₹1,000 fine for not wearing safety belts or child restraint systems where required.",
                "धारा 194B के अंतर्गत सीट बेल्ट न लगाने पर ₹1,000 जुर्माना है।"
            )
        ),
        Question(
            id = 154,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Under Section 183, what is the fine range for over-speeding in a Light Motor Vehicle (car)?",
                "धारा 183 के तहत हल्के मोटर वाहन (कार) में तेज़ गति (ओवर-स्पीडिंग) पर जुर्माना क्या है?"
            ),
            options = listOf(
                LocalizedText("₹1,000 to ₹2,000", "₹1,000 से ₹2,000"),
                LocalizedText("₹100 to ₹300", "₹100 से ₹300"),
                LocalizedText("₹10,000 fixed", "निश्चित ₹10,000")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "LMV over-speeding attracts ₹1,000–₹2,000, while medium/heavy passenger vehicles face ₹2,000–₹4,000.",
                "हल्के वाहनों (LMV) पर ₹1,000–₹2,000 और भारी यात्री वाहनों पर ₹2,000–₹4,000 जुर्माना है।"
            )
        ),
        Question(
            id = 155,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Under Section 190(2), violating air or noise pollution standards attracts a fine of:",
                "धारा 190(2) के तहत वायु या ध्वनि प्रदूषण मानकों के उल्लंघन पर कितना जुर्माना है?"
            ),
            options = listOf(
                LocalizedText("₹10,000", "₹10,000"),
                LocalizedText("₹500", "₹500"),
                LocalizedText("₹250", "₹250")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Violating emission/noise standards or lacking a valid PUC certificate can attract up to ₹10,000 under Sec. 190(2).",
                "प्रदूषण मानकों के उल्लंघन या PUC न होने पर धारा 190(2) में ₹10,000 तक जुर्माना है।"
            )
        ),
        Question(
            id = 156,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Under Section 194F, needlessly sounding the horn in a silent zone attracts a first-offence fine of:",
                "धारा 194F के तहत शांत क्षेत्र में अनावश्यक हॉर्न बजाने पर प्रथम अपराध का जुर्माना क्या है?"
            ),
            options = listOf(
                LocalizedText("₹1,000 (₹2,000 for repeat offence)", "₹1,000 (दोबारा ₹2,000)"),
                LocalizedText("₹100 only", "केवल ₹100"),
                LocalizedText("₹5,000", "₹5,000")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Section 194F specifically penalizes needless honking and violation of silent zones.",
                "धारा 194F शांत क्षेत्रों के उल्लंघन और अनावश्यक हॉर्न बजाने पर ₹1,000 जुर्माना लगाती है।"
            )
        ),
        Question(
            id = 157,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Under Section 192, what is the penalty for a REPEAT offence of driving an unregistered vehicle?",
                "धारा 192 के तहत बिना पंजीकरण वाहन चलाने का अपराध दोहराने पर कितना जुर्माना हो सकता है?"
            ),
            options = listOf(
                LocalizedText("Up to ₹10,000", "₹10,000 तक"),
                LocalizedText("₹500", "₹500"),
                LocalizedText("₹1,000", "₹1,000")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "First offence attracts ₹2,000–₹5,000, and subsequent offences carry up to ₹10,000 fine.",
                "प्रथम अपराध पर ₹2,000–₹5,000 और दोबारा पर ₹10,000 तक जुर्माना है।"
            )
        ),
        Question(
            id = 158,
            category = QuestionCategory.PENALTIES,
            text = LocalizedText(
                "Under Section 184, jumping a red light or using a handheld phone is treated as:",
                "धारा 184 के अंतर्गत लाल बत्ती तोड़ना या मोबाइल फोन का उपयोग क्या माना जाता है?"
            ),
            options = listOf(
                LocalizedText("Dangerous driving (fine up to ₹5,000 for first offence)", "खतरनाक ड्राइविंग (प्रथम अपराध पर ₹5,000 तक जुर्माना)"),
                LocalizedText("Minor parking violation", "सामान्य पार्किंग उल्लंघन"),
                LocalizedText("Not an offence if no accident occurs", "दुर्घटना न हो तो अपराध नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Amended Sec. 184 explicitly covers red-light jumping, wrong-side driving, and handheld mobile use.",
                "संशोधित धारा 184 में लाल बत्ती तोड़ना, गलत दिशा और मोबाइल उपयोग खतरनाक ड्राइविंग हैं।"
            )
        ),
        Question(
            id = 159,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What does 'HSRP' stand for in Indian vehicle registration?",
                "भारतीय वाहन पंजीकरण में 'HSRP' का पूरा नाम क्या है?"
            ),
            options = listOf(
                LocalizedText("High Security Registration Plate", "हाई सिक्योरिटी रजिस्ट्रेशन प्लेट"),
                LocalizedText("Highway Speed Regulation Permit", "हाईवे स्पीड रेगुलेशन परमिट"),
                LocalizedText("Heavy Service Road Pass", "हेवी सर्विस रोड पास")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "HSRPs are tamper-proof aluminium plates with a laser-etched unique code and hologram sticker.",
                "HSRP छेड़छाड़-रोधी एल्युमिनियम प्लेट है जिसमें यूनिक लेज़र कोड और होलोग्राम होता है।"
            )
        ),
        Question(
            id = 160,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What does the 'BH' series number plate stand for in India?",
                "भारत में 'BH' सीरीज़ नंबर प्लेट का क्या अर्थ है?"
            ),
            options = listOf(
                LocalizedText("Bharat Series (pan-India transferable registration)", "भारत सीरीज़ (पूरे देश में मान्य पंजीकरण)"),
                LocalizedText("Bihar Highway", "बिहार हाईवे"),
                LocalizedText("Battery Hybrid", "बैटरी हाइब्रिड")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Introduced by MoRTH for eligible owners relocating frequently across states without re-registering.",
                "BH सीरीज़ राज्य बदलने पर बार-बार पुनः पंजीकरण की आवश्यकता समाप्त करती है।"
            )
        ),

        // --- MORE PRACTICAL DRIVING, SAFETY & RULES (20) ---
        Question(
            id = 161,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When ascending a narrow hill road, which vehicle generally has the right of way?",
                "संकरी पहाड़ी सड़क पर सामान्यतः किस वाहन को पहले रास्ता मिलना चाहिए?"
            ),
            options = listOf(
                LocalizedText("The vehicle going uphill", "ऊपर चढ़ाई पर जा रहे वाहन को"),
                LocalizedText("The vehicle coming downhill", "नीचे उतर रहे वाहन को"),
                LocalizedText("Whichever vehicle is bigger", "जो वाहन बड़ा हो")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Stopping and restarting on an uphill slope is harder and riskier; downhill vehicles should yield.",
                "चढ़ाई पर रुककर फिर चलना कठिन होता है, इसलिए नीचे उतरने वाले वाहन को रास्ता देना चाहिए।"
            )
        ),
        Question(
            id = 162,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "On a highway with an unpaved shoulder on the left, may you overtake on the shoulder?",
                "क्या आप बाईं ओर के कच्चे किनारे (शोल्डर) से ओवरटेक कर सकते हैं?"
            ),
            options = listOf(
                LocalizedText("No, shoulders are only for emergencies and breakdowns", "नहीं, किनारा केवल आपात स्थिति व खराब वाहनों के लिए है"),
                LocalizedText("Yes, whenever traffic is slow", "हाँ, जब यातायात धीमा हो"),
                LocalizedText("Yes, for cars under 60 km/h", "हाँ, 60 किमी/घंटा से कम पर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Driving on the shoulder endangers pedestrians, cyclists, and stalled vehicles.",
                "कच्चे किनारे पर चलना पैदल यात्रियों व खराब वाहनों के लिए खतरनाक है।"
            )
        ),
        Question(
            id = 163,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Is it safe to coast in neutral or switch off the engine while moving downhill?",
                "क्या ढलान पर न्यूट्रल में या इंजन बंद करके वाहन चलाना सुरक्षित है?"
            ),
            options = listOf(
                LocalizedText("No, you lose engine braking and power steering/braking assist", "नहीं, इंजन ब्रेकिंग व पावर स्टीयरिंग/ब्रेक सहायता खत्म हो जाती है"),
                LocalizedText("Yes, it is recommended to save fuel", "हाँ, ईंधन बचाने हेतु सुझाया जाता है"),
                LocalizedText("Yes, if wearing a seat belt", "हाँ, यदि सीट बेल्ट लगी हो")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Never turn off the engine or shift to neutral while moving; keep an appropriate lower gear engaged.",
                "चलते वाहन का इंजन बंद करना या न्यूट्रल में चलाना अत्यंत खतरनाक है।"
            )
        ),
        Question(
            id = 164,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "What does a solid yellow line on the edge of the road near a kerb generally indicate?",
                "सड़क के किनारे फुटपाथ के पास लगातार पीली रेखा सामान्यतः क्या दर्शाती है?"
            ),
            options = listOf(
                LocalizedText("No parking or waiting restriction along that kerb", "उस किनारे पर पार्किंग या प्रतीक्षा प्रतिबंध"),
                LocalizedText("Dedicated cycle race lane", "साइकिल रेस लेन"),
                LocalizedText("Free overnight parking", "निःशुल्क रात्रि पार्किंग")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Solid yellow edge lines indicate kerbside parking restrictions.",
                "किनारे की लगातार पीली रेखा पार्किंग प्रतिबंध को इंगित करती है।"
            )
        ),
        Question(
            id = 165,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What is the recommended action if you feel drowsy or fatigued on a long highway drive?",
                "लंबी हाईवे यात्रा में नींद या थकान महसूस होने पर क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Pull over safely at a rest stop and take a break or nap", "सुरक्षित विश्राम स्थल पर रुककर आराम करें या झपकी लें"),
                LocalizedText("Open the window and drive faster to finish sooner", "शीशा खोलकर जल्दी पहुँचने हेतु तेज़ चलाएँ"),
                LocalizedText("Stare at the phone for stimulation", "ध्यान जगाने हेतु फोन देखें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Microsleep at highway speeds causes fatal crashes; only proper rest restores alertness.",
                "थकान और नींद की स्थिति में केवल आराम ही सुरक्षित समाधान है।"
            )
        ),
        Question(
            id = 166,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What is a vehicle's 'blind spot'?",
                "वाहन का 'ब्लाइंड स्पॉट' किसे कहते हैं?"
            ),
            options = listOf(
                LocalizedText("Areas around the vehicle not visible in rear-view or side mirrors", "वाहन के आसपास वे हिस्से जो शीशों में दिखाई नहीं देते"),
                LocalizedText("The area directly lit by headlights", "हेडलाइट से चमकने वाला क्षेत्र"),
                LocalizedText("The glove compartment", "ग्लव बॉक्स")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Always do a quick shoulder check before changing lanes or merging.",
                "लेन बदलने से पहले हमेशा शीशे देखने के साथ कंधे के ऊपर से भी जाँच करें।"
            )
        ),
        Question(
            id = 167,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "How should you cross a waterlogged stretch of road during heavy monsoon rain?",
                "भारी बारिश में पानी से भरी सड़क कैसे पार करनी चाहिए?"
            ),
            options = listOf(
                LocalizedText("Stay in a low gear at steady slow speed; avoid splashing pedestrians", "धीमी व स्थिर गति में निचले गियर में चलें; छींटे न उड़ाएँ"),
                LocalizedText("Accelerate hard to push through fast", "तेज़ गति से पानी चीरकर निकलें"),
                LocalizedText("Stop midway in deep water", "गहरे पानी के बीच रुक जाएँ")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Steady low-gear movement prevents water from stalling the engine and keeps braking control.",
                "निचले गियर में स्थिर गति से चलने से इंजन बंद नहीं होता और नियंत्रण बना रहता है।"
            )
        ),
        Question(
            id = 168,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "After driving through deep water, what should you check lightly once back on dry road?",
                "गहरे पानी से निकलने के बाद सूखी सड़क पर क्या जाँचना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Gently test the brakes to dry and restore braking effectiveness", "धीरे-धीरे ब्रेक दबाकर जाँचें ताकि वे सूख कर सही काम करें"),
                LocalizedText("Honk three times", "तीन बार हॉर्न बजाएँ"),
                LocalizedText("Shift straight into neutral", "सीधे न्यूट्रल में डालें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Wet brake pads/drums lose friction temporarily; gentle tapping dries them safely.",
                "गीले ब्रेक कम असर करते हैं; हल्के से ब्रेक लगाने से वे जल्दी सूख जाते हैं।"
            )
        ),
        Question(
            id = 169,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "Where should young children sit inside a passenger car?",
                "यात्री कार में छोटे बच्चों को कहाँ बैठना चाहिए?"
            ),
            options = listOf(
                LocalizedText("In the rear seat using an appropriate child restraint/seat belt", "पिछली सीट पर उपयुक्त चाइल्ड सीट/सीट बेल्ट के साथ"),
                LocalizedText("On the driver's lap", "ड्राइवर की गोद में"),
                LocalizedText("Standing between the front seats", "आगे की सीटों के बीच खड़े होकर")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Front airbags can severely injure young children; rear seats with proper restraints are safest.",
                "एयरबैग बच्चों को नुकसान पहुँचा सकते हैं; पिछली सीट और चाइल्ड सीट सबसे सुरक्षित हैं।"
            )
        ),
        Question(
            id = 170,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "Before starting a journey, checking mirrors, seat position, seat belt, fuel, lights, and tyres ensures:",
                "यात्रा शुरू करने से पहले शीशे, सीट, बेल्ट, ईंधन, लाइट और टायर जाँचने से क्या सुनिश्चित होता है?"
            ),
            options = listOf(
                LocalizedText("Basic pre-drive safety and fewer breakdowns", "बुनियादी सुरक्षा और खराब होने की कम संभावना"),
                LocalizedText("Higher road tax", "अधिक रोड टैक्स"),
                LocalizedText("Faster red lights", "तेज़ लाल बत्ती")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A quick pre-drive check catches low tyres, dead lights, or poorly adjusted mirrors before entering traffic.",
                "यात्रा से पहले छोटी जाँच दुर्घटना और परेशानी से बचाती है।"
            )
        ),
        Question(
            id = 171,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What is the safest way to use indicators (turn signals)?",
                "इंडिकेटर (टर्म सिग्नल) का सबसे सुरक्षित उपयोग कैसे किया जाना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Signal well in advance before turning or changing lanes, then cancel after", "मुड़ने या लेन बदलने से पहले पर्याप्त समय पहले संकेत दें और बाद में बंद करें"),
                LocalizedText("Signal only after you have already turned", "मुड़ जाने के बाद संकेत दें"),
                LocalizedText("Never use indicators in daylight", "दिन में इंडिकेटर का उपयोग न करें")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Early signalling gives other road users time to adjust their speed safely.",
                "समय से पहले इंडिकेटर देने से अन्य चालक अपनी गति सुरक्षित रूप से नियंत्रित कर सकते हैं।"
            )
        ),
        Question(
            id = 172,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "When using a two-wheeler helmet, which certification mark should you look for in India?",
                "भारत में दोपहिया हेलमेट खरीदते समय किस प्रमाणन चिन्ह की जाँच करनी चाहिए?"
            ),
            options = listOf(
                LocalizedText("ISI / BIS mark (IS 4151)", "ISI / BIS चिन्ह (IS 4151)"),
                LocalizedText("Any plastic cap with no mark", "बिना चिन्ह वाली कोई भी टोपी"),
                LocalizedText("Construction hard hat", "निर्माण कार्य का हेलमेट")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under the MV Act, protective headgear must conform to BIS standards (ISI mark).",
                "कानून के अनुसार हेलमेट BIS/ISI प्रमाणित होना अनिवार्य है।"
            )
        ),
        Question(
            id = 173,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "A pillion rider on a motorcycle is legally required to wear a helmet when:",
                "मोटरसाइकिल पर पीछे बैठने वाली सवारी के लिए हेलमेट कब अनिवार्य है?"
            ),
            options = listOf(
                LocalizedText("Always, if above 4 years of age", "हमेशा, यदि आयु 4 वर्ष से अधिक हो"),
                LocalizedText("Only on national highways", "केवल राष्ट्रीय राजमार्गों पर"),
                LocalizedText("Never required for pillion riders", "पीछे बैठने वाले के लिए कभी नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Section 129 of the MV Act mandates protective headgear for every rider/pillion over 4 years old.",
                "धारा 129 के अनुसार 4 वर्ष से अधिक आयु के चालक व पीछे बैठने वाले दोनों के लिए हेलमेट अनिवार्य है।"
            )
        ),
        Question(
            id = 174,
            category = QuestionCategory.SAFETY,
            text = LocalizedText(
                "What should you do when you see a bus stopped at a bus stop ahead?",
                "आगे बस स्टॉप पर खड़ी बस देखकर आपको क्या करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Slow down and watch for passengers crossing unexpectedly in front or behind the bus", "गति धीमी करें और बस के आगे/पीछे से अचानक निकलने वाले यात्रियों से सावधान रहें"),
                LocalizedText("Speed past very close to the bus", "बस के बिल्कुल पास से तेज़ी से निकलें"),
                LocalizedText("Honk non-stop until the bus moves", "बस चलने तक लगातार हॉर्न बजाएँ")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Passengers often step onto the road right after alighting; be ready to brake.",
                "उतरते यात्री अचानक सड़क पर आ सकते हैं; धीमे होकर सावधानी से गुजरें।"
            )
        ),
        Question(
            id = 175,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "When driving behind a cyclist, how should you overtake them?",
                "साइकिल सवार के पीछे चलते समय उसे कैसे ओवरटेक करना चाहिए?"
            ),
            options = listOf(
                LocalizedText("Pass slowly from the right while leaving wide lateral clearance", "दाईं ओर से पर्याप्त दूरी रखते हुए धीरे से आगे निकलें"),
                LocalizedText("Brush closely past them at high speed", "तेज़ गति से बिल्कुल पास से निकलें"),
                LocalizedText("Honk right behind them to force them off the road", "सड़क से उतारने हेतु ठीक पीछे हॉर्न बजाएँ")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Cyclists are vulnerable road users who may swerve around potholes or puddles.",
                "साइकिल सवार गड्ढे से बचने हेतु थोड़ा मुड़ सकते हैं; पर्याप्त दूरी रखकर ओवरटेक करें।"
            )
        ),
        Question(
            id = 176,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this informatory sign with a telephone handset show?", "टेलीफोन हैंडसेट वाला यह सूचनात्मक चिन्ह क्या दर्शाता है?"),
            options = listOf(
                LocalizedText("Public Telephone nearby", "पास में सार्वजनिक टेलीफोन"),
                LocalizedText("Mobile Use Allowed", "मोबाइल उपयोग मान्य"),
                LocalizedText("Police Station Only", "केवल पुलिस स्टेशन")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Indicates a public or emergency telephone facility ahead/nearby.",
                "आगे या पास में सार्वजनिक/आपातकालीन टेलीफोन सुविधा उपलब्ध है।"
            ),
            signId = RoadSignId.TELEPHONE
        ),
        Question(
            id = 177,
            category = QuestionCategory.ROAD_SIGNS,
            text = LocalizedText("What does this blue sign with 'P' and a bicycle mean?", "'P' और साइकिल चिन्ह वाले इस नीले बोर्ड का अर्थ है:"),
            options = listOf(
                LocalizedText("Cycle Stand / Parking", "साइकिल पार्किंग"),
                LocalizedText("Cycles Prohibited", "साइकिल वर्जित"),
                LocalizedText("Cycle Track Ends", "साइकिल ट्रैक समाप्त")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Designates a parking area reserved for bicycles.",
                "यह स्थान साइकिल पार्किंग के लिए निर्धारित है।"
            ),
            signId = RoadSignId.PARKING_CYCLE
        ),
        Question(
            id = 178,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What does 'PUC' stand for in Indian motor vehicle regulations?",
                "भारतीय मोटर वाहन नियमों में 'PUC' का पूरा नाम क्या है?"
            ),
            options = listOf(
                LocalizedText("Pollution Under Control", "पोल्यूशन अंडर कंट्रोल (प्रदूषण नियंत्रण प्रमाण पत्र)"),
                LocalizedText("Public Use Certificate", "पब्लिक यूज़ सर्टिफिकेट"),
                LocalizedText("Permit Under CMVR", "परमिट अंडर CMVR")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "A PUC certificate confirms the vehicle's exhaust emissions are within prescribed legal limits.",
                "PUC प्रमाण पत्र पुष्टि करता है कि वाहन का उत्सर्जन निर्धारित कानूनी सीमा में है।"
            )
        ),
        Question(
            id = 179,
            category = QuestionCategory.DOCUMENTS,
            text = LocalizedText(
                "What type of motor insurance is the minimum legally mandatory on public roads in India?",
                "भारत में सार्वजनिक सड़कों पर कानूनी रूप से न्यूनतम किस प्रकार का वाहन बीमा अनिवार्य है?"
            ),
            options = listOf(
                LocalizedText("Third-party liability insurance", "थर्ड-पार्टी लायबिलिटी बीमा"),
                LocalizedText("Full zero-depreciation insurance", "पूर्ण ज़ीरो-डेप्रिसिएशन बीमा"),
                LocalizedText("No insurance is mandatory", "कोई बीमा अनिवार्य नहीं")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Under Section 146 of the MV Act, at least valid third-party insurance is compulsory for every vehicle on public roads.",
                "धारा 146 के अनुसार कम से कम वैध थर्ड-पार्टी बीमा अनिवार्य है।"
            )
        ),
        Question(
            id = 180,
            category = QuestionCategory.TRAFFIC_RULES,
            text = LocalizedText(
                "Who is responsible for ensuring passengers in a taxi or private car are informed of seat belt rules?",
                "टैक्सी या निजी कार में यात्रियों के लिए सीट बेल्ट का पालन सुनिश्चित करना किसकी जिम्मेदारी है?"
            ),
            options = listOf(
                LocalizedText("Both the driver and the passengers", "चालक और यात्री दोनों की"),
                LocalizedText("Only the car manufacturer", "केवल कार निर्माता की"),
                LocalizedText("Only traffic police", "केवल ट्रैफिक पुलिस की")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Drivers should remind passengers to buckle up before moving, and every occupant must comply.",
                "चलने से पहले चालक को यात्रियों को याद दिलाना चाहिए और सभी को सीट बेल्ट पहननी चाहिए।"
            )
        )
    )
}
