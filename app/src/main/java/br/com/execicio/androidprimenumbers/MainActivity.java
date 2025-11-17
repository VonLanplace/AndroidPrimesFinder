package br.com.execicio.androidprimenumbers;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView txvLabel;
    private TextView txvNum1;
    private TextView txvNum2;
    private EditText etxNum1;
    private EditText etxNum2;
    private TextView txvOut;
    private Button btnPrime;
    private ExController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txvLabel = findViewById(R.id.txvLabel);
        txvNum1 = findViewById(R.id.txvNum1);
        txvNum2 = findViewById(R.id.txvNum2);
        etxNum1 = findViewById(R.id.etxNum1);
        etxNum2 = findViewById(R.id.etxNum2);
        txvOut = findViewById(R.id.txvOut);
        btnPrime = findViewById(R.id.btnPrime);
        controller = new ExController();

        btnPrime.setOnClickListener(find -> controller.search(this));
    }

    public TextView getTxvLabel() {
        return txvLabel;
    }

    public void setTxvLabel(TextView txvLabel) {
        this.txvLabel = txvLabel;
    }

    public TextView getTxvNum1() {
        return txvNum1;
    }

    public void setTxvNum1(TextView txvNum1) {
        this.txvNum1 = txvNum1;
    }

    public TextView getTxvNum2() {
        return txvNum2;
    }

    public void setTxvNum2(TextView txvNum2) {
        this.txvNum2 = txvNum2;
    }

    public EditText getEtxNum1() {
        return etxNum1;
    }

    public void setEtxNum1(EditText etxNum1) {
        this.etxNum1 = etxNum1;
    }

    public EditText getEtxNum2() {
        return etxNum2;
    }

    public void setEtxNum2(EditText etxNum2) {
        this.etxNum2 = etxNum2;
    }

    public TextView getTxvOut() {
        return txvOut;
    }

    public void setTxvOut(TextView txvOut) {
        this.txvOut = txvOut;
    }

    public Button getBtnPrime() {
        return btnPrime;
    }

    public void setBtnPrime(Button btnPrime) {
        this.btnPrime = btnPrime;
    }

    public ExController getController() {
        return controller;
    }

    public void setController(ExController controller) {
        this.controller = controller;
    }
}