package com.example.chemistrytest;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.chemistrytest.adapters.TestAdapter;
import com.example.chemistrytest.models.Question;
import com.example.chemistrytest.models.Test;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class TestListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TestAdapter adapter;
    private List<Test> tests;
    private boolean showMyTests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test_list);

        showMyTests = getIntent().getBooleanExtra("show_my_tests", false);

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(showMyTests ? "Мои тесты" : "Доступные тесты");
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initViews();
        loadTests();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerViewTests);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        tests = new ArrayList<>();
        adapter = new TestAdapter(tests, new TestAdapter.OnTestClickListener() {
            @Override
            public void onTestClick(Test test) {
                Intent intent = new Intent(TestListActivity.this, TakeTestActivity.class);
                intent.putExtra("test", test);
                startActivity(intent);
            }

            @Override
            public void onTestDelete(Test test, int position) {
                showDeleteConfirmationDialog(test, position);
            }
        }, showMyTests);

        recyclerView.setAdapter(adapter);
    }

    private void showDeleteConfirmationDialog(Test test, int position) {
        new AlertDialog.Builder(this)
                .setTitle("Удаление теста")
                .setMessage("Вы уверены, что хотите удалить тест \"" + test.getTitle() + "\"?")
                .setPositiveButton("Удалить", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        deleteTest(position);
                    }
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void deleteTest(int position) {
        tests.remove(position);
        saveTestsToPreferences();
        adapter.notifyItemRemoved(position);
        adapter.notifyItemRangeChanged(position, tests.size());
        Toast.makeText(this, "Тест успешно удален", Toast.LENGTH_SHORT).show();

        if (tests.isEmpty()) {
            Toast.makeText(this, "У вас пока нет созданных тестов", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void saveTestsToPreferences() {
        SharedPreferences prefs = getSharedPreferences("MyTests", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = gson.toJson(tests);
        prefs.edit().putString("tests", json).apply();
    }

    private void loadTests() {
        if (showMyTests) {
            loadMyTests();
        } else {
            loadDefaultTests();
        }
    }

    private void loadDefaultTests() {
        tests.clear();

        // Блок 1: Вещество (20 вопросов)
        tests.add(createBlock1Test());

        // Блок 2: Химическая реакция (20 вопросов)
        tests.add(createBlock2Test());

        // Блок 3: Неорганическая химия (20 вопросов)
        tests.add(createBlock3Test());

        // Блок 4: Методы познания (20 вопросов)
        tests.add(createBlock4Test());

        adapter.notifyDataSetChanged();
    }

    private Test createBlock1Test() {
        List<Question> questions = new ArrayList<>();

        // 1. Строение атома
        questions.add(new Question(
                "Сколько электронов находится на внешнем энергетическом уровне атома натрия (Na)?",
                new String[]{"1", "2", "3", "4"},
                0
        ));

        questions.add(new Question(
                "Какое количество энергетических уровней имеет атом калия (K)?",
                new String[]{"2", "3", "4", "5"},
                2
        ));

        questions.add(new Question(
                "Какой элемент имеет электронную конфигурацию 1s² 2s² 2p⁶ 3s¹?",
                new String[]{"Литий", "Натрий", "Калий", "Магний"},
                1
        ));

        questions.add(new Question(
                "Чему равно максимальное число электронов на третьем энергетическом уровне?",
                new String[]{"8", "18", "32", "2"},
                1
        ));

        // 2. Периодический закон
        questions.add(new Question(
                "Как изменяются металлические свойства в группе сверху вниз?",
                new String[]{"Увеличиваются", "Уменьшаются", "Не изменяются", "Сначала увеличиваются, затем уменьшаются"},
                0
        ));

        questions.add(new Question(
                "Как изменяется электроотрицательность в периоде слева направо?",
                new String[]{"Увеличивается", "Уменьшается", "Не изменяется", "Сначала увеличивается, затем уменьшается"},
                0
        ));

        questions.add(new Question(
                "В каком периоде находится элемент с порядковым номером 20?",
                new String[]{"2", "3", "4", "5"},
                2
        ));

        questions.add(new Question(
                "Сколько групп в периодической системе Менделеева?",
                new String[]{"7", "8", "9", "10"},
                1
        ));

        // 3. Химическая связь
        questions.add(new Question(
                "Какой тип связи характерен для хлорида натрия (NaCl)?",
                new String[]{"Ковалентная неполярная", "Ковалентная полярная", "Ионная", "Металлическая"},
                2
        ));

        questions.add(new Question(
                "Какая связь образуется между атомами с одинаковой электроотрицательностью?",
                new String[]{"Ковалентная неполярная", "Ковалентная полярная", "Ионная", "Металлическая"},
                0
        ));

        questions.add(new Question(
                "Для какого вещества характерна металлическая связь?",
                new String[]{"NaCl", "H₂O", "Fe", "CO₂"},
                2
        ));

        questions.add(new Question(
                "Какая связь возникает за счет обобществления электронов?",
                new String[]{"Ионная", "Ковалентная", "Металлическая", "Водородная"},
                1
        ));

        // 4. Классификация веществ
        questions.add(new Question(
                "К какому классу веществ относится CaO?",
                new String[]{"Кислота", "Основание", "Оксид", "Соль"},
                2
        ));

        questions.add(new Question(
                "Какое вещество является основанием?",
                new String[]{"H₂SO₄", "NaOH", "NaCl", "CO₂"},
                1
        ));

        questions.add(new Question(
                "Формула серной кислоты:",
                new String[]{"H₂S", "H₂SO₃", "H₂SO₄", "HNO₃"},
                2
        ));

        questions.add(new Question(
                "Какое вещество является солью?",
                new String[]{"HCl", "Ca(OH)₂", "CaCO₃", "H₂O"},
                2
        ));

        // 5. Валентность и степень окисления
        questions.add(new Question(
                "Чему равна степень окисления кислорода в воде (H₂O)?",
                new String[]{"0", "-1", "-2", "+2"},
                2
        ));

        questions.add(new Question(
                "Какую валентность проявляет углерод в метане (CH₄)?",
                new String[]{"II", "III", "IV", "I"},
                2
        ));

        questions.add(new Question(
                "Степень окисления водорода в большинстве соединений:",
                new String[]{"-1", "0", "+1", "+2"},
                2
        ));

        questions.add(new Question(
                "Элемент с постоянной степенью окисления +1:",
                new String[]{"Натрий", "Кальций", "Алюминий", "Хлор"},
                0
        ));

        return new Test("📗 Блок 1: Вещество", "Строение атома, периодический закон, химическая связь, классификация веществ (20 вопросов)", questions);
    }

    private Test createBlock2Test() {
        List<Question> questions = new ArrayList<>();

        // 1. Типы реакций
        questions.add(new Question(
                "Реакция CaO + H₂O → Ca(OH)₂ относится к типу:",
                new String[]{"Разложения", "Соединения", "Замещения", "Обмена"},
                1
        ));

        questions.add(new Question(
                "Реакция 2H₂O → 2H₂ + O₂ является:",
                new String[]{"Соединения", "Разложения", "Замещения", "Обмена"},
                1
        ));

        questions.add(new Question(
                "Zn + 2HCl → ZnCl₂ + H₂ - это реакция:",
                new String[]{"Соединения", "Разложения", "Замещения", "Обмена"},
                2
        ));

        questions.add(new Question(
                "Реакция, идущая с выделением тепла, называется:",
                new String[]{"Экзотермической", "Эндотермической", "Каталитической", "Обратимой"},
                0
        ));

        // 2. ТЭД и ионный обмен
        questions.add(new Question(
                "Вещества, распадающиеся на ионы в растворе, называются:",
                new String[]{"Электролиты", "Неэлектролиты", "Катализаторы", "Ингибиторы"},
                0
        ));

        questions.add(new Question(
                "Какое вещество является сильным электролитом?",
                new String[]{"Вода", "Спирт", "NaCl", "Сахар"},
                2
        ));

        questions.add(new Question(
                "Реакция ионного обмена идет до конца, если образуется:",
                new String[]{"Осадок", "Газ", "Слабый электролит", "Все варианты верны"},
                3
        ));

        questions.add(new Question(
                "При смешивании AgNO₃ и NaCl образуется:",
                new String[]{"Газ", "Осадок", "Вода", "Ничего"},
                1
        ));

        // 3. ОВР
        questions.add(new Question(
                "В реакции 2H₂ + O₂ → 2H₂O окислителем является:",
                new String[]{"H₂", "O₂", "H₂O", "Нет окислителя"},
                1
        ));

        questions.add(new Question(
                "Восстановитель в окислительно-восстановительной реакции:",
                new String[]{"Принимает электроны", "Отдает электроны", "Не изменяется", "Соединяется с кислородом"},
                1
        ));

        questions.add(new Question(
                "Степень окисления железа в Fe₂O₃:",
                new String[]{"+2", "+3", "+4", "+6"},
                1
        ));

        questions.add(new Question(
                "В реакции Zn + CuSO₄ → ZnSO₄ + Cu цинк является:",
                new String[]{"Окислителем", "Восстановителем", "Катализатором", "Ингибитором"},
                1
        ));

        // 4. Признаки реакций
        questions.add(new Question(
                "Какое явление не является признаком химической реакции?",
                new String[]{"Изменение цвета", "Выделение газа", "Изменение агрегатного состояния", "Выпадение осадка"},
                2
        ));

        questions.add(new Question(
                "При горении магния наблюдается:",
                new String[]{"Выделение газа", "Яркая вспышка", "Осадок", "Запах"},
                1
        ));

        questions.add(new Question(
                "Признаком реакции между мелом и соляной кислотой является:",
                new String[]{"Осадок", "Выделение газа", "Изменение цвета", "Запах"},
                1
        ));

        // 5. Катализ
        questions.add(new Question(
                "Вещество, ускоряющее химическую реакцию, называется:",
                new String[]{"Ингибитор", "Катализатор", "Окислитель", "Восстановитель"},
                1
        ));

        questions.add(new Question(
                "Какой процесс является каталитическим?",
                new String[]{"Ржавление железа", "Горение угля", "Разложение пероксида водорода в присутствии MnO₂", "Нейтрализация кислоты"},
                2
        ));

        questions.add(new Question(
                "Ферменты - это катализаторы:",
                new String[]{"Неорганические", "Органические", "Металлические", "Кислотные"},
                1
        ));

        questions.add(new Question(
                "Катализатор в реакции:",
                new String[]{"Не расходуется", "Расходуется", "Изменяет состав", "Тормозит реакцию"},
                0
        ));

        questions.add(new Question(
                "Обратимая реакция обозначается знаком:",
                new String[]{"→", "↔", "=", "↓"},
                1
        ));

        return new Test("⚡ Блок 2: Химическая реакция", "Типы реакций, ТЭД, ионный обмен, ОВР (20 вопросов)", questions);
    }

    private Test createBlock3Test() {
        List<Question> questions = new ArrayList<>();

        // 1. Металлы
        questions.add(new Question(
                "Какой металл активно реагирует с водой с образованием щелочи?",
                new String[]{"Железо", "Медь", "Натрий", "Алюминий"},
                2
        ));

        questions.add(new Question(
                "Алюминий не реагирует с водой при комнатной температуре из-за:",
                new String[]{"Низкой активности", "Оксидной пленки", "Высокой плотности", "Малой массы"},
                1
        ));

        questions.add(new Question(
                "Железо может проявлять степени окисления:",
                new String[]{"+1, +2", "+2, +3", "+3, +4", "+1, +3"},
                1
        ));

        questions.add(new Question(
                "Какой металл является самым легким?",
                new String[]{"Алюминий", "Магний", "Литий", "Натрий"},
                2
        ));

        // 2. Неметаллы
        questions.add(new Question(
                "Какой газ поддерживает горение?",
                new String[]{"Водород", "Кислород", "Азот", "Углекислый газ"},
                1
        ));

        questions.add(new Question(
                "Хлор относится к группе:",
                new String[]{"Инертные газы", "Галогены", "Щелочные металлы", "Кислород"},
                1
        ));

        questions.add(new Question(
                "Аллотропные модификации углерода:",
                new String[]{"Алмаз и графит", "Кислород и озон", "Фосфор белый и красный", "Сера ромбическая и моноклинная"},
                0
        ));

        questions.add(new Question(
                "Сера проявляет степень окисления -2 в соединении:",
                new String[]{"SO₂", "SO₃", "H₂S", "H₂SO₄"},
                2
        ));

        // 3. Оксиды
        questions.add(new Question(
                "Основные оксиды образуют:",
                new String[]{"Металлы", "Неметаллы", "Инертные газы", "Все элементы"},
                0
        ));

        questions.add(new Question(
                "Какой оксид является кислотным?",
                new String[]{"Na₂O", "CaO", "CO₂", "CuO"},
                2
        ));

        questions.add(new Question(
                "Амфотерным оксидом является:",
                new String[]{"Al₂O₃", "MgO", "CO₂", "H₂O"},
                0
        ));

        // 4. Кислоты и основания
        questions.add(new Question(
                "Щелочью является:",
                new String[]{"NaOH", "Cu(OH)₂", "Fe(OH)₃", "Al(OH)₃"},
                0
        ));

        questions.add(new Question(
                "Одноосновной кислотой является:",
                new String[]{"H₂SO₄", "H₃PO₄", "HCl", "H₂S"},
                2
        ));

        questions.add(new Question(
                "Гидроксид натрия (NaOH) - это:",
                new String[]{"Нерастворимое основание", "Щелочь", "Кислота", "Соль"},
                1
        ));

        // 5. Соли
        questions.add(new Question(
                "Средняя соль образуется при:",
                new String[]{"Полной замене водорода в кислоте", "Неполной замене водорода", "Взаимодействии основания с кислотой", "Разложении оксида"},
                0
        ));

        questions.add(new Question(
                "Какая соль не растворяется в воде?",
                new String[]{"NaCl", "KNO₃", "BaSO₄", "CuSO₄"},
                2
        ));

        // 6. Генетическая связь
        questions.add(new Question(
                "Какая схема правильно отражает генетическую связь?",
                new String[]{"Металл → оксид → основание → соль", "Металл → соль → оксид → основание", "Оксид → металл → основание", "Основание → металл → соль"},
                0
        ));

        questions.add(new Question(
                "Из оксида кальция можно получить:",
                new String[]{"Соляную кислоту", "Гидроксид кальция", "Серную кислоту", "Водород"},
                1
        ));

        questions.add(new Question(
                "Как из сульфата меди получить гидроксид меди?",
                new String[]{"Добавить воду", "Добавить щелочь", "Нагреть", "Добавить кислоту"},
                1
        ));

        questions.add(new Question(
                "Цепочка превращений: Na → Na₂O → NaOH → Na₂SO₄. Как получить Na₂SO₄ из NaOH?",
                new String[]{"Добавить воду", "Добавить H₂SO₄", "Нагреть", "Добавить CO₂"},
                1
        ));

        return new Test("🧪 Блок 3: Неорганическая химия", "Свойства металлов и неметаллов, классы веществ, генетическая связь (20 вопросов)", questions);
    }

    private Test createBlock4Test() {
        List<Question> questions = new ArrayList<>();

        // 1. Качественные реакции на ионы
        questions.add(new Question(
                "Качественная реакция на хлорид-ион (Cl⁻):",
                new String[]{"BaCl₂", "AgNO₃", "NaOH", "HCl"},
                1
        ));

        questions.add(new Question(
                "При добавлении AgNO₃ к раствору, содержащему Cl⁻, образуется:",
                new String[]{"Желтый осадок", "Белый осадок", "Выделение газа", "Синий раствор"},
                1
        ));

        questions.add(new Question(
                "Качественная реакция на сульфат-ион (SO₄²⁻):",
                new String[]{"AgNO₃", "BaCl₂", "NaOH", "HCl"},
                1
        ));

        questions.add(new Question(
                "Осадок BaSO₄ имеет цвет:",
                new String[]{"Белый", "Желтый", "Синий", "Зеленый"},
                0
        ));

        questions.add(new Question(
                "При действии кислоты на карбонаты выделяется:",
                new String[]{"Водород", "Кислород", "Углекислый газ", "Азот"},
                2
        ));

        questions.add(new Question(
                "Ион аммония (NH₄⁺) определяют с помощью:",
                new String[]{"AgNO₃", "BaCl₂", "NaOH (при нагревании)", "HCl"},
                2
        ));

        // 2. Качественные реакции на газы
        questions.add(new Question(
                "Как определить кислород?",
                new String[]{"Горящая лучинка гаснет", "Тлеющая лучинка вспыхивает", "По запаху", "По цвету"},
                1
        ));

        questions.add(new Question(
                "Водород определяют по:",
                new String[]{"Вспышке с хлопком", "Помутнению воды", "Запаху", "Цвету"},
                0
        ));

        questions.add(new Question(
                "Углекислый газ вызывает:",
                new String[]{"Вспышку", "Помутнение известковой воды", "Запах аммиака", "Выделение тепла"},
                1
        ));

        // 3. Правила лабораторной работы
        questions.add(new Question(
                "При разбавлении концентрированной серной кислоты нужно:",
                new String[]{"Лить воду в кислоту", "Лить кислоту в воду", "Смешивать в любом порядке", "Нагревать смесь"},
                1
        ));

        questions.add(new Question(
                "Нюхать вещества в лаборатории нужно:",
                new String[]{"Напрямую", "Слегка направляя пары к носу", "Глубоко вдыхая", "Нельзя нюхать совсем"},
                1
        ));

        questions.add(new Question(
                "В вытяжном шкафу работают с:",
                new String[]{"Водой", "Солью", "Ядовитыми веществами", "Сахаром"},
                2
        ));

        // 4. Расчетные задачи
        questions.add(new Question(
                "Формула для расчета массовой доли элемента:",
                new String[]{"ω = m/M", "ω = (n·Ar)/Mr", "ω = V/Vm", "ω = N/Na"},
                1
        ));

        questions.add(new Question(
                "Массовая доля кислорода в воде (H₂O):",
                new String[]{"11.1%", "88.9%", "50%", "33.3%"},
                1
        ));

        questions.add(new Question(
                "Массовая доля вещества в растворе вычисляется по формуле:",
                new String[]{"ω = m(в-ва)/m(р-ра)·100%", "ω = m(р-ра)/m(в-ва)·100%", "ω = V(в-ва)/V(р-ра)·100%", "ω = n(в-ва)/n(р-ра)·100%"},
                0
        ));

        questions.add(new Question(
                "Если в 200 г раствора содержится 40 г соли, массовая доля соли составляет:",
                new String[]{"10%", "20%", "30%", "40%"},
                1
        ));

        // 5. Дополнительные вопросы по методам познания
        questions.add(new Question(
                "Какой прибор используют для нагревания веществ?",
                new String[]{"Пробирка", "Спиртовка", "Колба", "Мензурка"},
                1
        ));

        questions.add(new Question(
                "Для разделения смеси жидкостей с разной температурой кипения используют:",
                new String[]{"Фильтрование", "Выпаривание", "Перегонку", "Отстаивание"},
                2
        ));

        questions.add(new Question(
                "Фильтрование применяют для разделения:",
                new String[]{"Жидкость-газ", "Твердое вещество-жидкость", "Жидкость-жидкость", "Газ-газ"},
                1
        ));

        questions.add(new Question(
                "Какой метод используют для очистки поваренной соли?",
                new String[]{"Перегонка", "Кристаллизация", "Хроматография", "Дистилляция"},
                1
        ));

        questions.add(new Question(
                "Закон сохранения массы веществ открыл:",
                new String[]{"Менделеев", "Ломоносов", "Лавуазье", "Бутлеров"},
                1
        ));

        return new Test("🔬 Блок 4: Методы познания", "Качественные реакции, лабораторные правила, расчетные задачи (20 вопросов)", questions);
    }

    private void loadMyTests() {
        SharedPreferences prefs = getSharedPreferences("MyTests", MODE_PRIVATE);
        String json = prefs.getString("tests", "");

        if (!json.isEmpty()) {
            Gson gson = new Gson();
            Type type = new TypeToken<List<Test>>(){}.getType();
            List<Test> myTests = gson.fromJson(json, type);
            tests.clear();
            tests.addAll(myTests);
        } else {
            Toast.makeText(this, "У вас пока нет созданных тестов", Toast.LENGTH_SHORT).show();
        }

        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}