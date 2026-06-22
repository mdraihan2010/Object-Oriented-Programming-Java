package service;

import model.Question;
import model.QuizResult;

import java.util.*;

public class QuizService {

    // ===== Difficulty Constants =====
    private static final String EASY = "Easy";
    private static final String MEDIUM = "Medium";
    private static final String HARD = "Hard";

    private Map<Long, Question> questions = new HashMap<>();
    private List<QuizResult> results = new ArrayList<>();
    private long idCounter = 1;

    public QuizService() {
        loadQuestions();
    }

    public void addQuestion(String text, List<String> options, int correct, String category, String difficulty) {

        questions.put(idCounter, new Question(idCounter, text, options, correct, category, difficulty));
        idCounter++;
    }

    public List<Question> getQuestions(String category, String difficulty) {

        List<Question> list = new ArrayList<>();

        for (Question q : questions.values()) {
            if (q.getCategory().equalsIgnoreCase(category) && q.getDifficulty().equalsIgnoreCase(difficulty)) {
                list.add(q);
            }
        }

        Collections.shuffle(list);
        return list;
    }

    public Set<String> getCategories() {

        Set<String> set = new HashSet<>();

        for (Question q : questions.values()) {
            set.add(q.getCategory());
        }

        return set;
    }

    public int calculateScore(List<Integer> answers, List<Question> qs) {

        int score = 0;

        for (int i = 0; i < qs.size(); i++) {
            if (answers.get(i) == qs.get(i).getCorrectAnswer())
                score++;
        }

        return score;
    }

    public void saveResult(QuizResult r) {
        results.add(r);
    }

    public void showLeaderboard() {

        results.sort((a, b) -> b.getScore() - a.getScore());

        System.out.println("\n🏆 LEADERBOARD 🏆");

        for (int i = 0; i < Math.min(5, results.size()); i++) {
            QuizResult r = results.get(i);
            System.out.println((i + 1) + ". " + r.getName() + " → " + r.getScore());
        }
    }

    // ================= QUESTIONS =================

