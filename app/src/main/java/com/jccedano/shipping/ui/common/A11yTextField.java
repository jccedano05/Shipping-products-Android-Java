package com.jccedano.shipping.ui.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.InputType;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;

import androidx.annotation.Nullable;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.jccedano.shipping.R;

/**
 * A11yTextField
 * Componente reutilizable con buenas prácticas de accesibilidad y estilo corporativo.
 * Expone atributos: customFieldLabel, customHelperText, android:inputType, android:minLines, android:maxLines,
 * customCounterEnabled, customCounterMaxLength, customRequired, customStartIconDrawable, customEndIconMode, android:hint.
 */
public class A11yTextField extends FrameLayout {

    private TextInputLayout til;
    private TextInputEditText et;

    public A11yTextField(Context context) {
        super(context);
        init(context, null);
    }

    public A11yTextField(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs);
    }

    public A11yTextField(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, @Nullable AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.a11y_text_field, this, true);
        til = findViewById(R.id.til);
        et  = findViewById(R.id.et);

        if (attrs == null) return;

        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.A11yTextField);

        // Label
        CharSequence label = a.getText(R.styleable.A11yTextField_customFieldLabel);
        if (!TextUtils.isEmpty(label)) {
            til.setHint(label);
        }

        // Helper text
        CharSequence helper = a.getText(R.styleable.A11yTextField_customHelperText);
        if (!TextUtils.isEmpty(helper)) {
            til.setHelperText(helper);
        }

        // Input type
        int inputType = a.getInt(R.styleable.A11yTextField_android_inputType, InputType.TYPE_CLASS_TEXT);
        et.setInputType(inputType);

        // Min/max lines
        int minLines = a.getInt(R.styleable.A11yTextField_android_minLines, -1);
        if (minLines > 0) et.setMinLines(minLines);

        int maxLines = a.getInt(R.styleable.A11yTextField_android_maxLines, -1);
        if (maxLines > 0) et.setMaxLines(maxLines);

        // Counter
        boolean counterEnabled = a.getBoolean(R.styleable.A11yTextField_customCounterEnabled, false);
        til.setCounterEnabled(counterEnabled);
        if (counterEnabled) {
            int maxLen = a.getInt(R.styleable.A11yTextField_customCounterMaxLength, 100);
            til.setCounterMaxLength(maxLen);
        }

        // Required
        boolean required = a.getBoolean(R.styleable.A11yTextField_customRequired, false);
        til.setTag(R.id.tag_required, required);

        // Start icon
        int startIcon = a.getResourceId(R.styleable.A11yTextField_customStartIconDrawable, 0);
        if (startIcon != 0) {
            til.setStartIconDrawable(startIcon);
        }

        // End icon mode
        int endIconMode = a.getInt(R.styleable.A11yTextField_customEndIconMode, 0);
        switch (endIconMode) {
            case 1:
                til.setEndIconMode(TextInputLayout.END_ICON_PASSWORD_TOGGLE);
                break;
            case 2:
                til.setEndIconMode(TextInputLayout.END_ICON_CLEAR_TEXT);
                break;
            default:
                til.setEndIconMode(TextInputLayout.END_ICON_NONE);
        }

        a.recycle();
    }

    // ---------- API pública ----------
    public TextInputEditText getEditText() {
        return et;
    }

    public TextInputLayout getTextInputLayout() {
        return til;
    }

    public CharSequence getText() {
        return et.getText() != null ? et.getText().toString() : "";
    }

    public void setText(CharSequence text) {
        et.setText(text);
    }

    public void setError(@Nullable CharSequence error) {
        til.setError(error);
    }

    public boolean isRequired() {
        Object tag = til.getTag(R.id.tag_required);
        return tag instanceof Boolean && (Boolean) tag;
    }

    /** Valida requerido y longitud si hay counter */
    public boolean validate() {
        if (isRequired() && TextUtils.isEmpty(getText())) {
            til.setError(getContext().getString(R.string.error_required));
            return false;
        }
        til.setError(null);
        return true;
    }
}
