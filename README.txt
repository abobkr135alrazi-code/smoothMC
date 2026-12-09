SmoothMC - مود Fabric لـ Minecraft 26.2

المتطلبات: JDK 25 + Gradle 9.x (أو wrapper من قالب Fabric الرسمي)

البناء:
  1) ثبّت JDK 25
  2) داخل المجلد نفّذ:  gradle build      (أو ./gradlew build إن أضفت wrapper)
  3) الملف الناتج: build/libs/smoothmc-1.0.0.jar  (لا تستخدم ملف -sources)
  4) ضعه في .minecraft/mods مع Fabric API

ماذا يفعل: عند أول تشغيل فقط يضبط مسافة الرسم 10، المحاكاة 8،
مسافة الكيانات 75%، الجسيمات Decreased، وتمزيج البيوم 1.
المود لا يغيّر الأداء بنفسه بعد ذلك، استخدمه مع Sodium وLithium وغيرها.
