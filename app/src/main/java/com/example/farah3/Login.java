package com.example.farah3;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.farah3.Helper.massagehelper;
import com.example.farah3.Moduls.LoginModuls;

public class Login extends AppCompatActivity {
    Button btnLogin;
    EditText edUserName, edPassword, edEmail;
    CheckBox chRemember;
    TextView tvForgetPassword;

    SharedPreferences sharedPreferences;
    public static final String PREF_NAME = "LoginPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ربط عناصر الواجهة
        btnLogin = findViewById(R.id.BtnLogin);
        edPassword = findViewById(R.id.EtPassword);
        edUserName = findViewById(R.id.EtUserName);
        edEmail = findViewById(R.id.Etemail); // أضفنا الإيميل
        chRemember = findViewById(R.id.ChBoxRemember);
        tvForgetPassword = findViewById(R.id.TvForgetPassword);

        // SharedPreferences
        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // استرجاع البيانات لو موجودة
        if (sharedPreferences.contains("username")) {
            edUserName.setText(sharedPreferences.getString("username", ""));
            edEmail.setText(sharedPreferences.getString("email", ""));
            edPassword.setText(sharedPreferences.getString("password", ""));
            chRemember.setChecked(true);
        }

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = edUserName.getText().toString().trim();
                String email = edEmail.getText().toString().trim();
                String password = edPassword.getText().toString().trim();
                boolean chkRemember = chRemember.isChecked();

                // التحقق من الإدخالات
                if (username.isEmpty()) {
                    massagehelper.MakeMassage(Login.this, "أدخل اسم المستخدم").show();
                    return;
                }

                if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    massagehelper.MakeMassage(Login.this, "اكتبي الإيميل بشكل صحيح").show();
                    return;
                }

                if (password.isEmpty() || password.length() < 6) {
                    massagehelper.MakeMassage(Login.this, "كلمة المرور يجب أن لا تقل عن 6 أرقام").show();
                    return;
                }

                // كائن LoginModuls (زي ما كنت تستخدمه)
                LoginModuls loginModuls = new LoginModuls(username, password, chkRemember);

                if (loginModuls.notEmpty()) {
                    massagehelper.MakeMassage(Login.this, "Welcome to It").show();

                    // حفظ البيانات إذا تم اختيار Remember me
                    if (chkRemember) {
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("username", username);
                        editor.putString("email", email);
                        editor.putString("password", password);
                        editor.apply();
                    } else {
                        sharedPreferences.edit().clear().apply();
                    }

                    // الانتقال للشاشة الرئيسية
                    Intent intent = new Intent(Login.this, MainActivity.class);
                    intent.putExtra("username", username);
                    startActivity(intent);
                } else {
                    massagehelper.MakeMassage(Login.this, "Null value must be avoided").show();
                }
            }
        });

        // حدث عند الضغط على "نسيت كلمة المرور"
        tvForgetPassword.setOnClickListener(v -> {
            Toast.makeText(Login.this, "تم النقر على نسيت كلمة المرور", Toast.LENGTH_SHORT).show();
        });
    }
}
