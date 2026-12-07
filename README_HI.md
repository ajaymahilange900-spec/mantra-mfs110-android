# Mantra L1 Device Manager — Android starter app

यह Android Studio project एक शुरुआती installable-app source है। इसमें device status, version check, official download portal, update/reinstall और reset help के UI दिए गए हैं।

## APK बनाने के लिए
1. PC पर Android Studio install करें।
2. ZIP extract करें।
3. Android Studio > Open > extracted `MantraMFS110_Android_App` folder चुनें।
4. Gradle sync पूरा होने दें।
5. Build > Build Bundle(s) / APK(s) > Build APK(s) चुनें।
6. APK आमतौर पर `app/build/outputs/apk/debug/app-debug.apk` में मिलेगा।
7. APK अपने Android फोन में भेजकर install करें। फोन में “Install unknown apps” की अनुमति देनी पड़ सकती है।

## जरूरी सीमा
यह अभी UI + official download portal launcher है; यह वास्तविक MFS110 L1 device detect नहीं करता, framework version नहीं पढ़ता, firmware flash नहीं करता और reset नहीं करता। इसके लिए Mantra का अधिकृत Android SDK/RD Service API और reset/update documentation चाहिए। RD Service, framework और firmware अलग चीजें हैं। केवल Mantra के signed/approved package और process का उपयोग करें।

## Official portal
https://download.mantratecapp.com/
