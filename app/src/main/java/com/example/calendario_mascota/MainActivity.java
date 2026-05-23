package com.example.calendario_mascota;

import android.graphics.Color;
import android.graphics.Typeface;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {
    private static final int MINT = Color.rgb(97, 216, 147);
    private static final int MINT_DARK = Color.rgb(55, 184, 114);
    private static final int MINT_SOFT = Color.rgb(155, 232, 190);
    private static final int MAGENTA = Color.rgb(229, 27, 95);
    private static final int PURPLE = Color.rgb(62, 51, 77);
    private static final int BG = Color.rgb(248, 247, 250);
    private static final int SURFACE = Color.rgb(255, 251, 255);
    private static final int SURFACE_VARIANT = Color.rgb(238, 232, 240);
    private static final int OUTLINE = Color.rgb(205, 196, 210);
    private static final int TEXT = Color.rgb(79, 74, 85);
    private static final int SUBTEXT = Color.rgb(142, 136, 147);
    private static final int DIVIDER = Color.rgb(226, 224, 229);

    private static final int MENU_PETS = 101;
    private static final int MENU_ACCOUNT = 102;
    private static final int MENU_SETTINGS = 103;
    private static final int MENU_ABOUT = 104;
    private static final int TAB_ACTIVITIES = 201;
    private static final int TAB_HISTORY = 202;
    private static final int TAB_EXPENSES = 203;

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applySystemBars(MINT, MINT);
        showSplash();
        new Handler(Looper.getMainLooper()).postDelayed(this::showLogin, 900);
    }

    private void setScreen(View view) {
        drawerLayout = null;
        applySystemBars(MINT, BG);
        setContentView(view);
    }

    private void setScreen(View view, int statusColor, int navColor) {
        drawerLayout = null;
        applySystemBars(statusColor, navColor);
        setContentView(view);
    }

    private void applySystemBars(int statusColor, int navColor) {
        getWindow().setStatusBarColor(statusColor);
        getWindow().setNavigationBarColor(navColor);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private TextView text(String value, float sp, int color, int style) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(sp);
        text.setTextColor(color);
        text.setTypeface(Typeface.DEFAULT, style);
        text.setIncludeFontPadding(true);
        return text;
    }

    private GradientDrawable bg(int color, float radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp((int) radius));
        return drawable;
    }

    private GradientDrawable strokeBg(int color, int strokeColor, float radius) {
        GradientDrawable drawable = bg(color, radius);
        drawable.setStroke(dp(1), strokeColor);
        return drawable;
    }

    private LinearLayout vbox(int padding) {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(dp(padding), dp(padding), dp(padding), dp(padding));
        return layout;
    }

    private LinearLayout hbox(int padding) {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setGravity(Gravity.CENTER_VERTICAL);
        layout.setPadding(dp(padding), dp(padding), dp(padding), dp(padding));
        return layout;
    }

    private ScrollView scroll(View child) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(child, new ScrollView.LayoutParams(-1, -2));
        return scroll;
    }

    private void addGap(LinearLayout parent, int dp) {
        Space space = new Space(this);
        parent.addView(space, new LinearLayout.LayoutParams(1, dp(dp)));
    }

    private MaterialButton button(String label, int color) {
        MaterialButton button = new MaterialButton(this);
        button.setText(label);
        button.setTextColor(Color.WHITE);
        button.setTextSize(15);
        button.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        button.setAllCaps(false);
        button.setCornerRadius(dp(14));
        button.setBackgroundTintList(ColorStateList.valueOf(color));
        button.setMinHeight(dp(52));
        button.setInsetTop(0);
        button.setInsetBottom(0);
        return button;
    }

    private MaterialButton tonalButton(String label, int textColor, int fillColor) {
        MaterialButton button = button(label, fillColor);
        button.setTextColor(textColor);
        return button;
    }

    private int systemInset(String name) {
        int id = getResources().getIdentifier(name, "dimen", "android");
        return id > 0 ? getResources().getDimensionPixelSize(id) : 0;
    }

    private int topInset() {
        return systemInset("status_bar_height");
    }

    private int bottomInset() {
        return systemInset("navigation_bar_height");
    }

    private LinearLayout.LayoutParams toolbarParams() {
        return new LinearLayout.LayoutParams(-1, dp(56) + topInset());
    }

    private LinearLayout.LayoutParams bottomNavParams() {
        return new LinearLayout.LayoutParams(-1, dp(64) + bottomInset());
    }

    private LinearLayout fullscreenRoot(int padding, int color) {
        LinearLayout root = vbox(padding);
        root.setBackgroundColor(color);
        root.setPadding(dp(padding), topInset() + dp(padding), dp(padding), bottomInset() + dp(padding));
        return root;
    }

    private MaterialCardView card(int color, int radius, int elevation) {
        MaterialCardView card = new MaterialCardView(this);
        card.setCardBackgroundColor(color);
        card.setRadius(dp(radius));
        card.setCardElevation(dp(elevation));
        card.setStrokeWidth(0);
        return card;
    }

    private Drawable tintedIcon(int resId, int color) {
        Drawable drawable = ContextCompat.getDrawable(this, resId);
        if (drawable != null) {
            drawable = drawable.mutate();
            drawable.setTint(color);
        }
        return drawable;
    }

    private EditText input(String hint) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setTextColor(TEXT);
        input.setHintTextColor(Color.rgb(185, 180, 188));
        input.setTextSize(15);
        input.setSingleLine(false);
        input.setMinHeight(dp(48));
        input.setPadding(dp(16), 0, dp(16), 0);
        input.setBackground(strokeBg(SURFACE, OUTLINE, 14));
        return input;
    }

    private MaterialToolbar toolbar(String title, boolean back, boolean menu, boolean add, boolean search) {
        MaterialToolbar bar = new MaterialToolbar(this);
        bar.setTitle(title);
        bar.setTitleTextColor(Color.WHITE);
        bar.setTitleTextAppearance(this, com.google.android.material.R.style.TextAppearance_Material3_TitleLarge);
        bar.setTitleCentered(false);
        bar.setBackgroundColor(MINT);
        bar.setPadding(0, topInset(), 0, 0);
        bar.setMinimumHeight(dp(56) + topInset());
        bar.setNavigationIcon(tintedIcon(back ? R.drawable.ic_arrow_back_24 : R.drawable.ic_menu_24, Color.WHITE));
        bar.setNavigationOnClickListener(v -> {
            if (back) {
                showPets();
            } else if (drawerLayout != null) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });
        if (!menu && !back) {
            bar.setNavigationIcon(null);
        }
        if (add) {
            bar.getMenu().add("add").setIcon(tintedIcon(R.drawable.ic_add_24, Color.WHITE)).setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
            bar.setOnMenuItemClickListener(item -> {
                if (title.contains("Historia")) {
                    showHistoryForm(false);
                } else if (title.contains("Actividades")) {
                    showActivityForm(false);
                } else {
                    showPetForm(false);
                }
                return true;
            });
        }
        if (search) {
            bar.getMenu().add("search").setIcon(tintedIcon(R.drawable.ic_search_24, Color.WHITE)).setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
            bar.setOnMenuItemClickListener(item -> {
                showSearchPets();
                return true;
            });
        }
        return bar;
    }

    private void showSplash() {
        LinearLayout root = fullscreenRoot(0, MINT);
        root.setGravity(Gravity.CENTER);
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.ic_pet_calendar);
        root.addView(logo, new LinearLayout.LayoutParams(dp(96), dp(96)));
        setScreen(root, MINT, MINT);
    }

    private void showLogin() {
        LinearLayout root = fullscreenRoot(28, MINT);
        root.setGravity(Gravity.CENTER);

        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.ic_pet_calendar);
        root.addView(logo, new LinearLayout.LayoutParams(dp(96), dp(96)));
        addGap(root, 18);
        TextView title = text("agenda de mascotas", 20, Color.WHITE, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 28);
        EditText email = input("E-mail");
        email.setBackground(bg(Color.argb(70, 255, 255, 255), 6));
        root.addView(email, new LinearLayout.LayoutParams(-1, dp(52)));
        addGap(root, 10);
        EditText pass = input("Contraseña");
        pass.setBackground(bg(Color.argb(70, 255, 255, 255), 6));
        root.addView(pass, new LinearLayout.LayoutParams(-1, dp(52)));
        addGap(root, 14);
        MaterialButton login = button("Entrar", MAGENTA);
        login.setOnClickListener(v -> showTutorial(0));
        root.addView(login, new LinearLayout.LayoutParams(-1, dp(52)));
        addGap(root, 70);
        LinearLayout links = hbox(0);
        TextView register = text("Regístrate", 14, Color.WHITE, Typeface.NORMAL);
        register.setOnClickListener(v -> showRegister());
        TextView forgot = text("¿Contraseña?", 14, Color.WHITE, Typeface.NORMAL);
        forgot.setGravity(Gravity.RIGHT);
        forgot.setOnClickListener(v -> showForgotPassword());
        links.addView(register, new LinearLayout.LayoutParams(0, -2, 1));
        links.addView(forgot, new LinearLayout.LayoutParams(0, -2, 1));
        root.addView(links, new LinearLayout.LayoutParams(-1, -2));
        setScreen(root, MINT, MINT);
    }

    private void showRegister() {
        LinearLayout root = fullscreenRoot(28, MINT);
        root.setGravity(Gravity.CENTER);
        root.addView(centerText("Introduce tus datos", 18, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 26);
        for (String hint : new String[]{"Nombre", "E-mail", "Contraseña", "Confirmar contraseña", "Fecha de nacimiento"}) {
            EditText field = input(hint);
            field.setGravity(Gravity.CENTER);
            field.setBackground(bg(Color.argb(70, 255, 255, 255), 6));
            root.addView(field, new LinearLayout.LayoutParams(-1, dp(46)));
            addGap(root, 8);
        }
        MaterialButton submit = button("Registrarse", MAGENTA);
        submit.setOnClickListener(v -> showLogin());
        root.addView(submit, new LinearLayout.LayoutParams(-1, dp(52)));
        setScreen(root, MINT, MINT);
    }

    private void showForgotPassword() {
        LinearLayout root = fullscreenRoot(28, MINT);
        root.setGravity(Gravity.CENTER);
        root.addView(centerText("Ingresa el e-mail con el que te registraste para activar una nueva contraseña", 18, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 42);
        EditText email = input("E-mail");
        email.setGravity(Gravity.CENTER);
        email.setBackground(bg(Color.argb(70, 255, 255, 255), 6));
        root.addView(email, new LinearLayout.LayoutParams(-1, dp(48)));
        addGap(root, 18);
        MaterialButton reset = button("Reestablecer contraseña", MAGENTA);
        reset.setOnClickListener(v -> showNewPassword());
        root.addView(reset, new LinearLayout.LayoutParams(-1, dp(52)));
        setScreen(root, MINT, MINT);
    }

    private void showNewPassword() {
        LinearLayout root = fullscreenRoot(28, MINT);
        root.setGravity(Gravity.CENTER);
        root.addView(centerText("Ingresa una nueva contraseña", 18, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 42);
        for (String hint : new String[]{"Nueva contraseña", "Confirmar contraseña"}) {
            EditText field = input(hint);
            field.setGravity(Gravity.CENTER);
            field.setBackground(bg(Color.argb(70, 255, 255, 255), 6));
            root.addView(field, new LinearLayout.LayoutParams(-1, dp(48)));
            addGap(root, 8);
        }
        MaterialButton send = button("Enviar", MAGENTA);
        send.setOnClickListener(v -> showLogin());
        root.addView(send, new LinearLayout.LayoutParams(-1, dp(52)));
        setScreen(root, MINT, MINT);
    }

    private TextView centerText(String value, float sp, int color, int style) {
        TextView view = text(value, sp, color, style);
        view.setGravity(Gravity.CENTER);
        return view;
    }

    private void showTutorial(int page) {
        String[] copy = {
                "Antes de comenzar te enseñamos cómo funciona tu Agenda de Mascotas...",
                "Usa este icono para crear recordatorios de actividades como vacunas, paseos, visitas a la peluquería, compras, etc.",
                "Usa este icono para agregar la historia veterinaria y de salud de tu mascota.",
                "Usa este icono para revisar y controlar los gastos de tu mascota.",
                "Tienes la posibilidad de agregar tantas mascotas como quieras accediendo a este icono desde el menú.",
                "Ahora que entiendes el funcionamiento, comienza agregando a tu mascota."
        };
        int[] icons = {
                R.drawable.ic_pet_calendar,
                R.drawable.ic_action_content_new,
                R.drawable.ic_action_healthcare_syringe_icon,
                R.drawable.ic_expenses_24,
                R.drawable.ic_action_gato,
                R.drawable.ic_action_agregar
        };
        LinearLayout root = fullscreenRoot(30, MINT);
        root.setGravity(Gravity.CENTER);
        ImageView icon = new ImageView(this);
        icon.setImageResource(icons[page]);
        GradientDrawable iconBg = bg(page == 5 ? MINT_DARK : MAGENTA, 6);
        icon.setBackground(iconBg);
        icon.setPadding(dp(14), dp(14), dp(14), dp(14));
        root.addView(icon, new LinearLayout.LayoutParams(dp(86), dp(86)));
        addGap(root, 34);
        root.addView(centerText(copy[page], 19, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 40);
        if (page == 0) {
            MaterialButton go = button("¡Vamos!", MAGENTA);
            go.setOnClickListener(v -> showTutorial(1));
            root.addView(go, new LinearLayout.LayoutParams(dp(170), dp(48)));
        } else if (page < copy.length - 1) {
            MaterialButton next = button("Continuar", MAGENTA);
            next.setOnClickListener(v -> showTutorial(page + 1));
            root.addView(next, new LinearLayout.LayoutParams(dp(170), dp(48)));
        } else {
            MaterialButton start = button("Agregar mascota", MAGENTA);
            start.setOnClickListener(v -> showPetForm(false));
            root.addView(start, new LinearLayout.LayoutParams(dp(190), dp(48)));
        }
        addGap(root, 28);
        root.addView(centerText(dots(page, copy.length), 22, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        setScreen(root, MINT, MINT);
    }

    private String dots(int current, int total) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < total; i++) {
            builder.append(i == current ? "●" : "○");
        }
        return builder.toString();
    }

    private void setDrawerScreen(String title, View content, int selectedTab, boolean add, boolean search) {
        applySystemBars(MINT, selectedTab == 0 ? BG : PURPLE);
        drawerLayout = new DrawerLayout(this);
        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setBackgroundColor(BG);
        main.addView(toolbar(title, false, true, add, search), toolbarParams());
        main.addView(content, new LinearLayout.LayoutParams(-1, 0, 1));
        if (selectedTab != 0) {
            main.addView(bottomNav(selectedTab), bottomNavParams());
        }
        drawerLayout.addView(main, new DrawerLayout.LayoutParams(-1, -1));
        NavigationView navigation = new NavigationView(this);
        navigation.setBackgroundColor(PURPLE);
        navigation.setItemTextColor(ColorStateList.valueOf(Color.WHITE));
        navigation.setItemIconTintList(ColorStateList.valueOf(Color.WHITE));
        TextView header = text("Menú", 24, Color.WHITE, Typeface.BOLD);
        header.setPadding(dp(22), topInset() + dp(24), dp(22), dp(18));
        navigation.addHeaderView(header);
        Menu menu = navigation.getMenu();
        menu.add(0, MENU_PETS, 0, "MIS MASCOTAS").setIcon(R.drawable.ic_action_gato);
        menu.add(0, MENU_ACCOUNT, 1, "MI CUENTA").setIcon(R.drawable.ic_action_perfil);
        menu.add(0, MENU_SETTINGS, 2, "CONFIGURACIÓN").setIcon(R.drawable.ic_settings_24);
        menu.add(0, MENU_ABOUT, 3, "ACERCA DE").setIcon(R.drawable.ic_info_24);
        navigation.setNavigationItemSelectedListener(item -> {
            drawerLayout.closeDrawer(GravityCompat.START);
            int id = item.getItemId();
            if (id == MENU_PETS) showPets();
            if (id == MENU_ACCOUNT) showAccount();
            if (id == MENU_SETTINGS) showSettings();
            if (id == MENU_ABOUT) showAbout();
            return true;
        });
        DrawerLayout.LayoutParams params = new DrawerLayout.LayoutParams(dp(280), -1);
        params.gravity = GravityCompat.START;
        drawerLayout.addView(navigation, params);
        setContentView(drawerLayout);
    }

    private BottomNavigationView bottomNav(int selected) {
        BottomNavigationView nav = new BottomNavigationView(this);
        nav.setBackgroundColor(PURPLE);
        nav.getMenu().add(0, TAB_ACTIVITIES, 0, "Actividades").setIcon(R.drawable.ic_action_content_new);
        nav.getMenu().add(0, TAB_HISTORY, 1, "Historia").setIcon(R.drawable.ic_action_healthcare_syringe_icon);
        nav.getMenu().add(0, TAB_EXPENSES, 2, "Gastos").setIcon(R.drawable.ic_expenses_24);
        int[][] states = new int[][]{
                new int[]{android.R.attr.state_checked},
                new int[]{}
        };
        int[] colors = new int[]{Color.WHITE, Color.rgb(206, 198, 216)};
        ColorStateList navColors = new ColorStateList(states, colors);
        nav.setItemIconTintList(navColors);
        nav.setItemTextColor(navColors);
        nav.setItemActiveIndicatorColor(ColorStateList.valueOf(MAGENTA));
        nav.setPadding(0, 0, 0, bottomInset());
        nav.setSelectedItemId(selected);
        nav.setOnItemSelectedListener(item -> {
            if (item.getItemId() == TAB_ACTIVITIES) showActivities(false);
            if (item.getItemId() == TAB_HISTORY) showHistory(false);
            if (item.getItemId() == TAB_EXPENSES) showExpensesHome();
            return true;
        });
        return nav;
    }

    private void showPets() {
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(2);
        grid.setBackgroundColor(BG);
        grid.setPadding(dp(10), dp(10), dp(10), dp(24));
        grid.addView(petTile("Berlín", R.drawable.gato, v -> showActivities(false)));
        grid.addView(petTile("Fiona", R.drawable.conejo, v -> showHistory(false)));
        grid.addView(petTile("Bosco", R.drawable.perro, v -> showExpensesHome()));
        grid.addView(addPetTile());
        setDrawerScreen("Mis mascotas", scroll(grid), 0, false, true);
    }

    private View petTile(String name, int image, View.OnClickListener listener) {
        MaterialCardView tile = new MaterialCardView(this);
        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = getResources().getDisplayMetrics().widthPixels / 2 - dp(22);
        params.height = dp(176);
        params.setMargins(dp(6), dp(6), dp(6), dp(10));
        tile.setLayoutParams(params);
        tile.setCardBackgroundColor(petColor(name));
        tile.setRadius(dp(18));
        tile.setCardElevation(dp(1));
        FrameLayout content = new FrameLayout(this);
        ImageView photo = new ImageView(this);
        photo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        photo.setImageResource(image);
        photo.setColorFilter(Color.WHITE);
        FrameLayout.LayoutParams photoParams = new FrameLayout.LayoutParams(dp(112), dp(112), Gravity.CENTER);
        content.addView(photo, photoParams);
        TextView label = centerText(name, 16, Color.WHITE, Typeface.BOLD);
        FrameLayout.LayoutParams labelParams = new FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM);
        labelParams.setMargins(dp(12), 0, dp(12), dp(12));
        content.addView(label, labelParams);
        tile.addView(content, new FrameLayout.LayoutParams(-1, -1));
        tile.setOnClickListener(listener);
        return tile;
    }

    private int petColor(String name) {
        if (name.startsWith("Fiona")) return Color.rgb(125, 197, 205);
        if (name.startsWith("Bosco")) return Color.rgb(116, 172, 133);
        return MINT_DARK;
    }

    private View addPetTile() {
        MaterialCardView card = new MaterialCardView(this);
        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = getResources().getDisplayMetrics().widthPixels / 2 - dp(22);
        params.height = dp(176);
        params.setMargins(dp(6), dp(6), dp(6), dp(10));
        card.setLayoutParams(params);
        card.setCardBackgroundColor(Color.WHITE);
        card.setStrokeColor(Color.rgb(232, 230, 235));
        card.setStrokeWidth(dp(1));
        card.setRadius(dp(18));
        card.setCardElevation(0);
        LinearLayout tile = vbox(0);
        tile.setGravity(Gravity.CENTER);
        ImageView icon = new ImageView(this);
        icon.setImageResource(R.drawable.ic_add_24);
        icon.setColorFilter(MINT_DARK);
        tile.addView(icon, new LinearLayout.LayoutParams(dp(52), dp(52)));
        tile.addView(centerText("Agregar mascota", 15, Color.rgb(196, 196, 196), Typeface.NORMAL));
        card.addView(tile, new ViewGroup.LayoutParams(-1, -1));
        card.setOnClickListener(v -> showPetForm(false));
        return card;
    }

    private void showSearchPets() {
        LinearLayout root = vbox(0);
        root.setBackgroundColor(BG);
        root.addView(toolbar("Buscar mascota", true, false, false, false), toolbarParams());
        LinearLayout body = vbox(16);
        EditText search = input("B");
        body.addView(search, new LinearLayout.LayoutParams(-1, dp(52)));
        addGap(body, 10);
        addPersonRow(body, "Berlín", "Gato", R.drawable.gato, v -> showActivities(false));
        addPersonRow(body, "Bosco", "Perro", R.drawable.perro, v -> showActivities(false));
        root.addView(body, new LinearLayout.LayoutParams(-1, -1));
        setScreen(root);
    }

    private void showPetForm(boolean filled) {
        LinearLayout root = fullscreenRoot(16, MINT);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.addView(centerText("Datos de tu mascota", 19, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 18);
        ImageView photo = new ImageView(this);
        photo.setImageResource(filled ? R.drawable.gato : R.drawable.ic_camera_24);
        photo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        photo.setColorFilter(filled ? Color.WHITE : Color.argb(210, 255, 255, 255));
        photo.setBackground(strokeBg(Color.TRANSPARENT, Color.argb(130, 255, 255, 255), 4));
        root.addView(photo, new LinearLayout.LayoutParams(dp(124), dp(124)));
        addGap(root, 18);
        String[] fields = filled
                ? new String[]{"Berlín", "Gato      Macho", "Común Europeo      5 kg", "25/07/2013"}
                : new String[]{"Nombre", "Especie      Sexo", "Raza      Peso", "Fecha de Nacimiento"};
        for (String f : fields) {
            EditText input = input(f);
            input.setGravity(Gravity.CENTER);
            input.setBackground(bg(Color.argb(70, 255, 255, 255), 4));
            root.addView(input, new LinearLayout.LayoutParams(-1, dp(48)));
            addGap(root, 8);
        }
        addGap(root, 12);
        MaterialButton save = button("Agregar mascota", MAGENTA);
        save.setOnClickListener(v -> showPetSaved());
        root.addView(save, new LinearLayout.LayoutParams(-1, dp(56)));
        setScreen(scroll(root), MINT, MINT);
    }

    private void showPetSaved() {
        LinearLayout root = fullscreenRoot(28, MINT);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.addView(centerText("Mascota guardada ✓", 19, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 58);
        ImageView photo = new ImageView(this);
        photo.setImageResource(R.drawable.gato);
        photo.setScaleType(ImageView.ScaleType.CENTER_CROP);
        root.addView(photo, new LinearLayout.LayoutParams(dp(120), dp(120)));
        addGap(root, 12);
        root.addView(centerText("Berlín", 15, Color.WHITE, Typeface.NORMAL), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 80);
        MaterialButton continueBtn = button("Continuar", MINT_DARK);
        continueBtn.setOnClickListener(v -> showPets());
        root.addView(continueBtn, new LinearLayout.LayoutParams(-1, dp(52)));
        addGap(root, 14);
        MaterialButton add = button("Agregar otra mascota", MAGENTA);
        add.setOnClickListener(v -> showPetForm(false));
        root.addView(add, new LinearLayout.LayoutParams(-1, dp(52)));
        setScreen(root, MINT, MINT);
    }

    private void showActivities(boolean empty) {
        LinearLayout list = listBase("Fiona");
        if (empty) {
            list.addView(emptyAction("Agregar nueva actividad", R.drawable.ic_action_content_new, v -> showActivityForm(false)));
        } else {
            addEventRow(list, "Tratamiento", "Antibióticos", "30\nAbr", R.drawable.capsule_icon, v -> showActivityDetail());
            addEventRow(list, "Peluquería", "Cita en la Peluquería Tuka...", "22\nAbr", R.drawable.ic_action_medico, v -> showActivityDetail());
            addEventRow(list, "Comida", "2 kilos de Acana", "03\nMay", R.drawable.remedio, v -> showActivityDetail());
            addEventRow(list, "Accesorios", "Caña de juguete", "03\nMay", R.drawable.ic_action_agregar, v -> showActivityDetail());
        }
        setDrawerScreen("Actividades", scroll(list), TAB_ACTIVITIES, true, false);
    }

    private LinearLayout listBase(String pet) {
        LinearLayout list = vbox(12);
        list.setBackgroundColor(BG);
        MaterialCardView selector = card(SURFACE, 18, 1);
        LinearLayout petRow = hbox(14);
        ImageView paw = new ImageView(this);
        paw.setImageResource(R.drawable.ic_action_gato);
        petRow.addView(paw, new LinearLayout.LayoutParams(dp(32), dp(32)));
        LinearLayout labels = vbox(0);
        labels.addView(text("Mascota activa", 12, SUBTEXT, Typeface.BOLD));
        labels.addView(text(pet, 17, TEXT, Typeface.BOLD));
        petRow.addView(labels, new LinearLayout.LayoutParams(0, -2, 1));
        TextView swap = text("Cambiar", 13, MAGENTA, Typeface.BOLD);
        petRow.addView(swap);
        selector.addView(petRow, new ViewGroup.LayoutParams(-1, -1));
        selector.setOnClickListener(v -> showChoosePet());
        list.addView(selector, new LinearLayout.LayoutParams(-1, dp(72)));
        addGap(list, 12);
        return list;
    }

    private void showChoosePet() {
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(2);
        grid.setPadding(dp(10), dp(10), dp(10), dp(24));
        grid.addView(petTile("Berlín", R.drawable.gato, v -> showActivities(false)));
        grid.addView(petTile("Fiona", R.drawable.conejo, v -> showActivities(false)));
        grid.addView(petTile("Bosco", R.drawable.perro, v -> showActivities(false)));
        LinearLayout root = vbox(0);
        root.setBackgroundColor(BG);
        root.addView(toolbar("Elige la mascota", true, false, false, true), toolbarParams());
        root.addView(grid);
        setScreen(root);
    }

    private View emptyAction(String label, int iconRes, View.OnClickListener listener) {
        MaterialCardView card = card(SURFACE, 18, 1);
        LinearLayout row = hbox(18);
        ImageView icon = new ImageView(this);
        icon.setImageResource(iconRes);
        row.addView(icon, new LinearLayout.LayoutParams(dp(42), dp(42)));
        row.addView(text(label, 15, Color.rgb(205, 205, 205), Typeface.NORMAL));
        card.addView(row, new ViewGroup.LayoutParams(-1, -1));
        card.setOnClickListener(listener);
        return card;
    }

    private void addEventRow(LinearLayout list, String title, String desc, String date, int icon, View.OnClickListener listener) {
        MaterialCardView card = card(SURFACE, 18, 1);
        LinearLayout row = hbox(16);
        ImageView image = new ImageView(this);
        image.setImageResource(icon);
        image.setColorFilter(MINT_DARK);
        row.addView(image, new LinearLayout.LayoutParams(dp(40), dp(40)));
        LinearLayout texts = vbox(0);
        texts.addView(text(title, 15, MINT, Typeface.BOLD));
        texts.addView(text(desc, 13, TEXT, Typeface.NORMAL));
        row.addView(texts, new LinearLayout.LayoutParams(0, -2, 1));
        TextView dateView = centerText(date, 24, SUBTEXT, Typeface.BOLD);
        row.addView(dateView, new LinearLayout.LayoutParams(dp(58), -2));
        card.addView(row, new ViewGroup.LayoutParams(-1, -1));
        card.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(86));
        params.setMargins(0, 0, 0, dp(10));
        list.addView(card, params);
    }

    private void addDivider(LinearLayout list) {
        View divider = new View(this);
        divider.setBackgroundColor(DIVIDER);
        list.addView(divider, new LinearLayout.LayoutParams(-1, 1));
    }

    private void showActivityForm(boolean edit) {
        LinearLayout root = formScreen(edit ? "Editar actividad" : "Nueva actividad");
        addFormField(root, edit ? "Peluquería" : "Tipo de actividad");
        addFormArea(root, edit ? "Cita en la Peluquería Tuka a las 17:00" : "Detalles de la actividad");
        addFormField(root, "Repetir");
        addTwoFields(root, "Fecha inicio\n21/04/2016", "Fecha término\n22/04/2016");
        addFormField(root, edit ? "30€" : "Costo €");
        addActionButtons(root, v -> showActivities(false), v -> showActivities(false));
        setScreen(scroll(root));
    }

    private void showActivityDetail() {
        LinearLayout root = detailScreen("Detalle actividad");
        MaterialCardView card = card(SURFACE, 20, 1);
        LinearLayout body = vbox(18);
        body.addView(text("Peluquería", 18, MINT, Typeface.BOLD));
        body.addView(text("Cita en la Peluquería Tuka a las 17:00", 15, SUBTEXT, Typeface.NORMAL));
        addGap(body, 28);
        addTwoText(body, "Fecha inicio\n21/04/2016", "Fecha término\n22/04/2016");
        addGap(body, 24);
        body.addView(text("Repetir", 14, MINT, Typeface.BOLD));
        body.addView(text("Repetir una vez", 14, SUBTEXT, Typeface.NORMAL));
        addGap(body, 24);
        body.addView(text("Costo", 14, MINT, Typeface.BOLD));
        body.addView(text("30€", 14, SUBTEXT, Typeface.NORMAL));
        card.addView(body, new ViewGroup.LayoutParams(-1, -2));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(-1, -2);
        cardParams.setMargins(dp(16), 0, dp(16), dp(18));
        root.addView(card, cardParams);
        addActionButtons(root, v -> showActivities(false), v -> showActivityForm(true));
        setScreen(scroll(root));
    }

    private void showHistory(boolean empty) {
        LinearLayout list = listBase("Fiona");
        if (empty) {
            list.addView(emptyAction("Agregar historia veterinaria", R.drawable.ic_action_healthcare_syringe_icon, v -> showHistoryForm(false)));
        } else {
            addEventRow(list, "Fiebre", "Gastritis", "30\nAbr", R.drawable.healthcare_syringe_icon, v -> showHistoryDetail());
            addEventRow(list, "Envenenamiento", "Comió chocolate", "21\nFeb", R.drawable.sthetoscope_icon, v -> showHistoryDetail());
            addEventRow(list, "Vacunas", "Trivalente", "14\nOct", R.drawable.ic_action_healthcare_syringe_icon, v -> showHistoryDetail());
            addEventRow(list, "Análisis de sangre", "Para comprobar su estado de...", "01\nSep", R.drawable.medico, v -> showHistoryDetail());
        }
        setDrawerScreen("Historia veterinaria", scroll(list), TAB_HISTORY, true, false);
    }

    private void showHistoryForm(boolean edit) {
        LinearLayout root = formScreen(edit ? "Editar historia" : "Nueva historia");
        addFormField(root, edit ? "Análisis de sangre" : "Suceso (Vacuna, fiebre, alergia...)");
        addFormArea(root, edit ? "Para comprobar su estado de salud" : "Detalles del suceso");
        addFormArea(root, edit ? "Resultados correctos, todos los niveles normales" : "Resultados, diagnóstico, exámenes...");
        TextView files = text(edit ? "Fotos adjuntas" : "Fotos/archivos", 14, MINT, Typeface.BOLD);
        LinearLayout.LayoutParams filesParams = new LinearLayout.LayoutParams(-1, -2);
        filesParams.setMargins(dp(16), 0, dp(16), 0);
        root.addView(files, filesParams);
        TextView addFile = centerText("+", 28, Color.LTGRAY, Typeface.NORMAL);
        addFile.setBackground(strokeBg(SURFACE, OUTLINE, 12));
        LinearLayout.LayoutParams addParams = new LinearLayout.LayoutParams(dp(56), dp(56));
        addParams.setMargins(dp(16), dp(6), dp(16), dp(12));
        root.addView(addFile, addParams);
        addTwoFields(root, edit ? "Fecha\n3/04/2015" : "Fecha\n21/04/2016", edit ? "Costo\n45€" : "Costo\n€");
        addActionButtons(root, v -> showHistory(false), v -> showHistory(false));
        setScreen(scroll(root));
    }

    private void showHistoryDetail() {
        LinearLayout root = detailScreen("Detalle historia");
        MaterialCardView card = card(SURFACE, 20, 1);
        LinearLayout body = vbox(18);
        body.addView(text("Análisis de sangre", 18, MINT, Typeface.BOLD));
        body.addView(text("Para comprobar su estado de salud", 15, SUBTEXT, Typeface.NORMAL));
        addGap(body, 32);
        body.addView(text("Resultados correctos, todos los niveles normales", 15, SUBTEXT, Typeface.NORMAL));
        addGap(body, 24);
        body.addView(text("Fotos adjuntas", 14, MINT, Typeface.BOLD));
        ImageView image = new ImageView(this);
        image.setImageResource(R.drawable.ic_action_content_new);
        body.addView(image, new LinearLayout.LayoutParams(dp(48), dp(48)));
        addTwoText(body, "Fecha\n3/04/2015", "Costo\n45€");
        card.addView(body, new ViewGroup.LayoutParams(-1, -2));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(-1, -2);
        cardParams.setMargins(dp(16), 0, dp(16), dp(18));
        root.addView(card, cardParams);
        addActionButtons(root, v -> showHistory(false), v -> showHistoryForm(true));
        setScreen(scroll(root));
    }

    private LinearLayout formScreen(String title) {
        LinearLayout root = vbox(0);
        root.setBackgroundColor(BG);
        root.addView(toolbar(title, true, false, false, false), toolbarParams());
        addGap(root, 16);
        return root;
    }

    private LinearLayout detailScreen(String title) {
        LinearLayout root = vbox(0);
        root.setBackgroundColor(BG);
        root.addView(toolbar(title, true, false, false, false), toolbarParams());
        addGap(root, 28);
        return root;
    }

    private void addFormField(LinearLayout root, String hint) {
        EditText input = input(hint);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(54));
        params.setMargins(dp(16), 0, dp(16), 0);
        root.addView(input, params);
        addGap(root, 12);
    }

    private void addFormArea(LinearLayout root, String hint) {
        EditText input = input(hint);
        input.setGravity(Gravity.TOP);
        input.setPadding(dp(16), dp(12), dp(16), dp(12));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(100));
        params.setMargins(dp(16), 0, dp(16), 0);
        root.addView(input, params);
        addGap(root, 12);
    }

    private void addTwoFields(LinearLayout root, String left, String right) {
        LinearLayout row = hbox(0);
        EditText l = input(left);
        EditText r = input(right);
        row.addView(l, new LinearLayout.LayoutParams(0, dp(56), 1));
        Space gap = new Space(this);
        row.addView(gap, new LinearLayout.LayoutParams(dp(8), 1));
        row.addView(r, new LinearLayout.LayoutParams(0, dp(56), 1));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(dp(16), 0, dp(16), 0);
        root.addView(row, params);
        addGap(root, 14);
    }

    private void addTwoText(LinearLayout root, String left, String right) {
        LinearLayout row = hbox(0);
        row.addView(text(left, 14, SUBTEXT, Typeface.NORMAL), new LinearLayout.LayoutParams(0, -2, 1));
        row.addView(text(right, 14, SUBTEXT, Typeface.NORMAL), new LinearLayout.LayoutParams(0, -2, 1));
        root.addView(row);
    }

    private void addActionButtons(LinearLayout root, View.OnClickListener cancel, View.OnClickListener save) {
        LinearLayout buttons = hbox(0);
        MaterialButton left = button("Cancelar", MINT);
        left.setOnClickListener(cancel);
        MaterialButton right = button("Guardar", MAGENTA);
        right.setOnClickListener(save);
        buttons.addView(left, new LinearLayout.LayoutParams(0, dp(52), 1));
        Space gap = new Space(this);
        buttons.addView(gap, new LinearLayout.LayoutParams(dp(8), 1));
        buttons.addView(right, new LinearLayout.LayoutParams(0, dp(52), 1));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(dp(16), dp(8), dp(16), dp(16) + bottomInset());
        root.addView(buttons, params);
    }

    private void showExpensesHome() {
        LinearLayout list = listBase("Todas mis mascotas");
        addYearRow(list, "2016", v -> showExpenseBars(true));
        addYearRow(list, "2015", v -> showExpenseBars(false));
        MaterialButton species = button("Por especie", MINT);
        species.setOnClickListener(v -> showSpeciesList());
        list.addView(species, new LinearLayout.LayoutParams(-1, dp(52)));
        setDrawerScreen("Historial de gastos", scroll(list), TAB_EXPENSES, false, false);
    }

    private void addYearRow(LinearLayout list, String year, View.OnClickListener listener) {
        MaterialCardView card = card(SURFACE, 18, 1);
        LinearLayout row = hbox(18);
        row.addView(text(year, 20, MINT, Typeface.BOLD), new LinearLayout.LayoutParams(0, -2, 1));
        row.addView(text("Ver resumen", 13, MAGENTA, Typeface.BOLD));
        card.addView(row, new ViewGroup.LayoutParams(-1, -1));
        card.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(74));
        params.setMargins(0, 0, 0, dp(10));
        list.addView(card, params);
    }

    private void showExpenseBars(boolean pesos) {
        LinearLayout root = detailScreen(pesos ? "Gastos año 2016" : "Gastos año 2016");
        TextView scale = text(pesos ? "$ 0        10.000        25.000        50.000" : "€ 0        25        50        75        100", 12, SUBTEXT, Typeface.NORMAL);
        LinearLayout.LayoutParams scaleParams = new LinearLayout.LayoutParams(-1, -2);
        scaleParams.setMargins(dp(16), 0, dp(16), dp(10));
        root.addView(scale, scaleParams);
        String[] months = {"May", "Abr", "Mar", "Feb", "Ene"};
        int[] widths = {56, 92, 120, 280, 20};
        for (int i = 0; i < months.length; i++) {
            LinearLayout row = hbox(0);
            TextView bar = new TextView(this);
            bar.setBackground(bg(MAGENTA, 0));
            row.addView(bar, new LinearLayout.LayoutParams(dp(widths[i]), dp(30)));
            TextView month = text(months[i], 15, TEXT, Typeface.NORMAL);
            month.setPadding(dp(12), 0, 0, 0);
            row.addView(month, new LinearLayout.LayoutParams(0, -2, 1));
            if (months[i].equals("Feb")) {
                row.setOnClickListener(v -> showExpenseMonth(pesos));
            }
            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(-1, dp(52));
            rowParams.setMargins(dp(16), 0, dp(16), 0);
            root.addView(row, rowParams);
        }
        setScreen(scroll(root));
    }

    private void showExpenseMonth(boolean pesos) {
        LinearLayout root = detailScreen("Gastos Febrero");
        String[][] rows = {
                {"Tratamiento", "Antibióticos", pesos ? "$5,000" : "19€"},
                {"Peluquería", "Cita en la Peluquería...", pesos ? "$18,500" : "30€"},
                {"Comida", "2 kilos de Acana", pesos ? "$21,790" : "20,99€"},
                {"Vacunas", "Trivalente", pesos ? "$14,500" : "35,50€"}
        };
        for (String[] row : rows) {
            addExpenseRow(root, row[0], row[1], row[2]);
        }
        addGap(root, 14);
        LinearLayout total = hbox(0);
        total.addView(text("TOTAL", 18, MAGENTA, Typeface.BOLD), new LinearLayout.LayoutParams(0, -2, 1));
        total.addView(text(pesos ? "$59,790" : "105,49€", 18, SUBTEXT, Typeface.BOLD));
        LinearLayout.LayoutParams totalParams = new LinearLayout.LayoutParams(-1, -2);
        totalParams.setMargins(dp(16), dp(8), dp(16), dp(16) + bottomInset());
        root.addView(total, totalParams);
        setScreen(scroll(root));
    }

    private void addExpenseRow(LinearLayout root, String title, String desc, String amount) {
        MaterialCardView card = card(SURFACE, 18, 1);
        LinearLayout row = hbox(14);
        LinearLayout labels = vbox(0);
        labels.addView(text(title, 15, MINT, Typeface.BOLD));
        labels.addView(text(desc, 13, TEXT, Typeface.NORMAL));
        row.addView(labels, new LinearLayout.LayoutParams(0, -2, 1));
        row.addView(text(amount, 16, SUBTEXT, Typeface.BOLD));
        card.addView(row, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(76));
        params.setMargins(dp(16), 0, dp(16), dp(10));
        root.addView(card, params);
    }

    private void showSpeciesList() {
        LinearLayout root = detailScreen("Elige la especie");
        for (String species : new String[]{"Gato", "Perro", "Hamster"}) {
            MaterialCardView card = card(SURFACE, 18, 1);
            LinearLayout row = hbox(16);
            ImageView paw = new ImageView(this);
            paw.setImageResource(R.drawable.ic_action_gato);
            paw.setColorFilter(MINT_DARK);
            row.addView(paw, new LinearLayout.LayoutParams(dp(34), dp(34)));
            row.addView(text(species, 16, TEXT, Typeface.BOLD));
            card.addView(row, new ViewGroup.LayoutParams(-1, -1));
            card.setOnClickListener(v -> showExpensesHome());
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(74));
            params.setMargins(dp(16), 0, dp(16), dp(10));
            root.addView(card, params);
        }
        setScreen(scroll(root));
    }

    private void showAccount() {
        LinearLayout root = detailScreen("Mi cuenta");
        addInfoLine(root, "Daniela Paz");
        addInfoLine(root, "daniela@email.com");
        addInfoLine(root, "25/07/1989");
        addGap(root, 30);
        MaterialButton edit = button("Editar datos", MINT);
        edit.setOnClickListener(v -> showEditAccount());
        LinearLayout.LayoutParams editParams = new LinearLayout.LayoutParams(-1, dp(52));
        editParams.setMargins(dp(16), 0, dp(16), 0);
        root.addView(edit, editParams);
        addGap(root, 8);
        MaterialButton change = button("Cambiar contraseña", MINT);
        change.setOnClickListener(v -> showChangePassword());
        LinearLayout.LayoutParams changeParams = new LinearLayout.LayoutParams(-1, dp(52));
        changeParams.setMargins(dp(16), 0, dp(16), 0);
        root.addView(change, changeParams);
        addGap(root, 80);
        LinearLayout.LayoutParams deleteParams = new LinearLayout.LayoutParams(-1, dp(52));
        deleteParams.setMargins(dp(16), 0, dp(16), dp(16) + bottomInset());
        root.addView(button("Eliminar mi cuenta", MAGENTA), deleteParams);
        setScreen(scroll(root));
    }

    private void showEditAccount() {
        LinearLayout root = detailScreen("Editar Mi cuenta");
        addFormField(root, "Daniela Paz");
        addFormField(root, "daniela@email.com");
        addFormField(root, "25/07/1990");
        addActionButtons(root, v -> showAccount(), v -> showAccount());
        setScreen(scroll(root));
    }

    private void showChangePassword() {
        LinearLayout root = detailScreen("Cambiar contraseña");
        addFormField(root, "Antigua contraseña");
        addFormField(root, "Nueva contraseña");
        addFormField(root, "Confirmar contraseña");
        MaterialButton change = button("Cambiar", MAGENTA);
        change.setOnClickListener(v -> showAccount());
        LinearLayout.LayoutParams changeParams = new LinearLayout.LayoutParams(-1, dp(52));
        changeParams.setMargins(dp(16), dp(8), dp(16), 0);
        root.addView(change, changeParams);
        addGap(root, 8);
        MaterialButton cancel = button("Cancelar", MINT);
        cancel.setOnClickListener(v -> showAccount());
        LinearLayout.LayoutParams cancelParams = new LinearLayout.LayoutParams(-1, dp(52));
        cancelParams.setMargins(dp(16), 0, dp(16), dp(16) + bottomInset());
        root.addView(cancel, cancelParams);
        setScreen(scroll(root));
    }

    private void addInfoLine(LinearLayout root, String value) {
        MaterialCardView card = card(SURFACE, 14, 1);
        TextView row = centerText(value, 16, TEXT, Typeface.BOLD);
        card.addView(row, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(52));
        params.setMargins(dp(16), 0, dp(16), dp(8));
        root.addView(card, params);
    }

    private void showSettings() {
        LinearLayout root = detailScreen("Configuración");
        addTwoFields(root, "Unidad peso", "Kilogramos");
        addTwoFields(root, "Moneda", "Peso");
        addGap(root, 42);
        addActionButtons(root, v -> showPets(), v -> showPets());
        setScreen(scroll(root));
    }

    private void showAbout() {
        LinearLayout root = fullscreenRoot(26, MINT);
        root.setGravity(Gravity.CENTER);
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.ic_pet_calendar);
        root.addView(logo, new LinearLayout.LayoutParams(dp(92), dp(92)));
        addGap(root, 24);
        root.addView(centerText("agenda de mascotas", 20, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 10);
        root.addView(centerText("versión 1.0", 14, Color.WHITE, Typeface.NORMAL), new LinearLayout.LayoutParams(-1, -2));
        addGap(root, 120);
        root.addView(centerText("Idea/Programación Miguel Maraboli M.\nDiseño de interfaz Daniela Paz", 13, Color.WHITE, Typeface.BOLD), new LinearLayout.LayoutParams(-1, -2));
        setScreen(root, MINT, MINT);
    }

    private void addPersonRow(LinearLayout root, String title, String subtitle, int imageRes, View.OnClickListener listener) {
        LinearLayout row = hbox(0);
        ImageView image = new ImageView(this);
        image.setImageResource(imageRes);
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        row.addView(image, new LinearLayout.LayoutParams(dp(54), dp(54)));
        LinearLayout labels = vbox(0);
        labels.addView(text(title, 18, TEXT, Typeface.NORMAL));
        labels.addView(text(subtitle, 12, SUBTEXT, Typeface.NORMAL));
        row.addView(labels, new LinearLayout.LayoutParams(0, -2, 1));
        row.setOnClickListener(listener);
        root.addView(row, new LinearLayout.LayoutParams(-1, dp(76)));
        addDivider(root);
    }
}
