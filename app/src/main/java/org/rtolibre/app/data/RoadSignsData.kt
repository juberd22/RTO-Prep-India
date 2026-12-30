package org.rtolibre.app.data

object RoadSignsData {
    private val coreSigns: List<RoadSign> = listOf(
        // ==================== MANDATORY SIGNS (24) ====================
        RoadSign(
            id = RoadSignId.STOP,
            type = SignType.MANDATORY,
            name = LocalizedText("Stop", "रुकें"),
            description = LocalizedText(
                "Come to a complete halt before the stop line and proceed only when the road is completely clear.",
                "स्टॉप लाइन से पहले पूरी तरह रुकें और सड़क साफ होने पर ही आगे बढ़ें।"
            )
        ),
        RoadSign(
            id = RoadSignId.GIVE_WAY,
            type = SignType.MANDATORY,
            name = LocalizedText("Give Way", "रास्ता दें"),
            description = LocalizedText(
                "Yield right of way to traffic approaching on the main road or inside a roundabout.",
                "मुख्य सड़क या गोलचक्कर पर आने वाले वाहनों को पहले निकलने का रास्ता दें।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_ENTRY,
            type = SignType.MANDATORY,
            name = LocalizedText("No Entry", "प्रवेश निषेध"),
            description = LocalizedText(
                "Vehicles are strictly prohibited from entering this road or lane.",
                "इस सड़क या लेन में वाहनों का प्रवेश पूरी तरह वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.ONE_WAY,
            type = SignType.MANDATORY,
            name = LocalizedText("One Way", "एकतरफ़ा रास्ता"),
            description = LocalizedText(
                "Traffic is permitted in one direction only. Reversing against the flow is prohibited.",
                "यातायात केवल एक ही दिशा में मान्य है। विपरीत दिशा में चलना मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_PARKING,
            type = SignType.MANDATORY,
            name = LocalizedText("No Parking", "पार्किंग निषेध"),
            description = LocalizedText(
                "Parking a vehicle is prohibited here. Brief stopping to pick up or drop off passengers may be allowed.",
                "यहाँ वाहन पार्क करना मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_STOPPING,
            type = SignType.MANDATORY,
            name = LocalizedText("No Stopping / Standing", "रुकना व खड़ा होना मना"),
            description = LocalizedText(
                "Do not stop or wait at this location even briefly, except in an emergency.",
                "आपात स्थिति को छोड़कर यहाँ थोड़ी देर के लिए भी वाहन रोकना या खड़ा करना मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_LEFT_TURN,
            type = SignType.MANDATORY,
            name = LocalizedText("Left Turn Prohibited", "बाएँ मुड़ना मना"),
            description = LocalizedText(
                "Turning left at the upcoming intersection is not allowed.",
                "आने वाले चौराहे पर बाएँ मुड़ना मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_RIGHT_TURN,
            type = SignType.MANDATORY,
            name = LocalizedText("Right Turn Prohibited", "दाएँ मुड़ना मना"),
            description = LocalizedText(
                "Turning right at the upcoming intersection is not allowed.",
                "आने वाले चौराहे पर दाएँ मुड़ना मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_U_TURN,
            type = SignType.MANDATORY,
            name = LocalizedText("U-Turn Prohibited", "यू-टर्न मना"),
            description = LocalizedText(
                "Making a U-turn at this location is dangerous and prohibited.",
                "इस स्थान पर यू-टर्न लेना खतरनाक और वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_OVERTAKING,
            type = SignType.MANDATORY,
            name = LocalizedText("Overtaking Prohibited", "ओवरटेकिंग मना"),
            description = LocalizedText(
                "Do not overtake other moving vehicles in this zone due to limited visibility or narrow lanes.",
                "कम दृश्यता या संकरी सड़क के कारण इस क्षेत्र में अन्य वाहनों को ओवरटेक न करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_HORN,
            type = SignType.MANDATORY,
            name = LocalizedText("Horn Prohibited", "हॉर्न बजाना मना"),
            description = LocalizedText(
                "Do not honk. Commonly placed near hospitals, schools, courts, and silent zones.",
                "हॉर्न न बजाएँ। यह चिन्ह अस्पतालों, स्कूलों और शांत क्षेत्रों के पास लगा होता है।"
            )
        ),
        RoadSign(
            id = RoadSignId.SPEED_LIMIT_30,
            type = SignType.MANDATORY,
            name = LocalizedText("Speed Limit 30 km/h", "गति सीमा 30 किमी/घंटा"),
            description = LocalizedText(
                "Maximum permitted speed is 30 km/h, typically used in dense or sensitive areas.",
                "अधिकतम अनुमत गति 30 किमी/घंटा है; सामान्यतः भीड़भाड़ या संवेदनशील क्षेत्रों में।"
            )
        ),
        RoadSign(
            id = RoadSignId.SPEED_LIMIT_50,
            type = SignType.MANDATORY,
            name = LocalizedText("Speed Limit 50 km/h", "गति सीमा 50 किमी/घंटा"),
            description = LocalizedText(
                "Maximum permitted speed on this stretch of road is 50 km/h under normal conditions.",
                "इस सड़क पर सामान्य स्थिति में अधिकतम अनुमत गति 50 किमी प्रति घंटा है।"
            )
        ),
        RoadSign(
            id = RoadSignId.SPEED_LIMIT_60,
            type = SignType.MANDATORY,
            name = LocalizedText("Speed Limit 60 km/h", "गति सीमा 60 किमी/घंटा"),
            description = LocalizedText(
                "Maximum permitted speed on this road is 60 km/h under normal conditions.",
                "इस सड़क पर सामान्य स्थिति में अधिकतम अनुमत गति 60 किमी प्रति घंटा है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_STRAIGHT,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Ahead Only", "केवल सीधे जाना अनिवार्य"),
            description = LocalizedText(
                "Drivers must proceed straight ahead; turning left or right is not permitted.",
                "वाहन चालकों को केवल सीधे आगे बढ़ना होगा; बाएँ या दाएँ मुड़ना मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_LEFT,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Turn Left", "बाएँ मुड़ना अनिवार्य"),
            description = LocalizedText(
                "Traffic must turn left at the junction ahead.",
                "आगे चौराहे पर बाएँ मुड़ना अनिवार्य है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_RIGHT,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Turn Right", "दाएँ मुड़ना अनिवार्य"),
            description = LocalizedText(
                "Traffic must turn right at the junction ahead.",
                "आगे चौराहे पर दाएँ मुड़ना अनिवार्य है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_KEEP_LEFT,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Keep Left", "बाएँ रहना अनिवार्य"),
            description = LocalizedText(
                "Keep to the left side of the road or traffic island/divider ahead.",
                "आगे सड़क या डिवाइडर/आइलैंड के बाईं ओर चलना अनिवार्य है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_KEEP_RIGHT,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Keep Right", "दाएँ रहना अनिवार्य"),
            description = LocalizedText(
                "Keep to the right side of the obstruction or island ahead.",
                "आगे अवरोध या आइलैंड के दाईं ओर चलना अनिवार्य है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_AHEAD_OR_LEFT,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Ahead or Left", "सीधे या बाएँ जाना अनिवार्य"),
            description = LocalizedText(
                "Traffic may proceed straight ahead or turn left only; turning right is prohibited.",
                "केवल सीधे आगे बढ़ने या बाएँ मुड़ने की अनुमति है; दाएँ मुड़ना मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_AHEAD_OR_RIGHT,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Ahead or Right", "सीधे या दाएँ जाना अनिवार्य"),
            description = LocalizedText(
                "Traffic may proceed straight ahead or turn right only; turning left is prohibited.",
                "केवल सीधे आगे बढ़ने या दाएँ मुड़ने की अनुमति है; बाएँ मुड़ना मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_HORN,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Sound Horn", "हॉर्न बजाना अनिवार्य"),
            description = LocalizedText(
                "Sound your horn to alert oncoming vehicles, commonly on blind curves or hill roads.",
                "अंधे मोड़ या पहाड़ी रास्तों पर सामने से आने वाले वाहनों को सावधान करने के लिए हॉर्न बजाएँ।"
            )
        ),
        RoadSign(
            id = RoadSignId.RESTRICTION_ENDS,
            type = SignType.MANDATORY,
            name = LocalizedText("Restriction Ends", "प्रतिबंध समाप्त"),
            description = LocalizedText(
                "Marks the end of previous speed limit or overtaking restrictions.",
                "पिछली गति सीमा या ओवरटेकिंग जैसे प्रतिबंधों की समाप्ति दर्शाता है।"
            )
        ),
        RoadSign(
            id = RoadSignId.PEDESTRIANS_PROHIBITED,
            type = SignType.MANDATORY,
            name = LocalizedText("Pedestrians Prohibited", "पैदल यात्री वर्जित"),
            description = LocalizedText(
                "Pedestrians are not allowed on this road (common on expressways and flyovers).",
                "इस सड़क पर पैदल यात्रियों का चलना वर्जित है (जैसे एक्सप्रेसवे या फ्लाईओवर)।"
            )
        ),

        // ==================== CAUTIONARY SIGNS (25) ====================
        RoadSign(
            id = RoadSignId.LEFT_HAND_CURVE,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Left Hand Curve", "बायाँ मोड़"),
            description = LocalizedText(
                "The road ahead curves sharply to the left. Slow down and stay in your lane.",
                "आगे सड़क बाईं ओर मुड़ती है। गति धीमी करें और अपनी लेन में रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.RIGHT_HAND_CURVE,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Right Hand Curve", "दायाँ मोड़"),
            description = LocalizedText(
                "The road ahead curves sharply to the right. Reduce speed before entering the turn.",
                "आगे सड़क दाईं ओर मुड़ती है। मोड़ से पहले गति कम कर लें।"
            )
        ),
        RoadSign(
            id = RoadSignId.LEFT_HAIRPIN_BEND,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Left Hairpin Bend", "बायाँ हेयरपिन मोड़"),
            description = LocalizedText(
                "Very sharp U-shaped bend to the left ahead, typically on hill roads. Shift down and go slow.",
                "आगे बाईं ओर अत्यंत तीव्र हेयरपिन मोड़ है (प्रायः पहाड़ी रास्तों पर)। गति कम रखें।"
            )
        ),
        RoadSign(
            id = RoadSignId.RIGHT_HAIRPIN_BEND,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Right Hairpin Bend", "दायाँ हेयरपिन मोड़"),
            description = LocalizedText(
                "Very sharp U-shaped bend to the right ahead. Reduce speed and keep strictly left.",
                "आगे दाईं ओर अत्यंत तीव्र हेयरपिन मोड़ है। गति कम करें और बाईं ओर रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.LEFT_REVERSE_BEND,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Left Reverse Bend", "बायाँ उल्टा मोड़ (S-मोड़)"),
            description = LocalizedText(
                "Zig-zag S-shaped curve starting to the left. Drive slowly and avoid overtaking.",
                "आगे बाईं ओर से शुरू होने वाला S-आकार का उल्टा मोड़ है। ओवरटेक न करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.RIGHT_REVERSE_BEND,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Right Reverse Bend", "दायाँ उल्टा मोड़ (S-मोड़)"),
            description = LocalizedText(
                "Zig-zag S-shaped curve starting to the right. Reduce speed before entering.",
                "आगे दाईं ओर से शुरू होने वाला S-आकार का उल्टा मोड़ है। गति धीमी करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.STEEP_ASCENT,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Steep Ascent", "खड़ी चढ़ाई"),
            description = LocalizedText(
                "Steep uphill climb ahead. Engage a lower gear in advance to maintain power.",
                "आगे खड़ी चढ़ाई है। पहले ही निचले गियर का उपयोग करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.STEEP_DESCENT,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Steep Descent", "खड़ी ढलान"),
            description = LocalizedText(
                "Steep downhill slope ahead. Use a lower gear for engine braking; never coast in neutral.",
                "आगे खड़ी ढलान है। इंजन ब्रेकिंग के लिए निचले गियर का उपयोग करें; न्यूट्रल में न चलाएँ।"
            )
        ),
        RoadSign(
            id = RoadSignId.NARROW_ROAD,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Narrow Road Ahead", "आगे संकरी सड़क"),
            description = LocalizedText(
                "Road width narrows ahead. Proceed cautiously and avoid overtaking.",
                "आगे सड़क की चौड़ाई कम हो जाती है। सावधानी से चलें और ओवरटेक न करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.ROAD_WIDENS,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Road Widens Ahead", "आगे चौड़ी सड़क"),
            description = LocalizedText(
                "Road becomes wider ahead. Maintain lane discipline as traffic spreads out.",
                "आगे सड़क अधिक चौड़ी हो जाती है। लेन अनुशासन बनाए रखें।"
            )
        ),
        RoadSign(
            id = RoadSignId.NARROW_BRIDGE,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Narrow Bridge Ahead", "आगे संकरा पुल"),
            description = LocalizedText(
                "Narrow bridge ahead where only one lane may pass safely. Yield if another vehicle is crossing.",
                "आगे संकरा पुल है। सामने से वाहन आ रहा हो तो रुककर उसे पहले निकलने दें।"
            )
        ),
        RoadSign(
            id = RoadSignId.CROSS_ROAD,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Cross Road Ahead", "आगे चौराहा"),
            description = LocalizedText(
                "Warning of an intersection ahead. Slow down and watch for cross traffic.",
                "आगे चौराहा है। गति धीमी करें और दोनों ओर से आने वाले वाहनों का ध्यान रखें।"
            )
        ),
        RoadSign(
            id = RoadSignId.T_INTERSECTION,
            type = SignType.CAUTIONARY,
            name = LocalizedText("T-Intersection Ahead", "आगे T-चौराहा"),
            description = LocalizedText(
                "The road ends ahead at a T-junction; you must turn left or right.",
                "आगे सड़क T-जंक्शन पर समाप्त होती है; आपको बाएँ या दाएँ मुड़ना होगा।"
            )
        ),
        RoadSign(
            id = RoadSignId.Y_INTERSECTION,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Y-Intersection Ahead", "आगे Y-चौराहा"),
            description = LocalizedText(
                "The road forks into two branches ahead. Slow down and follow direction signs.",
                "आगे सड़क दो भागों में विभाजित होती है। धीरे चलें और दिशा संकेत देखें।"
            )
        ),
        RoadSign(
            id = RoadSignId.SIDE_ROAD_LEFT,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Side Road Left", "बाईं ओर सहायक सड़क"),
            description = LocalizedText(
                "A side road joins from the left. Watch for merging vehicles and pedestrians.",
                "बाईं ओर से एक सहायक सड़क मिलती है। मिलने वाले वाहनों से सावधान रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.SIDE_ROAD_RIGHT,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Side Road Right", "दाईं ओर सहायक सड़क"),
            description = LocalizedText(
                "A side road joins from the right. Watch for merging traffic ahead.",
                "दाईं ओर से एक सहायक सड़क मिलती है। सावधानीपूर्वक आगे बढ़ें।"
            )
        ),
        RoadSign(
            id = RoadSignId.PEDESTRIAN_CROSSING,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Pedestrian Crossing", "पैदल यात्री क्रॉसिंग"),
            description = LocalizedText(
                "Zebra crossing ahead. Slow down and stop to let pedestrians cross safely.",
                "आगे ज़ेब्रा क्रॉसिंग है। गति धीमी करें और पैदल यात्रियों को सुरक्षित पार करने दें।"
            )
        ),
        RoadSign(
            id = RoadSignId.SCHOOL_AHEAD,
            type = SignType.CAUTIONARY,
            name = LocalizedText("School Ahead", "आगे स्कूल"),
            description = LocalizedText(
                "School zone ahead. Reduce speed, watch for children crossing, and avoid honking.",
                "आगे स्कूल क्षेत्र है। गति कम करें, बच्चों का ध्यान रखें और हॉर्न न बजाएँ।"
            )
        ),
        RoadSign(
            id = RoadSignId.MEN_AT_WORK,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Men at Work", "आगे कार्य प्रगति पर"),
            description = LocalizedText(
                "Road maintenance or construction workers are ahead. Drive slowly and follow cones.",
                "आगे सड़क निर्माण या मरम्मत का काम चल रहा है। धीरे और सावधानी से चलें।"
            )
        ),
        RoadSign(
            id = RoadSignId.SPEED_BREAKER,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Speed Breaker / Hump", "स्पीड ब्रेकर"),
            description = LocalizedText(
                "Speed hump ahead. Slow down smoothly to maintain vehicle control and safety.",
                "आगे स्पीड ब्रेकर है। वाहन का नियंत्रण बनाए रखने के लिए गति धीरे करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.ROUNDABOUT,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Roundabout Ahead", "आगे गोलचक्कर"),
            description = LocalizedText(
                "Traffic roundabout ahead. Slow down and give way to vehicles already inside the circle.",
                "आगे गोलचक्कर है। गति धीमी करें और पहले से गोलचक्कर में मौजूद वाहनों को रास्ता दें।"
            )
        ),
        RoadSign(
            id = RoadSignId.SLIPPERY_ROAD,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Slippery Road", "फिसलन भरी सड़क"),
            description = LocalizedText(
                "Road surface may be slippery when wet or covered in gravel. Avoid sudden braking.",
                "सड़क पर फिसलन हो सकती है। अचानक ब्रेक लगाने या तेज़ मोड़ने से बचें।"
            )
        ),
        RoadSign(
            id = RoadSignId.TRAFFIC_SIGNALS_AHEAD,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Traffic Signals Ahead", "आगे ट्रैफिक सिग्नल"),
            description = LocalizedText(
                "Traffic light signals are located ahead. Be prepared to slow down and stop.",
                "आगे ट्रैफिक लाइट सिग्नल है। धीमे होने और रुकने के लिए तैयार रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.FALLING_ROCKS,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Falling Rocks", "पत्थर गिरने का खतरा"),
            description = LocalizedText(
                "Common in hilly areas. Watch for loose rocks or debris on the roadway.",
                "पहाड़ी क्षेत्रों में आम; सड़क पर गिरते पत्थरों या मलबे से सावधान रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.CATTLE_CROSSING,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Cattle Crossing", "मवेशी पार करने का क्षेत्र"),
            description = LocalizedText(
                "Stray or domestic animals may cross the road ahead. Drive slowly and carefully.",
                "आगे सड़क पर मवेशी आ सकते हैं। धीरे और सावधानी से चलें।"
            )
        ),

        // ==================== INFORMATORY SIGNS (11) ====================
        RoadSign(
            id = RoadSignId.HOSPITAL,
            type = SignType.INFORMATORY,
            name = LocalizedText("Hospital", "अस्पताल"),
            description = LocalizedText(
                "Indicates a hospital nearby. Drive quietly and avoid unnecessary honking.",
                "पास में अस्पताल होने की सूचना। धीरे चलें और अनावश्यक हॉर्न न बजाएँ।"
            )
        ),
        RoadSign(
            id = RoadSignId.PETROL_PUMP,
            type = SignType.INFORMATORY,
            name = LocalizedText("Fuel Station", "पेट्रोल पंप"),
            description = LocalizedText(
                "Indicates a petrol/fuel station ahead or nearby.",
                "आगे या पास में पेट्रोल पंप उपलब्ध होने की सूचना।"
            )
        ),
        RoadSign(
            id = RoadSignId.PARKING,
            type = SignType.INFORMATORY,
            name = LocalizedText("Parking Allowed", "पार्किंग स्थान"),
            description = LocalizedText(
                "Designated area where parking of vehicles is permitted.",
                "वाहनों की पार्किंग के लिए निर्धारित स्थान।"
            )
        ),
        RoadSign(
            id = RoadSignId.FIRST_AID,
            type = SignType.INFORMATORY,
            name = LocalizedText("First Aid Post", "प्राथमिक उपचार केंद्र"),
            description = LocalizedText(
                "Emergency first aid facility is available nearby.",
                "पास में प्राथमिक उपचार की सुविधा उपलब्ध है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_THROUGH_ROAD,
            type = SignType.INFORMATORY,
            name = LocalizedText("No Through Road", "बंद रास्ता / आगे रास्ता नहीं"),
            description = LocalizedText(
                "Dead-end road ahead with no exit for through traffic.",
                "आगे बंद रास्ता है; वाहनों के आगे निकलने का कोई मार्ग नहीं है।"
            )
        ),
        RoadSign(
            id = RoadSignId.EATING_PLACE,
            type = SignType.INFORMATORY,
            name = LocalizedText("Eating Place", "भोजन स्थल"),
            description = LocalizedText(
                "Indicates a restaurant or dining facility nearby.",
                "पास में रेस्टोरेंट या भोजन की सुविधा उपलब्ध होने की सूचना।"
            )
        ),
        RoadSign(
            id = RoadSignId.LIGHT_REFRESHMENT,
            type = SignType.INFORMATORY,
            name = LocalizedText("Light Refreshment", "अल्पाहार स्थल"),
            description = LocalizedText(
                "Tea, coffee, or snacks facility is available nearby.",
                "पास में चाय, कॉफी या हल्के नाश्ते की सुविधा उपलब्ध है।"
            )
        ),
        RoadSign(
            id = RoadSignId.RESTING_PLACE,
            type = SignType.INFORMATORY,
            name = LocalizedText("Resting Place", "विश्राम स्थल"),
            description = LocalizedText(
                "Indicates a lodging or rest stop for long-distance drivers.",
                "लंबी दूरी के चालकों के लिए पास में विश्राम स्थल उपलब्ध होने की सूचना।"
            )
        ),
        RoadSign(
            id = RoadSignId.TELEPHONE,
            type = SignType.INFORMATORY,
            name = LocalizedText("Public Telephone", "सार्वजनिक टेलीफोन"),
            description = LocalizedText(
                "Indicates an emergency or public telephone booth nearby.",
                "पास में सार्वजनिक या आपातकालीन टेलीफोन सुविधा उपलब्ध है।"
            )
        ),
        RoadSign(
            id = RoadSignId.PARKING_SCOOTER,
            type = SignType.INFORMATORY,
            name = LocalizedText("Scooter / Motorcycle Parking", "दोपहिया वाहन पार्किंग"),
            description = LocalizedText(
                "Designated parking area exclusively for scooters and motorcycles.",
                "स्कूटर और मोटरसाइकिल की पार्किंग के लिए निर्धारित स्थान।"
            )
        ),
        RoadSign(
            id = RoadSignId.PARKING_CYCLE,
            type = SignType.INFORMATORY,
            name = LocalizedText("Cycle Stand / Parking", "साइकिल पार्किंग"),
            description = LocalizedText(
                "Designated parking stand for bicycles.",
                "साइकिल पार्क करने के लिए निर्धारित स्थान।"
            )
        )
    )

    val allSigns: List<RoadSign> = coreSigns + RoadSignsDataPart2.signs

    fun findById(id: RoadSignId): RoadSign? = allSigns.firstOrNull { it.id == id }
}
