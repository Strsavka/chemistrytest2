package com.example.chemistrytest;

import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class NoteActivity extends AppCompatActivity {

    private WebView webView;
    private String topicId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);

        topicId = getIntent().getStringExtra("topic_id");

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(getTopicTitle());

        webView = findViewById(R.id.webViewNote);
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);
        webView.loadDataWithBaseURL(null, getNoteContent(), "text/html", "UTF-8", null);
    }

    private String getTopicTitle() {
        switch (topicId) {
            case "block1": return "Вещество";
            case "block2": return "Химическая реакция";
            case "block3": return "Неорганическая химия";
            case "block4": return "Методы познания";
            default: return "Конспект";
        }
    }

    private String getNoteContent() {
        switch (topicId) {
            case "block1": return getBlock1Content();
            case "block2": return getBlock2Content();
            case "block3": return getBlock3Content();
            case "block4": return getBlock4Content();
            default: return "<h1>Конспект не найден</h1>";
        }
    }

    private String getBlock1Content() {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "<meta charset='UTF-8'>\n" +
                "<meta name='viewport' content='width=device-width, initial-scale=1.0'>\n" +
                "<style>\n" +
                "body { font-family: -apple-system, Roboto, sans-serif; padding: 20px; background-color: #f5f5f5; }\n" +
                "h1 { color: #4A90E2; font-size: 24px; border-left: 4px solid #4A90E2; padding-left: 15px; }\n" +
                "h2 { color: #2C3E50; font-size: 20px; margin-top: 25px; }\n" +
                "h3 { color: #27ae60; font-size: 18px; }\n" +
                ".card { background: white; border-radius: 12px; padding: 16px; margin: 12px 0; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }\n" +
                "table { width: 100%; border-collapse: collapse; margin: 15px 0; }\n" +
                "th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n" +
                "th { background-color: #4A90E2; color: white; }\n" +
                ".highlight { background-color: #e8f4fd; padding: 10px; border-radius: 8px; }\n" +
                "ul { line-height: 1.6; }\n" +
                "</style>\n" +
                "</head>\n" +
                "<body>\n" +
                "<h1>📗 БЛОК 1: ВЕЩЕСТВО</h1>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>⚛️ Строение атома</h2>\n" +
                "<p>Атом состоит из ядра (протоны + нейтроны) и электронных оболочек.</p>\n" +
                "<ul>\n" +
                "<li>Электроны располагаются на энергетических уровнях (K, L, M, N...)</li>\n" +
                "<li>Первые 20 элементов: заполнение оболочек идёт по правилу 2n²</li>\n" +
                "<li><strong>Пример:</strong> Na (1s² 2s² 2p⁶ 3s¹) — 3 электронных уровня</li>\n" +
                "</ul>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>📊 Периодический закон Д.И. Менделеева</h2>\n" +
                "<ul>\n" +
                "<li>Свойства элементов зависят от заряда ядра и строения электронных оболочек</li>\n" +
                "<li><strong>Периоды</strong> (горизонтальные строки) — изменение свойств от металлов к неметаллам</li>\n" +
                "<li><strong>Группы</strong> (вертикальные столбцы) — сходные свойства из-за одинакового числа электронов на внешнем уровне</li>\n" +
                "</ul>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>🔗 Виды химической связи</h2>\n" +
                "<ul>\n" +
                "<li><strong>Ковалентная</strong> — общие электронные пары (полярная и неполярная)</li>\n" +
                "<li><strong>Ионная</strong> — электростатическое притяжение между ионами (металл + неметалл)</li>\n" +
                "<li><strong>Металлическая</strong> — обобществленные электроны в кристаллической решётке</li>\n" +
                "</ul>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>🧪 Классификация неорганических веществ</h2>\n" +
                "<table>\n" +
                "<tr><th>Класс</th><th>Формула</th><th>Примеры</th></tr>\n" +
                "<tr><td>Оксиды</td><td>ЭхОу</td><td>CO₂, CaO, Al₂O₃</td></tr>\n" +
                "<tr><td>Кислоты</td><td>Hn(Ac)</td><td>HCl, H₂SO₄, HNO₃</td></tr>\n" +
                "<tr><td>Основания</td><td>M(OH)n</td><td>NaOH, Ca(OH)₂, Fe(OH)₃</td></tr>\n" +
                "<tr><td>Соли</td><td>M(Ac)</td><td>NaCl, CaCO₃, CuSO₄</td></tr>\n" +
                "</table>\n" +
                "</div>\n" +
                "</body>\n" +
                "</html>";
    }

    private String getBlock2Content() {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "<meta charset='UTF-8'>\n" +
                "<meta name='viewport' content='width=device-width, initial-scale=1.0'>\n" +
                "<style>\n" +
                "body { font-family: -apple-system, Roboto, sans-serif; padding: 20px; background-color: #f5f5f5; }\n" +
                "h1 { color: #4A90E2; font-size: 24px; border-left: 4px solid #4A90E2; padding-left: 15px; }\n" +
                "h2 { color: #2C3E50; font-size: 20px; margin-top: 25px; }\n" +
                ".card { background: white; border-radius: 12px; padding: 16px; margin: 12px 0; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }\n" +
                "table { width: 100%; border-collapse: collapse; margin: 15px 0; }\n" +
                "th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n" +
                "th { background-color: #4A90E2; color: white; }\n" +
                ".highlight { background-color: #e8f4fd; padding: 10px; border-radius: 8px; }\n" +
                "ul { line-height: 1.6; }\n" +
                "</style>\n" +
                "</head>\n" +
                "<body>\n" +
                "<h1>⚡ БЛОК 2: ХИМИЧЕСКАЯ РЕАКЦИЯ</h1>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>📋 Типы химических реакций</h2>\n" +
                "<table>\n" +
                "<tr><th>Признак классификации</th><th>Типы</th></tr>\n" +
                "<tr><td>По числу и составу</td><td>Соединения, разложения, замещения, обмена</td></tr>\n" +
                "<tr><td>По тепловому эффекту</td><td>Экзотермические (+Q), эндотермические (–Q)</td></tr>\n" +
                "<tr><td>По направлению</td><td>Обратимые (↔), необратимые (→)</td></tr>\n" +
                "<tr><td>По изменению с.о.</td><td>ОВР, неОВР</td></tr>\n" +
                "</table>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>💧 Теория электролитической диссоциации (ТЭД)</h2>\n" +
                "<ul>\n" +
                "<li>Электролиты — вещества, распадающиеся на ионы в растворе</li>\n" +
                "<li><strong>Сильные электролиты:</strong> почти все соли, сильные кислоты, щёлочи</li>\n" +
                "<li><strong>Слабые электролиты:</strong> вода, слабые кислоты, слабые основания</li>\n" +
                "</ul>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>🔄 Реакции ионного обмена идут до конца, если образуется:</h2>\n" +
                "<ul>\n" +
                "<li>Осадок ↓ (нерастворимое вещество)</li>\n" +
                "<li>Газ ↑</li>\n" +
                "<li>Слабый электролит (например, H₂O)</li>\n" +
                "</ul>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>⚡ Окислительно-восстановительные реакции (ОВР)</h2>\n" +
                "<ul>\n" +
                "<li><strong>Окислитель</strong> — принимает электроны, восстанавливается (с.о. ↓)</li>\n" +
                "<li><strong>Восстановитель</strong> — отдаёт электроны, окисляется (с.о. ↑)</li>\n" +
                "<li>Типы ОВР: межмолекулярные, внутримолекулярные, диспропорционирования</li>\n" +
                "</ul>\n" +
                "<div class='highlight'>\n" +
                "<strong>Пример:</strong> 2H₂ + O₂ = 2H₂O<br>\n" +
                "H₂ — восстановитель (0 → +1), O₂ — окислитель (0 → -2)\n" +
                "</div>\n" +
                "</div>\n" +
                "</body>\n" +
                "</html>";
    }

    private String getBlock3Content() {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "<meta charset='UTF-8'>\n" +
                "<meta name='viewport' content='width=device-width, initial-scale=1.0'>\n" +
                "<style>\n" +
                "body { font-family: -apple-system, Roboto, sans-serif; padding: 20px; background-color: #f5f5f5; }\n" +
                "h1 { color: #4A90E2; font-size: 24px; border-left: 4px solid #4A90E2; padding-left: 15px; }\n" +
                "h2 { color: #2C3E50; font-size: 20px; margin-top: 25px; }\n" +
                ".card { background: white; border-radius: 12px; padding: 16px; margin: 12px 0; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }\n" +
                "table { width: 100%; border-collapse: collapse; margin: 15px 0; }\n" +
                "th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n" +
                "th { background-color: #4A90E2; color: white; }\n" +
                "ul { line-height: 1.6; }\n" +
                "</style>\n" +
                "</head>\n" +
                "<body>\n" +
                "<h1>🧪 БЛОК 3: НЕОРГАНИЧЕСКАЯ ХИМИЯ</h1>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>🔩 Химические свойства металлов</h2>\n" +
                "<ul>\n" +
                "<li><strong>Щелочные (Li, Na, K)</strong> — активно реагируют с водой → щёлочь + H₂</li>\n" +
                "<li><strong>Щелочноземельные (Ca, Mg)</strong> — реагируют с водой, но менее активно</li>\n" +
                "<li><strong>Алюминий (Al)</strong> — амфотерный металл, покрыт оксидной плёнкой</li>\n" +
                "<li><strong>Железо (Fe)</strong> — степени окисления +2 и +3, реагирует с кислотами</li>\n" +
                "</ul>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>💨 Химические свойства неметаллов</h2>\n" +
                "<ul>\n" +
                "<li><strong>Водород (H₂)</strong> — легчайший газ, восстановитель</li>\n" +
                "<li><strong>Кислород (O₂)</strong> — поддерживает горение, окислитель</li>\n" +
                "<li><strong>Галогены (Cl₂, Br₂)</strong> — сильные окислители</li>\n" +
                "<li><strong>Сера (S)</strong> — степени окисления -2, +4, +6</li>\n" +
                "<li><strong>Азот (N₂)</strong> — инертен, но соединения активны</li>\n" +
                "<li><strong>Углерод (C)</strong> — алмаз, графит; степени окисления -4, +4</li>\n" +
                "</ul>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>🔗 Генетическая связь классов веществ</h2>\n" +
                "<div class='highlight'>\n" +
                "Металл → Основной оксид → Основание → Соль<br><br>\n" +
                "Неметалл → Кислотный оксид → Кислота → Соль\n" +
                "</div>\n" +
                "</div>\n" +
                "</body>\n" +
                "</html>";
    }

    private String getBlock4Content() {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "<meta charset='UTF-8'>\n" +
                "<meta name='viewport' content='width=device-width, initial-scale=1.0'>\n" +
                "<style>\n" +
                "body { font-family: -apple-system, Roboto, sans-serif; padding: 20px; background-color: #f5f5f5; }\n" +
                "h1 { color: #4A90E2; font-size: 24px; border-left: 4px solid #4A90E2; padding-left: 15px; }\n" +
                "h2 { color: #2C3E50; font-size: 20px; margin-top: 25px; }\n" +
                ".card { background: white; border-radius: 12px; padding: 16px; margin: 12px 0; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }\n" +
                "table { width: 100%; border-collapse: collapse; margin: 15px 0; }\n" +
                "th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n" +
                "th { background-color: #4A90E2; color: white; }\n" +
                "ul { line-height: 1.6; }\n" +
                ".highlight { background-color: #e8f4fd; padding: 10px; border-radius: 8px; }\n" +
                "</style>\n" +
                "</head>\n" +
                "<body>\n" +
                "<h1>🔬 БЛОК 4: МЕТОДЫ ПОЗНАНИЯ</h1>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>🧪 Качественные реакции на ионы</h2>\n" +
                "<table>\n" +
                "<tr><th>Ион</th><th>Реактив</th><th>Признак</th></tr>\n" +
                "<tr><td>Cl⁻</td><td>AgNO₃</td><td>Белый осадок AgCl</td></tr>\n" +
                "<tr><td>SO₄²⁻</td><td>BaCl₂</td><td>Белый осадок BaSO₄</td></tr>\n" +
                "<tr><td>CO₃²⁻</td><td>HCl</td><td>Выделение CO₂ (газ)</td></tr>\n" +
                "<tr><td>NH₄⁺</td><td>NaOH (нагрев)</td><td>Запах аммиака</td></tr>\n" +
                "</table>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>💨 Качественные реакции на газы</h2>\n" +
                "<table>\n" +
                "<tr><th>Газ</th><th>Реакция</th><th>Признак</th></tr>\n" +
                "<tr><td>O₂</td><td>Тлеющая лучинка</td><td>Вспыхивает</td></tr>\n" +
                "<tr><td>H₂</td><td>Горящая лучинка</td><td>Хлопок</td></tr>\n" +
                "<tr><td>CO₂</td><td>Известковая вода</td><td>Помутнение</td></tr>\n" +
                "</table>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>🥼 Правила работы в лаборатории</h2>\n" +
                "<ul>\n" +
                "<li>Работать в защитных очках и халате</li>\n" +
                "<li>Кислоты добавлять в воду, не наоборот!</li>\n" +
                "<li>Вещества не пробовать на вкус и не нюхать напрямую</li>\n" +
                "<li>Использовать вытяжной шкаф для ядовитых веществ</li>\n" +
                "</ul>\n" +
                "</div>\n" +
                "\n" +
                "<div class='card'>\n" +
                "<h2>📐 Расчётные задачи</h2>\n" +
                "<ul>\n" +
                "<li><strong>Массовая доля элемента:</strong> ω = (n·Ar) / Mr</li>\n" +
                "<li><strong>Массовая доля вещества в растворе:</strong> ω = m(в-ва) / m(р-ра) · 100%</li>\n" +
                "<li><strong>Вычисления по уравнениям:</strong> по закону сохранения массы</li>\n" +
                "</ul>\n" +
                "<div class='highlight'>\n" +
                "<strong>Пример:</strong> Вычислить массовую долю кислорода в H₂O<br>\n" +
                "Mr(H₂O) = 2 + 16 = 18; ω(O) = 16/18 × 100% = 88.9%\n" +
                "</div>\n" +
                "</div>\n" +
                "</body>\n" +
                "</html>";
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}