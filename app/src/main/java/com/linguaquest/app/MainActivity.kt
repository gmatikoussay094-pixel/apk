package com.linguaquest.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private var xp = 0
    private var lessonDone = false
    private lateinit var root: LinearLayout
    private lateinit var stats: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        xp = getPreferences(MODE_PRIVATE).getInt("xp", 0)
        lessonDone = getPreferences(MODE_PRIVATE).getBoolean("lesson", false)
        showHome()
    }

    private fun base(title: String): LinearLayout {
        val scroll = ScrollView(this)
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 34, 28, 32)
            setBackgroundColor(Color.rgb(12, 18, 38))
        }
        scroll.addView(root)
        setContentView(scroll)
        addText(title, 30, Color.WHITE, true)
        stats = addText("⭐ $xp XP   •   المستوى ${1 + xp / 50}", 16, Color.rgb(174, 193, 255))
        return root
    }

    private fun addText(value: String, size: Int, color: Int, bold: Boolean = false): TextView {
        val view = TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(0, 12, 0, 12)
        }
        root.addView(view)
        return view
    }

    private fun button(label: String, action: () -> Unit) {
        val b = Button(this).apply {
            text = label
            isAllCaps = false
            textSize = 16f
            setOnClickListener { action() }
        }
        root.addView(b, LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, 8, 0, 8) })
    }

    private fun award(points: Int) {
        xp += points
        getPreferences(MODE_PRIVATE).edit().putInt("xp", xp).apply()
        Toast.makeText(this, "+$points XP", Toast.LENGTH_SHORT).show()
        showHome()
    }

    private fun showHome() {
        base("LINGUA QUEST")
        addText("تعلّم اللغات عبر المهمّات والتحديات", 17, Color.LTGRAY)
        addText("اختر أكاديميتك", 21, Color.WHITE, true)
        listOf("🇬🇧 English Academy", "🇫🇷 French Academy", "🇪🇸 Spanish Academy", "🇩🇪 German Academy",
            "🇮🇹 Italian Academy", "🇯🇵 Japanese Academy", "🇹🇷 Turkish Academy", "🇸🇦 العربية").forEach {
            button(it) { showLesson(it) }
        }
        addText("عالم المهمّات", 21, Color.WHITE, true)
        button("🧩 ألغاز الكلمات") { showPuzzle() }
        button("🤖 تحدّي QuestBot") { showBot() }
        addText("تقدّمك محفوظ على هذا الجهاز دون تسجيل دخول.", 13, Color.LTGRAY)
    }

    private fun showLesson(language: String) {
        base(language)
        addText("الدرس 1: كلمات أساسية", 22, Color.WHITE, true)
        addText("Hello = مرحباً\nThank you = شكراً\nPlease = من فضلك\nGoodbye = إلى اللقاء", 19, Color.WHITE)
        addText("اقرأ الكلمات وحاول تذكّر معناها. أكمل الدرس لتحصل على نقاط الخبرة.", 15, Color.LTGRAY)
        button("إكمال الدرس +20 XP") {
            getPreferences(MODE_PRIVATE).edit().putBoolean("lesson", true).apply()
            award(20)
        }
        button("رجوع") { showHome() }
    }

    private fun showPuzzle() {
        base("ألغاز الكلمات")
        addText("رتّب الحروف لتكوين كلمة تعني «كتاب» بالإنجليزية:", 18, Color.WHITE)
        addText("K  O  O  B", 28, Color.rgb(255, 210, 90), true)
        button("BOOK") { award(10) }
        button("رجوع") { showHome() }
    }

    private fun showBot() {
        base("تحدّي QuestBot")
        addText("QuestBot: اكتب في ذهنك الترجمة الصحيحة، ثم اختر الإجابة.", 17, Color.WHITE)
        addText("What does «Good morning» mean?", 20, Color.WHITE, true)
        button("صباح الخير") { award(15) }
        button("تصبح على خير") { Toast.makeText(this, "حاول مرة أخرى", Toast.LENGTH_SHORT).show() }
        button("رجوع") { showHome() }
    }
}
