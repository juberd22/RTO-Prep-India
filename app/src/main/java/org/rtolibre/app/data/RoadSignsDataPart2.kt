package org.rtolibre.app.data

/**
 * Additional 48 official IRC:67 road signs (Mandatory, Cautionary, Informatory)
 * bringing the total gallery to 108 native vector Indian road signs.
 */
internal object RoadSignsDataPart2 {
    val signs: List<RoadSign> = listOf(
        // ==================== MANDATORY (+18 -> 42 total) ====================
        RoadSign(
            id = RoadSignId.ONE_WAY_LEFT,
            type = SignType.MANDATORY,
            name = LocalizedText("One Way (Left Only)", "एकतरफ़ा (केवल बाएँ)"),
            description = LocalizedText(
                "Traffic is permitted only in the left direction indicated by the arrow.",
                "यातायात केवल बाएँ तीर की दिशा में ही मान्य है।"
            )
        ),
        RoadSign(
            id = RoadSignId.SPEED_LIMIT_20,
            type = SignType.MANDATORY,
            name = LocalizedText("Speed Limit 20 km/h", "गति सीमा 20 किमी/घंटा"),
            description = LocalizedText(
                "Maximum permitted speed is 20 km/h, commonly used in campuses, parking lanes, or narrow zones.",
                "अधिकतम अनुमत गति 20 किमी/घंटा है।"
            )
        ),
        RoadSign(
            id = RoadSignId.SPEED_LIMIT_40,
            type = SignType.MANDATORY,
            name = LocalizedText("Speed Limit 40 km/h", "गति सीमा 40 किमी/घंटा"),
            description = LocalizedText(
                "Maximum permitted speed on this stretch is 40 km/h.",
                "इस मार्ग पर अधिकतम अनुमत गति 40 किमी/घंटा है।"
            )
        ),
        RoadSign(
            id = RoadSignId.SPEED_LIMIT_80,
            type = SignType.MANDATORY,
            name = LocalizedText("Speed Limit 80 km/h", "गति सीमा 80 किमी/घंटा"),
            description = LocalizedText(
                "Maximum permitted speed on this highway stretch is 80 km/h.",
                "इस राजमार्ग खंड पर अधिकतम अनुमत गति 80 किमी/घंटा है।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_MINIMUM_SPEED_30,
            type = SignType.MANDATORY,
            name = LocalizedText("Minimum Speed 30 km/h", "न्यूनतम गति 30 किमी/घंटा"),
            description = LocalizedText(
                "Blue circle with white number indicates vehicles must maintain at least 30 km/h when traffic permits.",
                "नीले गोले में सफेद संख्या बताती है कि सामान्य स्थिति में न्यूनतम गति 30 किमी/घंटा रखनी होगी।"
            )
        ),
        RoadSign(
            id = RoadSignId.COMPULSORY_CYCLE_TRACK,
            type = SignType.MANDATORY,
            name = LocalizedText("Compulsory Cycle Track", "अनिवार्य साइकिल ट्रैक"),
            description = LocalizedText(
                "Designated lane exclusively for cyclists. Motor vehicles must not enter.",
                "केवल साइकिलों के लिए आरक्षित ट्रैक; मोटर वाहनों का प्रवेश मना है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_TRUCKS,
            type = SignType.MANDATORY,
            name = LocalizedText("Trucks Prohibited", "ट्रक वर्जित"),
            description = LocalizedText(
                "Heavy goods trucks are not allowed to enter this road or city zone.",
                "इस सड़क या क्षेत्र में भारी ट्रकों का प्रवेश वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_BULLOCK_CARTS,
            type = SignType.MANDATORY,
            name = LocalizedText("Bullock Carts Prohibited", "बैलगाड़ी वर्जित"),
            description = LocalizedText(
                "Slow-moving bullock carts are prohibited on this roadway.",
                "इस सड़क पर बैलगाड़ियों का प्रवेश वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_HAND_CARTS,
            type = SignType.MANDATORY,
            name = LocalizedText("Hand Carts Prohibited", "हाथ ठेला वर्जित"),
            description = LocalizedText(
                "Hand-pulled carts are not permitted on this stretch.",
                "इस मार्ग पर हाथ ठेले ले जाना वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_CYCLES,
            type = SignType.MANDATORY,
            name = LocalizedText("Cycles Prohibited", "साइकिल वर्जित"),
            description = LocalizedText(
                "Bicycles are prohibited, typically on fast expressways or flyovers.",
                "तेज़ एक्सप्रेसवे या फ्लाईओवर पर साइकिल चलाना वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_TONGAS,
            type = SignType.MANDATORY,
            name = LocalizedText("Tongas / Horse Carts Prohibited", "तांगा / घोड़ागाड़ी वर्जित"),
            description = LocalizedText(
                "Horse-drawn carts/tongas are not permitted on this road.",
                "इस सड़क पर तांगे या घोड़ागाड़ी का प्रवेश वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_MOTOR_VEHICLES,
            type = SignType.MANDATORY,
            name = LocalizedText("Motor Vehicles Prohibited", "मोटर वाहन वर्जित"),
            description = LocalizedText(
                "Entry of motor vehicles (cars, motorcycles) is prohibited in this pedestrian/heritage zone.",
                "इस क्षेत्र में कार व मोटरसाइकिल जैसे मोटर वाहनों का प्रवेश वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_ALL_MOTOR_VEHICLES,
            type = SignType.MANDATORY,
            name = LocalizedText("Vehicles Prohibited Both Directions", "दोनों दिशाओं में वाहन वर्जित"),
            description = LocalizedText(
                "An empty red-bordered white circle prohibits all vehicles in both directions.",
                "खाली लाल किनारे वाला सफेद गोला दोनों दिशाओं में सभी वाहनों का प्रवेश वर्जित करता है।"
            )
        ),
        RoadSign(
            id = RoadSignId.WIDTH_LIMIT_2M,
            type = SignType.MANDATORY,
            name = LocalizedText("Width Limit 2 m", "चौड़ाई सीमा 2 मीटर"),
            description = LocalizedText(
                "Vehicles wider than 2 metres (including load) must not enter.",
                "2 मीटर से अधिक चौड़े वाहनों का प्रवेश वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.HEIGHT_LIMIT_3_5M,
            type = SignType.MANDATORY,
            name = LocalizedText("Height Limit 3.5 m", "ऊँचाई सीमा 3.5 मीटर"),
            description = LocalizedText(
                "Vehicles taller than 3.5 metres cannot pass under the bridge/overhead structure ahead.",
                "3.5 मीटर से अधिक ऊँचे वाहनों का प्रवेश वर्जित है (नीचा पुल/संरचना)।"
            )
        ),
        RoadSign(
            id = RoadSignId.LENGTH_LIMIT_10M,
            type = SignType.MANDATORY,
            name = LocalizedText("Length Limit 10 m", "लंबाई सीमा 10 मीटर"),
            description = LocalizedText(
                "Vehicles or combinations longer than 10 metres are prohibited on this road.",
                "10 मीटर से अधिक लंबे वाहनों का प्रवेश वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.LOAD_LIMIT_5T,
            type = SignType.MANDATORY,
            name = LocalizedText("Load Limit 5 Tonnes", "भार सीमा 5 टन"),
            description = LocalizedText(
                "Vehicles with total laden weight exceeding 5 tonnes are not permitted.",
                "कुल भार 5 टन से अधिक होने पर वाहन का प्रवेश वर्जित है।"
            )
        ),
        RoadSign(
            id = RoadSignId.AXLE_LOAD_LIMIT_4T,
            type = SignType.MANDATORY,
            name = LocalizedText("Axle Load Limit 4 Tonnes", "एक्सल भार सीमा 4 टन"),
            description = LocalizedText(
                "Restricts vehicles whose single-axle load exceeds 4 tonnes to protect the road/bridge.",
                "सड़क या पुल की सुरक्षा हेतु 4 टन से अधिक एक्सल भार वाले वाहन वर्जित हैं।"
            )
        ),

        // ==================== CAUTIONARY (+18 -> 43 total) ====================
        RoadSign(
            id = RoadSignId.GUARDED_LEVEL_CROSSING,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Guarded Level Crossing", "मानवयुक्त रेलवे क्रॉसिंग"),
            description = LocalizedText(
                "Gate/barrier-controlled railway crossing ahead. Slow down and obey the gatekeeper/signals.",
                "आगे फाटक वाली रेलवे क्रॉसिंग है। गति धीमी करें और फाटक व सिग्नल का पालन करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.UNGUARDED_LEVEL_CROSSING,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Unguarded Level Crossing", "मानवरहित रेलवे क्रॉसिंग"),
            description = LocalizedText(
                "Unmanned railway crossing ahead. Stop safely, look both ways, and listen for trains before crossing.",
                "आगे बिना फाटक की रेलवे क्रॉसिंग है। रुकें, दोनों ओर देखें व सुनें, फिर पार करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.DANGEROUS_DIP,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Dangerous Dip", "खतरनाक ढलान/गड्ढा"),
            description = LocalizedText(
                "Deep depression in the road surface ahead. Slow down to maintain control.",
                "आगे सड़क में गहरा ढलान या गड्ढा है। नियंत्रण बनाए रखने हेतु गति धीमी करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.LOOSE_GRAVEL,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Loose Gravel", "बिखरी गिट्टी/बजरी"),
            description = LocalizedText(
                "Loose stones on the road can reduce grip or fly up. Slow down and increase following distance.",
                "सड़क पर बिखरी गिट्टी से फिसलन हो सकती है। गति धीमी करें और दूरी बढ़ाएँ।"
            )
        ),
        RoadSign(
            id = RoadSignId.BARRIER_AHEAD,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Barrier Ahead", "आगे अवरोध/बैरियर"),
            description = LocalizedText(
                "Toll plaza, check-post, or security barrier ahead. Be prepared to stop.",
                "आगे टोल, चेकपोस्ट या बैरियर है। रुकने के लिए तैयार रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.FERRY,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Ferry Ahead", "आगे नौका घाट/फेरी"),
            description = LocalizedText(
                "Road leads to a ferry crossing over a river or water body.",
                "आगे नदी या जलाशय पार करने हेतु नौका (फेरी) घाट है।"
            )
        ),
        RoadSign(
            id = RoadSignId.QUAY_SIDE_RIVER_BANK,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Quay Side / River Bank", "नदी किनारा/घाट"),
            description = LocalizedText(
                "Road approaches an unprotected river bank or waterfront; drive slowly.",
                "आगे नदी का खुला किनारा या घाट है; सावधानी से धीरे चलें।"
            )
        ),
        RoadSign(
            id = RoadSignId.OVERHEAD_CABLE,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Overhead Cable", "ऊपर बिजली की तार"),
            description = LocalizedText(
                "Low overhead electrical cable ahead. Tall vehicles must exercise extreme caution.",
                "आगे ऊपर कम ऊँचाई पर बिजली के तार हैं; ऊँचे वाहन सावधानी बरतें।"
            )
        ),
        RoadSign(
            id = RoadSignId.MAJOR_ROAD_AHEAD,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Major Road Ahead", "आगे मुख्य सड़क"),
            description = LocalizedText(
                "You are entering a major priority road from a minor road; yield to main-road traffic.",
                "आप छोटी सड़क से मुख्य सड़क पर प्रवेश कर रहे हैं; मुख्य सड़क के वाहनों को प्राथमिकता दें।"
            )
        ),
        RoadSign(
            id = RoadSignId.STAGGERED_INTERSECTION_LEFT,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Staggered Intersection (Left-Right)", "विषम चौराहा (बाएँ-दाएँ)"),
            description = LocalizedText(
                "Two offset side roads join the main road slightly apart, left first then right.",
                "मुख्य सड़क से थोड़ी दूरी पर पहले बाएँ और फिर दाएँ से दो सड़कें मिलती हैं।"
            )
        ),
        RoadSign(
            id = RoadSignId.STAGGERED_INTERSECTION_RIGHT,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Staggered Intersection (Right-Left)", "विषम चौराहा (दाएँ-बाएँ)"),
            description = LocalizedText(
                "Two offset side roads join the main road slightly apart, right first then left.",
                "मुख्य सड़क से थोड़ी दूरी पर पहले दाएँ और फिर बाएँ से दो सड़कें मिलती हैं।"
            )
        ),
        RoadSign(
            id = RoadSignId.GAP_IN_MEDIAN,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Gap in Median", "डिवाइडर में कट"),
            description = LocalizedText(
                "An opening in the central divider allows U-turns or crossing traffic. Stay alert.",
                "बीच के डिवाइडर में कट है जहाँ से वाहन मुड़ सकते हैं। सावधान रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.TWO_WAY_OPERATION,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Two-Way Traffic Ahead", "आगे दो-तरफ़ा यातायात"),
            description = LocalizedText(
                "A one-way road transitions back to two-way traffic; keep left and expect oncoming vehicles.",
                "एकतरफ़ा सड़क अब दो-तरफ़ा हो रही है; बाईं ओर रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.CROSS_TWO_WAY_TRAFFIC,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Two-Way Traffic Crosses One-Way", "आगे दो-तरफ़ा क्रॉस यातायात"),
            description = LocalizedText(
                "You are on a one-way road approaching a road with two-way crossing traffic.",
                "आप एकतरफ़ा सड़क से दो-तरफ़ा क्रॉस सड़क के पास पहुँच रहे हैं।"
            )
        ),
        RoadSign(
            id = RoadSignId.ROUGH_ROAD,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Rough / Uneven Road", "खराब / ऊबड़-खाबड़ सड़क"),
            description = LocalizedText(
                "Damaged or uneven road surface ahead. Reduce speed to protect suspension and control.",
                "आगे सड़क खराब या ऊबड़-खाबड़ है। गति कम रखें।"
            )
        ),
        RoadSign(
            id = RoadSignId.CYCLE_CROSSING,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Cycle Crossing", "साइकिल क्रॉसिंग"),
            description = LocalizedText(
                "Cyclists may cross the road ahead; slow down and yield safely.",
                "आगे साइकिल सवार सड़क पार कर सकते हैं; धीरे चलें।"
            )
        ),
        RoadSign(
            id = RoadSignId.WILD_ANIMALS,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Wild Animals Ahead", "आगे वन्यजीव क्षेत्र"),
            description = LocalizedText(
                "Forest or wildlife corridor ahead. Slow down, avoid honking, and watch closely at dusk/night.",
                "आगे वन्यजीव क्षेत्र है। गति कम रखें, हॉर्न न बजाएँ और रात में विशेष सतर्क रहें।"
            )
        ),
        RoadSign(
            id = RoadSignId.RUMBLE_STRIP,
            type = SignType.CAUTIONARY,
            name = LocalizedText("Rumble Strip Ahead", "आगे रंबल स्ट्रिप"),
            description = LocalizedText(
                "Series of raised strips on the road to alert drivers to slow down ahead of a hazard or toll.",
                "गति कम करने की चेतावनी देने वाली उभरी पट्टियाँ आगे हैं।"
            )
        ),

        // ==================== INFORMATORY (+12 -> 23 total) ====================
        RoadSign(
            id = RoadSignId.BUS_STOP,
            type = SignType.INFORMATORY,
            name = LocalizedText("Bus Stop", "बस स्टॉप"),
            description = LocalizedText(
                "Designated stop for public buses. Do not park here; watch for alighting passengers.",
                "सार्वजनिक बसों के रुकने का निर्धारित स्थान। यहाँ पार्किंग न करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.TAXI_STAND,
            type = SignType.INFORMATORY,
            name = LocalizedText("Taxi Stand", "टैक्सी स्टैंड"),
            description = LocalizedText(
                "Designated stand where taxis may wait for passengers.",
                "टैक्सियों के खड़ा होने का निर्धारित स्थान।"
            )
        ),
        RoadSign(
            id = RoadSignId.AUTO_RICKSHAW_STAND,
            type = SignType.INFORMATORY,
            name = LocalizedText("Auto-Rickshaw Stand", "ऑटो-रिक्शा स्टैंड"),
            description = LocalizedText(
                "Designated parking/pickup stand for auto-rickshaws.",
                "ऑटो-रिक्शा के लिए निर्धारित स्टैंड।"
            )
        ),
        RoadSign(
            id = RoadSignId.PARKING_CAR,
            type = SignType.INFORMATORY,
            name = LocalizedText("Car Parking", "कार पार्किंग"),
            description = LocalizedText(
                "Designated parking bay specifically for cars/four-wheelers.",
                "कार व चारपहिया वाहनों के लिए निर्धारित पार्किंग स्थल।"
            )
        ),
        RoadSign(
            id = RoadSignId.PARKING_BOTH_SIDES,
            type = SignType.INFORMATORY,
            name = LocalizedText("Parking Both Sides", "दोनों ओर पार्किंग"),
            description = LocalizedText(
                "Parking is permitted on both sides of the street/zone.",
                "सड़क या स्थान के दोनों ओर पार्किंग की अनुमति है।"
            )
        ),
        RoadSign(
            id = RoadSignId.PEDESTRIAN_SUBWAY,
            type = SignType.INFORMATORY,
            name = LocalizedText("Pedestrian Subway", "पैदल सबवे (अंडरपास)"),
            description = LocalizedText(
                "Underground walkway available for pedestrians to cross the road safely.",
                "पैदल यात्रियों के सुरक्षित पार करने के लिए भूमिगत मार्ग।"
            )
        ),
        RoadSign(
            id = RoadSignId.FOOT_OVER_BRIDGE,
            type = SignType.INFORMATORY,
            name = LocalizedText("Foot Over Bridge", "फुट ओवर ब्रिज"),
            description = LocalizedText(
                "Elevated pedestrian bridge provided for safe road crossing.",
                "पैदल यात्रियों के सुरक्षित पार करने के लिए ऊपरी पुल।"
            )
        ),
        RoadSign(
            id = RoadSignId.PUBLIC_TOILET,
            type = SignType.INFORMATORY,
            name = LocalizedText("Public Toilet", "सार्वजनिक शौचालय"),
            description = LocalizedText(
                "Indicates public restroom facilities nearby.",
                "पास में सार्वजनिक शौचालय की सुविधा उपलब्ध है।"
            )
        ),
        RoadSign(
            id = RoadSignId.REPAIR_FACILITY,
            type = SignType.INFORMATORY,
            name = LocalizedText("Repair Facility / Mechanic", "वाहन मरम्मत केंद्र"),
            description = LocalizedText(
                "Indicates a motor repair workshop or garage ahead.",
                "आगे या पास में वाहन मरम्मत (मैकेनिक) की सुविधा उपलब्ध है।"
            )
        ),
        RoadSign(
            id = RoadSignId.NO_THROUGH_SIDE_ROAD,
            type = SignType.INFORMATORY,
            name = LocalizedText("No Through Side Road", "बंद सहायक सड़क"),
            description = LocalizedText(
                "The side road branching off ahead is a dead end with no through exit.",
                "आगे निकलने वाली सहायक सड़क बंद रास्ता है।"
            )
        ),
        RoadSign(
            id = RoadSignId.FLOOD_GAUGE,
            type = SignType.INFORMATORY,
            name = LocalizedText("Flood Gauge / Water Depth", "बाढ़ जल स्तर मापक"),
            description = LocalizedText(
                "Marks water depth at low-lying crossings during heavy rain/floods. Do not cross if unsafe.",
                "बारिश/बाढ़ में पानी की गहराई दर्शाने वाला संकेतक। असुरक्षित होने पर पार न करें।"
            )
        ),
        RoadSign(
            id = RoadSignId.EMERGENCY_SOS,
            type = SignType.INFORMATORY,
            name = LocalizedText("Emergency Call Box (SOS)", "आपातकालीन कॉल बॉक्स (SOS)"),
            description = LocalizedText(
                "Highway emergency telephone/SOS booth available for accidents or breakdowns.",
                "दुर्घटना या वाहन खराब होने पर सहायता हेतु हाईवे SOS कॉल बॉक्स उपलब्ध है।"
            )
        )
    )
}
