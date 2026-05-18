package com.example.grama_vaxi;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    private static final int GREEN = Color.rgb(46, 125, 50);
    private static final int DARK_GREEN = Color.rgb(27, 94, 32);
    private static final int LIGHT_GREEN = Color.rgb(232, 245, 233);
    private static final int PALE = Color.rgb(247, 250, 245);
    private static final int TEXT = Color.rgb(38, 50, 56);
    private static final int MUTED = Color.rgb(96, 125, 139);
    private static final int WARNING = Color.rgb(239, 108, 0);

    private String farmerName = "Ramesh Gowda";
    private String village = "Mandya";
    private String phone = "9876543210";
    private String language = "English";

    private final List<String> animals = new ArrayList<>();
    private final List<String> vaccines = new ArrayList<>();
    private final List<String> reports = new ArrayList<>();
    private final List<String> healthRecords = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        seedDemoData();
        showWelcome();
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        showDashboard();
    }

    private void seedDemoData() {
        if (!animals.isEmpty()) return;
        animals.add("GV-1001 | Lakshmi | Cow | 4 yrs | Mandya");
        animals.add("GV-1002 | Nandi | Bull | 3 yrs | Mandya");
        vaccines.add("Lakshmi | FMD vaccine | Due: Today | High priority");
        vaccines.add("Nandi | HS vaccine | Due: 24 May 2026 | Scheduled");
        reports.add("Lakshmi | Fever and low appetite | Advice: isolate, hydrate, call vet");
        healthRecords.add("Lakshmi | Deworming completed | 10 May 2026");
        healthRecords.add("Nandi | General checkup normal | 12 May 2026");
    }

    private void showWelcome() {
        LinearLayout content = baseContent();
        content.setGravity(Gravity.CENTER);

        content.addView(hero("Grama-Vaxi", "Livestock healthcare, vaccination reminders, disease reporting, and farmer alerts in one app."));
        content.addView(primaryButton("Get started", view -> showLanguageSelection()));
        content.addView(secondaryButton("View demo dashboard", view -> showDashboard()));

        setContentView(wrap(content));
    }

    private void showLanguageSelection() {
        LinearLayout content = baseContent();
        content.setGravity(Gravity.CENTER);

        content.addView(title("Select language"));
        content.addView(body("Choose your preferred language for using Grama-Vaxi."));
        content.addView(spacer(20));
        content.addView(primaryButton("English", view -> {
            language = "English";
            showLogin();
        }));
        content.addView(secondaryButton("Kannada", view -> {
            language = "Kannada";
            showLogin();
        }));

        setContentView(wrap(content));
    }

    private void showLogin() {
        LinearLayout content = baseContent();
        content.addView(topBar("Farmer login", "Language: " + language, "Back", view -> showLanguageSelection()));

        EditText nameInput = input("Farmer name", farmerName, InputType.TYPE_CLASS_TEXT);
        EditText villageInput = input("Village / Location", village, InputType.TYPE_CLASS_TEXT);
        EditText phoneInput = input("Phone number", phone, InputType.TYPE_CLASS_PHONE);

        content.addView(nameInput);
        content.addView(villageInput);
        content.addView(phoneInput);
        content.addView(primaryButton("Continue", view -> {
            farmerName = valueOrDefault(nameInput, farmerName);
            village = valueOrDefault(villageInput, village);
            phone = valueOrDefault(phoneInput, phone);
            showDashboard();
        }));

        setContentView(wrap(content));
    }

    private void showDashboard() {
        LinearLayout content = baseContent();
        content.addView(topBar("Farmer Dashboard", farmerName + " | " + village, "Profile", view -> showProfile()));

        LinearLayout stats = row();
        stats.addView(statCard(String.valueOf(animals.size()), "Animals"));
        stats.addView(statCard(String.valueOf(vaccines.size()), "Vaccines"));
        stats.addView(statCard(String.valueOf(reports.size()), "Reports"));
        content.addView(stats);

        content.addView(alertCard("Today", "1 vaccination due today. 1 health camp alert available."));
        content.addView(section("Core services"));
        content.addView(menuButton("Animal registration", "Register and view cattle records", view -> showAnimals()));
        content.addView(menuButton("Vaccine calendar", "Track due dates and reminder status", view -> showVaccines()));
        content.addView(menuButton("Disease reporting", "Record symptoms and suggested action", view -> showDiseaseReports()));
        content.addView(menuButton("Farmer alerts", "Health camp and government notices", view -> showAlerts()));
        content.addView(menuButton("Health records", "Treatment, deworming and checkup notes", view -> showHealthRecords()));
        content.addView(menuButton("Vet support", "Emergency contacts and care checklist", view -> showVetSupport()));

        setContentView(wrap(content));
    }

    private void showAnimals() {
        LinearLayout content = baseContent();
        content.addView(topBar("Animal registration", "Create and manage livestock profiles", "Home", view -> showDashboard()));

        EditText name = input("Animal name", "", InputType.TYPE_CLASS_TEXT);
        EditText type = input("Animal type, e.g. Cow / Buffalo / Goat", "", InputType.TYPE_CLASS_TEXT);
        EditText age = input("Age", "", InputType.TYPE_CLASS_TEXT);
        content.addView(name);
        content.addView(type);
        content.addView(age);
        content.addView(primaryButton("Register animal", view -> {
            String animalName = valueOrDefault(name, "New Animal");
            String animalType = valueOrDefault(type, "Cow");
            String animalAge = valueOrDefault(age, "2 yrs");
            String id = "GV-" + (1001 + animals.size());
            animals.add(id + " | " + animalName + " | " + animalType + " | " + animalAge + " | " + village);
            healthRecords.add(animalName + " | Profile created | Today");
            toast("Animal registered");
            showAnimals();
        }));

        content.addView(section("Registered animals"));
        addList(content, animals);
        setContentView(wrap(content));
    }

    private void showVaccines() {
        LinearLayout content = baseContent();
        content.addView(topBar("Vaccine calendar", "Schedule and track vaccination reminders", "Home", view -> showDashboard()));

        EditText animal = input("Animal name", "", InputType.TYPE_CLASS_TEXT);
        EditText vaccine = input("Vaccine name", "", InputType.TYPE_CLASS_TEXT);
        EditText due = input("Due date", "", InputType.TYPE_CLASS_TEXT);
        content.addView(animal);
        content.addView(vaccine);
        content.addView(due);
        content.addView(primaryButton("Add reminder", view -> {
            String row = valueOrDefault(animal, "Animal") + " | " + valueOrDefault(vaccine, "FMD vaccine")
                    + " | Due: " + valueOrDefault(due, "Next week") + " | Scheduled";
            vaccines.add(row);
            toast("Reminder added");
            showVaccines();
        }));

        content.addView(section("Upcoming reminders"));
        addList(content, vaccines);
        setContentView(wrap(content));
    }

    private void showDiseaseReports() {
        LinearLayout content = baseContent();
        content.addView(topBar("Disease reporting", "Record symptoms and get first-aid guidance", "Home", view -> showDashboard()));

        EditText animal = input("Animal name", "", InputType.TYPE_CLASS_TEXT);
        EditText symptoms = input("Symptoms", "", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        EditText location = input("Location", village, InputType.TYPE_CLASS_TEXT);
        content.addView(animal);
        content.addView(symptoms);
        content.addView(location);
        content.addView(primaryButton("Submit report", view -> {
            String symptomText = valueOrDefault(symptoms, "Fever");
            String advice = classify(symptomText);
            reports.add(valueOrDefault(animal, "Animal") + " | " + symptomText + " | Advice: " + advice);
            toast("Disease report submitted");
            showDiseaseReports();
        }));

        content.addView(section("AI first-aid guide"));
        content.addView(note("Fever: isolate animal and call vet. Diarrhea: give clean water and avoid contaminated feed. Wound: clean safely and keep dry."));
        content.addView(section("Submitted reports"));
        addList(content, reports);
        setContentView(wrap(content));
    }

    private void showAlerts() {
        LinearLayout content = baseContent();
        content.addView(topBar("Farmer alerts", "Local camps, vaccines and urgent notices", "Home", view -> showDashboard()));

        content.addView(alertCard("Health camp", "Veterinary camp at Mandya Panchayat office today, 10 AM to 4 PM."));
        content.addView(alertCard("Vaccination drive", "FMD vaccination drive available this week. Carry animal ID."));
        content.addView(alertCard("Disease warning", "Report sudden fever, mouth lesions, or appetite loss immediately."));
        content.addView(primaryButton("Mark all as read", view -> toast("Alerts marked as read")));

        setContentView(wrap(content));
    }

    private void showHealthRecords() {
        LinearLayout content = baseContent();
        content.addView(topBar("Health records", "Maintain treatment and checkup history", "Home", view -> showDashboard()));

        EditText animal = input("Animal name", "", InputType.TYPE_CLASS_TEXT);
        EditText treatment = input("Treatment / note", "", InputType.TYPE_CLASS_TEXT);
        EditText date = input("Date", "Today", InputType.TYPE_CLASS_TEXT);
        content.addView(animal);
        content.addView(treatment);
        content.addView(date);
        content.addView(primaryButton("Save record", view -> {
            healthRecords.add(valueOrDefault(animal, "Animal") + " | "
                    + valueOrDefault(treatment, "Health note") + " | " + valueOrDefault(date, "Today"));
            toast("Health record saved");
            showHealthRecords();
        }));

        content.addView(section("Record history"));
        addList(content, healthRecords);
        setContentView(wrap(content));
    }

    private void showVetSupport() {
        LinearLayout content = baseContent();
        content.addView(topBar("Vet support", "Quick help for urgent livestock care", "Home", view -> showDashboard()));

        content.addView(alertCard("Emergency helpline", "Call local veterinary officer: 1962"));
        content.addView(note("Before the vet arrives:\n- Keep sick animal separate\n- Provide clean drinking water\n- Note temperature, symptoms, and feed history\n- Keep vaccination and health records ready"));
        content.addView(section("Common care checklist"));
        content.addView(note("Fever: isolate and monitor.\nDiarrhea: prevent dehydration.\nWound: clean gently and keep dry.\nMouth lesions: avoid shared feed and report quickly."));
        content.addView(primaryButton("Create disease report", view -> showDiseaseReports()));

        setContentView(wrap(content));
    }

    private void showProfile() {
        LinearLayout content = baseContent();
        content.addView(topBar("Edit profile", "Farmer account details", "Home", view -> showDashboard()));

        EditText name = input("Farmer name", farmerName, InputType.TYPE_CLASS_TEXT);
        EditText location = input("Village / Location", village, InputType.TYPE_CLASS_TEXT);
        EditText phoneInput = input("Phone number", phone, InputType.TYPE_CLASS_PHONE);
        content.addView(name);
        content.addView(location);
        content.addView(phoneInput);
        content.addView(primaryButton("Save profile", view -> {
            farmerName = valueOrDefault(name, farmerName);
            village = valueOrDefault(location, village);
            phone = valueOrDefault(phoneInput, phone);
            toast("Profile saved");
            showDashboard();
        }));

        content.addView(section("Account summary"));
        content.addView(note("Role: Farmer\nLanguage: " + language + "\nPhone: " + phone));
        setContentView(wrap(content));
    }

    private String classify(String symptoms) {
        String lower = symptoms.toLowerCase();
        if (lower.contains("fever")) return "isolate, provide water, and contact veterinarian";
        if (lower.contains("diarrhea")) return "give clean water and monitor dehydration";
        if (lower.contains("wound")) return "clean wound area and keep animal separated";
        return "observe closely and consult local veterinary officer";
    }

    private void addList(LinearLayout content, List<String> rows) {
        if (rows.isEmpty()) {
            content.addView(note("No records yet."));
            return;
        }
        for (String row : rows) {
            content.addView(note(row));
        }
    }

    private View hero(String heading, String subheading) {
        LinearLayout hero = card();
        hero.setGravity(Gravity.CENTER);
        hero.addView(title(heading));
        hero.addView(body(subheading));
        hero.addView(spacer(10));
        hero.addView(note("Built for vaccination reminders, disease reporting, farmer alerts, animal registration, and health records."));
        return hero;
    }

    private View topBar(String heading, String subheading, String action, View.OnClickListener listener) {
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.VERTICAL);
        bar.setPadding(0, 0, 0, 22);

        TextView title = title(heading);
        title.setGravity(Gravity.LEFT);
        TextView subtitle = small(subheading);
        Button button = secondaryButton(action, listener);

        bar.addView(title);
        bar.addView(subtitle);
        bar.addView(button);
        return bar;
    }

    private TextView section(String text) {
        TextView section = new TextView(this);
        section.setText(text);
        section.setTextColor(DARK_GREEN);
        section.setTypeface(Typeface.DEFAULT_BOLD);
        section.setTextSize(20);
        section.setPadding(0, 26, 0, 12);
        return section;
    }

    private View menuButton(String heading, String description, View.OnClickListener listener) {
        LinearLayout card = card();
        card.setOnClickListener(listener);
        TextView title = new TextView(this);
        title.setText(heading);
        title.setTextColor(GREEN);
        title.setTextSize(20);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        TextView desc = small(description);
        card.addView(title);
        card.addView(desc);
        return card;
    }

    private View statCard(String number, String label) {
        LinearLayout card = card();
        card.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        params.setMargins(4, 4, 4, 4);
        card.setLayoutParams(params);
        TextView count = title(number);
        count.setPadding(0, 0, 0, 2);
        TextView name = small(label);
        name.setGravity(Gravity.CENTER);
        card.addView(count);
        card.addView(name);
        return card;
    }

    private View alertCard(String heading, String message) {
        LinearLayout card = card();
        card.setBackgroundColor(Color.rgb(255, 243, 224));
        TextView title = new TextView(this);
        title.setText(heading);
        title.setTextColor(WARNING);
        title.setTextSize(18);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        TextView body = small(message);
        card.addView(title);
        card.addView(body);
        return card;
    }

    private TextView note(String text) {
        TextView note = new TextView(this);
        note.setText(text);
        note.setTextColor(TEXT);
        note.setTextSize(16);
        note.setLineSpacing(6, 1);
        note.setPadding(22, 18, 22, 18);
        note.setBackgroundColor(Color.WHITE);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 12);
        note.setLayoutParams(params);
        return note;
    }

    private LinearLayout card() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(24, 22, 24, 22);
        card.setBackgroundColor(LIGHT_GREEN);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 14);
        card.setLayoutParams(params);
        return card;
    }

    private LinearLayout row() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER);
        row.setPadding(0, 0, 0, 8);
        return row;
    }

    private EditText input(String hint, String text, int inputType) {
        EditText editText = new EditText(this);
        editText.setHint(hint);
        editText.setText(text);
        editText.setInputType(inputType);
        editText.setTextSize(16);
        editText.setSingleLine((inputType & InputType.TYPE_TEXT_FLAG_MULTI_LINE) == 0);
        editText.setPadding(18, 14, 18, 14);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 14);
        editText.setLayoutParams(params);
        return editText;
    }

    private ScrollView wrap(LinearLayout content) {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(PALE);
        scrollView.addView(content);
        return scrollView;
    }

    private LinearLayout baseContent() {
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(36, 44, 36, 44);
        content.setGravity(Gravity.CENTER_HORIZONTAL);
        content.setLayoutParams(new ScrollView.LayoutParams(
                ScrollView.LayoutParams.MATCH_PARENT,
                ScrollView.LayoutParams.WRAP_CONTENT
        ));
        return content;
    }

    private TextView title(String text) {
        TextView title = new TextView(this);
        title.setText(text);
        title.setTextColor(GREEN);
        title.setTextSize(28);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 0, 0, 12);
        return title;
    }

    private TextView body(String text) {
        TextView body = new TextView(this);
        body.setText(text);
        body.setTextColor(TEXT);
        body.setTextSize(17);
        body.setGravity(Gravity.CENTER);
        body.setLineSpacing(5, 1);
        return body;
    }

    private TextView small(String text) {
        TextView small = new TextView(this);
        small.setText(text);
        small.setTextColor(MUTED);
        small.setTextSize(15);
        small.setLineSpacing(4, 1);
        small.setPadding(0, 4, 0, 8);
        return small;
    }

    private Button primaryButton(String text, View.OnClickListener listener) {
        Button button = button(text, listener);
        button.setTextColor(Color.WHITE);
        button.setBackgroundColor(GREEN);
        return button;
    }

    private Button secondaryButton(String text, View.OnClickListener listener) {
        Button button = button(text, listener);
        button.setTextColor(GREEN);
        button.setBackgroundColor(LIGHT_GREEN);
        return button;
    }

    private Button button(String text, View.OnClickListener listener) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextSize(16);
        button.setAllCaps(false);
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 8, 0, 8);
        button.setLayoutParams(params);
        return button;
    }

    private View spacer(int height) {
        View spacer = new View(this);
        spacer.setLayoutParams(new LinearLayout.LayoutParams(1, height));
        return spacer;
    }

    private String valueOrDefault(EditText editText, String fallback) {
        String value = editText.getText().toString().trim();
        return value.isEmpty() ? fallback : value;
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