    private void loadQuestions() {

        // ================= PROGRAMMING =================

        // Easy (5)
        addQuestion("HTML stands for?", List.of("Hyper Text Markup Language","High Text Machine","Home Tool","None"),1,"Programming",EASY);
        addQuestion("CSS is used for?", List.of("Structure","Styling","Logic","Database"),2,"Programming",EASY);
        addQuestion("Which runs in browser?", List.of("Java","C++","JavaScript","Python"),3,"Programming",EASY);
        addQuestion("JS stands for?", List.of("Java Source","JavaScript","Just Script","Joint Script"),2,"Programming",EASY);
        addQuestion("Which is markup language?", List.of("HTML","C++","Python","Java"),1,"Programming",EASY);

        // Medium (5)
        addQuestion("Java main return type?", List.of("int","void","String","float"),2,"Programming",MEDIUM);
        addQuestion("Which creates object?", List.of("class","new","static","this"),2,"Programming",MEDIUM);
        addQuestion("OOP concept?", List.of("Loop","Variable","Inheritance","Array"),3,"Programming",MEDIUM);
        addQuestion("Which is not datatype?", List.of("int","float","boolean","character"),4,"Programming",MEDIUM);
        addQuestion("Method overloading is?", List.of("Same name diff params","Same code","Different class","No params"),1,"Programming",MEDIUM);

        // Hard (5)
        addQuestion("Binary search complexity?", List.of("O(n)","O(log n)","O(n²)","O(1)"),2,"Programming",HARD);
        addQuestion("Singleton means?", List.of("Many objects","One object","No object","Static"),2,"Programming",HARD);
        addQuestion("Polymorphism means?", List.of("Many forms","One form","None","Static"),1,"Programming",HARD);
        addQuestion("Stack follows?", List.of("FIFO","LIFO","Random","Tree"),2,"Programming",HARD);
        addQuestion("Recursion means?", List.of("Loop","Function calling itself","Condition","Array"),2,"Programming",HARD);


        // ================= SCIENCE =================

        // Easy (5)
        addQuestion("Red planet?", List.of("Earth","Mars","Venus","Jupiter"),2,"Science",EASY);
        addQuestion("Water formula?", List.of("H2O","CO2","NaCl","O2"),1,"Science",EASY);
        addQuestion("Sun is a?", List.of("Planet","Star","Moon","Asteroid"),2,"Science",EASY);
        addQuestion("Humans breathe?", List.of("Oxygen","Carbon","Nitrogen","Hydrogen"),1,"Science",EASY);
        addQuestion("Earth shape?", List.of("Flat","Round","Cube","Triangle"),2,"Science",EASY);

        // Medium (5)
        addQuestion("Powerhouse of cell?", List.of("Nucleus","Ribosome","Mitochondria","Golgi"),3,"Science",MEDIUM);
        addQuestion("pH of water?", List.of("5","6","7","8"),3,"Science",MEDIUM);
        addQuestion("Blood color?", List.of("Blue","Green","Red","Black"),3,"Science",MEDIUM);
        addQuestion("Boiling point of water?", List.of("90°C","100°C","110°C","120°C"),2,"Science",MEDIUM);
        addQuestion("Gas in photosynthesis?", List.of("Oxygen","Hydrogen","CO2","Nitrogen"),3,"Science",MEDIUM);

        // Hard (5)
        addQuestion("Strongest force?", List.of("Gravity","Weak","Strong Nuclear","EM"),3,"Science",HARD);
        addQuestion("Speed of light approx?", List.of("3x10^8 m/s","3x10^6","3x10^5","3x10^4"),1,"Science",HARD);
        addQuestion("Carbon-14 half life?", List.of("5730 years","1000","10000","500"),1,"Science",HARD);
        addQuestion("Atomic number means?", List.of("Electrons","Neutrons","Protons","Mass"),3,"Science",HARD);
        addQuestion("SI unit of force?", List.of("Joule","Newton","Watt","Pascal"),2,"Science",HARD);


        // ================= MATHEMATICS =================

        // Easy (5)
        addQuestion("7 x 8 = ?", List.of("54","56","64","72"),2,"Mathematics",EASY);
        addQuestion("12 + 8 = ?", List.of("18","19","20","21"),3,"Mathematics",EASY);
        addQuestion("10 - 5 = ?", List.of("3","4","5","6"),3,"Mathematics",EASY);
        addQuestion("5 x 5 = ?", List.of("20","25","30","35"),2,"Mathematics",EASY);
        addQuestion("20 / 4 = ?", List.of("4","5","6","7"),2,"Mathematics",EASY);

        // Medium (5)
        addQuestion("Square root of 144?", List.of("10","11","12","13"),3,"Mathematics",MEDIUM);
        addQuestion("Derivative of x²?", List.of("x","2x","x²","1"),2,"Mathematics",MEDIUM);
        addQuestion("Area of circle?", List.of("πr","πr²","2πr","πd"),2,"Mathematics",MEDIUM);
        addQuestion("2³ = ?", List.of("6","8","9","12"),2,"Mathematics",MEDIUM);
        addQuestion("15% of 100?", List.of("10","15","20","25"),2,"Mathematics",MEDIUM);

        // Hard (5)
        addQuestion("Value of e?", List.of("2.178","2.518","2.718","3.142"),3,"Mathematics",HARD);
        addQuestion("Integral of 1/x?", List.of("ln(x)","x²","e^x","1/x²"),1,"Mathematics",HARD);
        addQuestion("Limit sinx/x → 0?", List.of("0","1","∞","Undefined"),2,"Mathematics",HARD);
        addQuestion("2x2 determinant formula?", List.of("ad+bc","ad-bc","ab-cd","ac-bd"),2,"Mathematics",HARD);
        addQuestion("Taylor of e^x starts with?", List.of("1+x","x+x²","x²","1+x²"),1,"Mathematics",HARD);


        // ================= HISTORY =================

        // Easy (5)
        addQuestion("First US President?", List.of("Lincoln","Washington","Jefferson","Adams"),2,"History",EASY);
        addQuestion("WW2 ended in?", List.of("1943","1944","1945","1946"),3,"History",EASY);
        addQuestion("Titanic sank?", List.of("1910","1911","1912","1913"),3,"History",EASY);
        addQuestion("Great Pyramid located?", List.of("Rome","Egypt","India","China"),2,"History",EASY);
        addQuestion("Columbus discovered?", List.of("India","China","America","Africa"),3,"History",EASY);

        // Medium (5)
        addQuestion("Berlin Wall fell?", List.of("1987","1988","1989","1990"),3,"History",MEDIUM);
        addQuestion("Declaration writer?", List.of("Washington","Franklin","Jefferson","Adams"),3,"History",MEDIUM);
        addQuestion("Roman ruler?", List.of("Alexander","Caesar","Napoleon","Hitler"),2,"History",MEDIUM);
        addQuestion("WW1 began?", List.of("1912","1914","1916","1918"),2,"History",MEDIUM);
        addQuestion("French revolution year?", List.of("1789","1800","1700","1850"),1,"History",MEDIUM);

        // Hard (5)
        addQuestion("Byzantine capital?", List.of("Rome","Athens","Constantinople","Alexandria"),3,"History",HARD);
        addQuestion("Last Pharaoh?", List.of("Nefertiti","Cleopatra","Hatshepsut","Ankhesenamun"),2,"History",HARD);
        addQuestion("WW1 treaty?", List.of("Versailles","Paris","Vienna","Westphalia"),1,"History",HARD);
        addQuestion("Black Death century?", List.of("10th","12th","14th","16th"),3,"History",HARD);
        addQuestion("Cold war ended?", List.of("1985","1989","1991","1995"),3,"History",HARD);


        // ================= GEOGRAPHY =================

        // Easy (5)
        addQuestion("Capital of France?", List.of("London","Berlin","Paris","Rome"),3,"Geography",EASY);
        addQuestion("Largest ocean?", List.of("Atlantic","Indian","Pacific","Arctic"),3,"Geography",EASY);
        addQuestion("Continents number?", List.of("5","6","7","8"),3,"Geography",EASY);
        addQuestion("Highest mountain?", List.of("K2","Everest","Makalu","Annapurna"),2,"Geography",EASY);
        addQuestion("Japan is in?", List.of("Africa","Europe","Asia","America"),3,"Geography",EASY);

        // Medium (5)
        addQuestion("Longest river?", List.of("Amazon","Nile","Yangtze","Mississippi"),2,"Geography",MEDIUM);
        addQuestion("Capital of Australia?", List.of("Sydney","Melbourne","Canberra","Perth"),3,"Geography",MEDIUM);
        addQuestion("Driest desert?", List.of("Sahara","Gobi","Atacama","Kalahari"),3,"Geography",MEDIUM);
        addQuestion("Most populated country?", List.of("India","USA","China","Russia"),3,"Geography",MEDIUM);
        addQuestion("Largest country?", List.of("USA","China","Russia","Canada"),3,"Geography",MEDIUM);

        // Hard (5)
        addQuestion("Smallest country?", List.of("Monaco","Vatican City","San Marino","Liechtenstein"),2,"Geography",HARD);
        addQuestion("Deepest lake?", List.of("Superior","Baikal","Caspian","Tanganyika"),2,"Geography",HARD);
        addQuestion("Highest waterfall?", List.of("Niagara","Victoria","Angel","Iguazu"),3,"Geography",HARD);
        addQuestion("Most time zones?", List.of("USA","China","Russia","France"),4,"Geography",HARD);
        addQuestion("Southernmost capital?", List.of("Canberra","Wellington","Buenos Aires","Cape Town"),2,"Geography",HARD);
    }

}
