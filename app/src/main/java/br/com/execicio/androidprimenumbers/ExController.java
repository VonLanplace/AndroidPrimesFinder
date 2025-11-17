package br.com.execicio.androidprimenumbers;

import android.util.Log;

public class ExController {
    public ExController() {
        super();
    }

    public void search(MainActivity mainActivity) {
        if (!validateFields(mainActivity)) {
            clearFields(mainActivity);
            return;
        }

        int greater = Integer.parseInt(mainActivity.getEtxNum1().getText().toString());
        int lower = Integer.parseInt(mainActivity.getEtxNum2().getText().toString());

        if (greater < lower) {
            int aux = greater;
            greater = lower;
            lower = aux;
        }

        if (greater > 50 || lower < 0) {
            fail(mainActivity);
            return;
        }

        StringBuffer buffer = new StringBuffer();
        for (int i = lower + 1; i < greater; i++) {
            if (isPrime(i)) {
                buffer.append(i).append(",");
            }
        }

        if (buffer.toString().isEmpty()) {
            buffer.append(mainActivity.getString(R.string.no_primes));
        }

        mainActivity.getTxvOut().setText(buffer.toString());
        //TODO
    }

    private boolean isPrime(int number) {
        switch (number) {
            case 1:
            case 2:
                return true;
            default:
                for (int i = 2; i < number; i++) {
                    if (number % i == 0) return false;
                }
        }
        return true;
    }

    private void clearFields(MainActivity mainActivity) {
        mainActivity.getEtxNum1().setText("");
        mainActivity.getEtxNum2().setText("");
    }

    private void fail(MainActivity mainActivity) {
        clearFields(mainActivity);
        mainActivity.getTxvOut().setText(mainActivity.getString(R.string.invalid_num));
        mainActivity.getTxvOut().requestFocus();
    }

    private boolean validateFields(MainActivity mainActivity) {
        if (mainActivity.getEtxNum1().getText().toString().isEmpty()) {
            Log.e("num1-invalid",
                    mainActivity.getString(R.string.invalid_num));
            fail(mainActivity);
            return false;
        }
        if (mainActivity.getEtxNum2().getText().toString().isEmpty()) {
            Log.e("num2-invalid",
                    mainActivity.getString(R.string.invalid_num));
            fail(mainActivity);
            return false;
        }
        return true;
    }
}
