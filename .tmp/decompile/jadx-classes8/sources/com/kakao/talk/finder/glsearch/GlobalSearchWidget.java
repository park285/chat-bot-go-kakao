package com.kakao.talk.finder.glsearch;

import X2.i;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.finder.glsearch.GlobalSearchWidget;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.widget.CustomEditText;
import com.kakao.talk.widget.SimpleTextWatcher;
import es.E6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1094s;
import s50.h;

/* JADX INFO: compiled from: GlobalSearchWidget.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n*\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b \u0010\u0017J\u0015\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\u001b¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001b¢\u0006\u0004\b#\u0010\u001eJ\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u001b¢\u0006\u0004\b%\u0010\u001eJ\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\u0019J\r\u0010*\u001a\u00020\n¢\u0006\u0004\b*\u0010\u0019J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020+¢\u0006\u0004\b0\u0010.J\u0015\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020+¢\u0006\u0004\b2\u0010.J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020\u001b¢\u0006\u0004\b4\u0010\u001eJ\u0015\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020\u001b¢\u0006\u0004\b6\u0010\u001eJ\u0015\u00107\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u001b¢\u0006\u0004\b7\u0010\u001eJ\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\u001b¢\u0006\u0004\b9\u0010\u001eJ5\u0010>\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001b2\u0006\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u001b¢\u0006\u0004\b>\u0010?J\u0017\u0010>\u001a\u00020\n2\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\b>\u0010BJ\u001d\u0010E\u001a\u00020\n2\u0006\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u001b¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\u00020\n2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020+¢\u0006\u0004\bL\u0010.J\u0015\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R0\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cRF\u0010j\u001a\u0010\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\n\u0018\u00010]2\u0014\u0010f\u001a\u0010\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\n\u0018\u00010]8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010_\u001a\u0004\bh\u0010a\"\u0004\bi\u0010cR*\u0010q\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010k8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0011\u0010u\u001a\u00020r8F¢\u0006\u0006\u001a\u0004\bs\u0010tR(\u0010y\u001a\u0004\u0018\u00010\u00142\b\u0010f\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bv\u0010w\"\u0004\bx\u0010\u0017¨\u0006z"}, d2 = {"Lcom/kakao/talk/finder/glsearch/GlobalSearchWidget;", "Lcom/kakao/talk/theme/widget/ThemeLinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/content/res/TypedArray;", "typedArray", "", "initialize", "(Landroid/content/res/TypedArray;)V", "Lcom/kakao/talk/widget/CustomEditText;", "n", "(Lcom/kakao/talk/widget/CustomEditText;Landroid/content/res/TypedArray;)V", "Landroid/widget/ImageView;", "clearImg", "p", "(Landroid/widget/ImageView;Landroid/content/res/TypedArray;)V", "", "str", "l", "(Ljava/lang/String;)V", "m", "()V", "g", "", "maxLength", "setMaxLength", "(I)V", "hint", "setHint", "resId", "imeOptions", "setImeOptions", "type", "setInputType", "Landroid/view/View;", "getView", "()Landroid/view/View;", "hideSoftInput", "showSoftInput", "", "enabled", "setEnabled", "(Z)V", "hide", "h", "singleLine", "setSingleLine", "minLines", "setMinLines", "maxLines", "setMaxLines", "setTextSize", "gravity", "setEditTextGravity", "paddingStart", "paddingTop", "paddingEnd", "paddingBottom", "setImageViewDrawable", "(IIIII)V", "Landroid/graphics/drawable/Drawable;", "drawable", "(Landroid/graphics/drawable/Drawable;)V", "width", "height", "setImageViewSize", "(II)V", "Landroid/widget/ImageView$ScaleType;", "scaleType", "setImageViewScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "enable", "setClearImageVisibility", "Landroid/text/TextWatcher;", "watcher", "addTextChangedListener", "(Landroid/text/TextWatcher;)V", "C", "Landroid/text/TextWatcher;", "textWatcher", "Les/E6;", "D", "Les/E6;", "binding", "E", "I", "F", "Z", "clearButtonEnabled", "Lkotlin/Function1;", "G", "Lkotlin/jvm/functions/Function1;", "getClearListener", "()Lkotlin/jvm/functions/Function1;", "setClearListener", "(Lkotlin/jvm/functions/Function1;)V", "clearListener", "Landroid/text/Editable;", "value", "H", "getAfterTextChangedListener", "setAfterTextChangedListener", "afterTextChangedListener", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "getQrButtonListener", "()Lkotlin/jvm/functions/Function0;", "setQrButtonListener", "(Lkotlin/jvm/functions/Function0;)V", "qrButtonListener", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "editText", "getText", "()Ljava/lang/String;", "setText", "text", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class GlobalSearchWidget extends ThemeLinearLayout {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public TextWatcher textWatcher;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public E6 binding;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int maxLength;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public boolean clearButtonEnabled;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Function1<? super GlobalSearchWidget, Unit> clearListener;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public Function1<? super Editable, Unit> afterTextChangedListener;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public Function0<Unit> qrButtonListener;

    /* JADX INFO: compiled from: GlobalSearchWidget.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/finder/glsearch/GlobalSearchWidget$a", "Lcom/kakao/talk/widget/SimpleTextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements SimpleTextWatcher {
        public a() {
        }

        public void afterTextChanged(Editable s) {
            Intrinsics.j(s, "s");
            Function1<Editable, Unit> afterTextChangedListener = GlobalSearchWidget.this.getAfterTextChangedListener();
            if (afterTextChangedListener != null) {
                afterTextChangedListener.invoke(s);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SimpleTextWatcher.DefaultImpls.beforeTextChanged(this, charSequence, i, i2, i3);
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SimpleTextWatcher.DefaultImpls.onTextChanged(this, charSequence, i, i2, i3);
        }
    }

    /* JADX INFO: compiled from: GlobalSearchWidget.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/kakao/talk/finder/glsearch/GlobalSearchWidget$b", "Lcom/kakao/talk/widget/SimpleTextWatcher;", "", "s", "", "start", "before", "count", "", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements SimpleTextWatcher {
        public b() {
        }

        public void afterTextChanged(Editable editable) {
            SimpleTextWatcher.DefaultImpls.afterTextChanged(this, editable);
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SimpleTextWatcher.DefaultImpls.beforeTextChanged(this, charSequence, i, i2, i3);
        }

        public void onTextChanged(CharSequence s, int start, int before, int count) {
            Intrinsics.j(s, "s");
            if (GlobalSearchWidget.this.clearButtonEnabled) {
                E6 e6 = GlobalSearchWidget.this.binding;
                if (e6 == null) {
                    Intrinsics.B("binding");
                    e6 = null;
                }
                ImageButton imageButton = e6.b;
                Intrinsics.i(imageButton, "btnClear");
                h.p(imageButton, s.length() > 0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalSearchWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        this.clearButtonEnabled = true;
        initialize(context.obtainStyledAttributes(attributeSet, Kd.a.A0));
    }

    public static final void i(GlobalSearchWidget globalSearchWidget, View view) {
        Function0<Unit> function0 = globalSearchWidget.qrButtonListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"PrivateResource"})
    private final void initialize(TypedArray typedArray) {
        if (isInEditMode()) {
            return;
        }
        E6 e6C = E6.c(LayoutInflater.from(getContext()), this, true);
        this.binding = e6C;
        E6 e6 = null;
        if (e6C == null) {
            Intrinsics.B("binding");
            e6C = null;
        }
        CustomEditText customEditText = e6C.d;
        customEditText.setUseActionDone(false);
        Intrinsics.g(customEditText);
        n(customEditText, typedArray);
        E6 e62 = this.binding;
        if (e62 == null) {
            Intrinsics.B("binding");
            e62 = null;
        }
        e62.e.setOnClickListener(new View.OnClickListener() { // from class: CA.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlobalSearchWidget.i(this.C, view);
            }
        });
        E6 e63 = this.binding;
        if (e63 == null) {
            Intrinsics.B("binding");
        } else {
            e6 = e63;
        }
        ImageButton imageButton = e6.b;
        Intrinsics.g(imageButton);
        p(imageButton, typedArray);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: CA.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlobalSearchWidget.j(this.C, view);
            }
        });
        this.textWatcher = new a();
        this.clearListener = new Function1() { // from class: CA.c
            public final Object invoke(Object obj) {
                return GlobalSearchWidget.k(this.C, (GlobalSearchWidget) obj);
            }
        };
        setMaxLength(100);
    }

    public static final void j(GlobalSearchWidget globalSearchWidget, View view) {
        E6 e6 = globalSearchWidget.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setText("");
        Function1<? super GlobalSearchWidget, Unit> function1 = globalSearchWidget.clearListener;
        if (function1 != null) {
            function1.invoke(globalSearchWidget);
        }
    }

    public static final Unit k(GlobalSearchWidget globalSearchWidget, GlobalSearchWidget globalSearchWidget2) {
        Intrinsics.j(globalSearchWidget2, "it");
        E6 e6 = globalSearchWidget.binding;
        E6 e62 = null;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        Context context = e6.d.getContext();
        E6 e63 = globalSearchWidget.binding;
        if (e63 == null) {
            Intrinsics.B("binding");
        } else {
            e62 = e63;
        }
        C1094s.j(context, e62.d, 0, null, 12, null);
        return Unit.a;
    }

    public static final boolean o(GlobalSearchWidget globalSearchWidget, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6 && (keyEvent == null || keyEvent.getKeyCode() != 66)) {
            return false;
        }
        globalSearchWidget.hideSoftInput();
        return true;
    }

    public final void addTextChangedListener(TextWatcher watcher) {
        Intrinsics.j(watcher, "watcher");
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.addTextChangedListener(watcher);
    }

    public final void g() {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.clearFocus();
    }

    public final Function1<Editable, Unit> getAfterTextChangedListener() {
        return this.afterTextChangedListener;
    }

    public final Function1<GlobalSearchWidget, Unit> getClearListener() {
        return this.clearListener;
    }

    public final EditText getEditText() {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        CustomEditText customEditText = e6.d;
        Intrinsics.i(customEditText, "editText");
        return customEditText;
    }

    public final Function0<Unit> getQrButtonListener() {
        return this.qrButtonListener;
    }

    public final String getText() {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        return e6.d.getText().toString();
    }

    public final View getView() {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        View childAt = e6.getRoot().getChildAt(0);
        Intrinsics.i(childAt, "getChildAt(...)");
        return childAt;
    }

    public final void h(boolean hide) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        ImageButton imageButton = e6.e;
        Intrinsics.i(imageButton, "qrBtn");
        h.p(imageButton, !hide);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideSoftInput() {
        Context context = getContext();
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        C1094s.d(context, e6.d);
    }

    public final void l(String str) {
        E6 e6 = this.binding;
        TextWatcher textWatcher = null;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        CustomEditText customEditText = e6.d;
        TextWatcher textWatcher2 = this.textWatcher;
        if (textWatcher2 == null) {
            Intrinsics.B("textWatcher");
            textWatcher2 = null;
        }
        customEditText.removeTextChangedListener(textWatcher2);
        E6 e62 = this.binding;
        if (e62 == null) {
            Intrinsics.B("binding");
            e62 = null;
        }
        e62.d.setText(str);
        if (str == null) {
            return;
        }
        int length = str.length();
        try {
            if (this.maxLength > 0) {
                try {
                    E6 e63 = this.binding;
                    if (e63 == null) {
                        Intrinsics.B("binding");
                        e63 = null;
                    }
                    e63.d.setSelection(Math.min(this.maxLength, length));
                } catch (IndexOutOfBoundsException unused) {
                    E6 e64 = this.binding;
                    if (e64 == null) {
                        Intrinsics.B("binding");
                        e64 = null;
                    }
                    e64.d.setSelection(Math.min(this.maxLength - 1, length));
                }
            } else {
                E6 e65 = this.binding;
                if (e65 == null) {
                    Intrinsics.B("binding");
                    e65 = null;
                }
                e65.d.setSelection(length);
            }
        } catch (IndexOutOfBoundsException unused2) {
        }
        E6 e66 = this.binding;
        if (e66 == null) {
            Intrinsics.B("binding");
            e66 = null;
        }
        CustomEditText customEditText2 = e66.d;
        TextWatcher textWatcher3 = this.textWatcher;
        if (textWatcher3 == null) {
            Intrinsics.B("textWatcher");
        } else {
            textWatcher = textWatcher3;
        }
        customEditText2.addTextChangedListener(textWatcher);
    }

    public final void m() {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.requestFocus();
    }

    public final void n(CustomEditText customEditText, TypedArray typedArray) {
        customEditText.setGravity(16);
        customEditText.setImeOptions(268435459);
        customEditText.setTextSize(0, customEditText.getResources().getDimension(2131165989));
        customEditText.setHintTextColor(F2.h.d(customEditText.getResources(), 2131100599, (Resources.Theme) null));
        if (typedArray != null) {
            CharSequence string = typedArray.getString(4);
            if (string == null || string.length() == 0) {
                string = null;
            }
            if (string == null) {
                string = customEditText.getContext().getString(2132024892);
                Intrinsics.i(string, "getString(...)");
            }
            customEditText.setHint(string);
            customEditText.setHintTextColor(typedArray.getColor(1, F2.h.d(customEditText.getResources(), 2131100599, (Resources.Theme) null)));
            if (typedArray.hasValue(2)) {
                customEditText.setTextColor(typedArray.getColor(2, F2.h.d(customEditText.getResources(), 2131102576, (Resources.Theme) null)));
            }
        }
        customEditText.addTextChangedListener(new b());
        customEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: CA.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return GlobalSearchWidget.o(this.C, textView, i, keyEvent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(ImageView clearImg, TypedArray typedArray) {
        int resourceId;
        if (typedArray == null || !typedArray.hasValue(0) || (resourceId = typedArray.getResourceId(0, 0)) <= 0) {
            return;
        }
        i.c(clearImg, D2.b.getColorStateList(getContext(), resourceId));
    }

    public final void setAfterTextChangedListener(Function1<? super Editable, Unit> function1) {
        this.afterTextChangedListener = function1;
        TextWatcher textWatcher = this.textWatcher;
        if (textWatcher == null) {
            Intrinsics.B("textWatcher");
            textWatcher = null;
        }
        addTextChangedListener(textWatcher);
    }

    public final void setClearImageVisibility(boolean enable) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        ImageButton imageButton = e6.b;
        Intrinsics.i(imageButton, "btnClear");
        h.p(imageButton, enable);
    }

    public final void setClearListener(Function1<? super GlobalSearchWidget, Unit> function1) {
        this.clearListener = function1;
    }

    public final void setEditTextGravity(int gravity) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setGravity(gravity);
    }

    public void setEnabled(boolean enabled) {
        E6 e6 = this.binding;
        E6 e62 = null;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setEnabled(enabled);
        if (enabled) {
            return;
        }
        E6 e63 = this.binding;
        if (e63 == null) {
            Intrinsics.B("binding");
        } else {
            e62 = e63;
        }
        ImageButton imageButton = e62.b;
        Intrinsics.i(imageButton, "btnClear");
        h.e(imageButton);
    }

    public final void setHint(String hint) {
        Intrinsics.j(hint, "hint");
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setHint(hint);
    }

    public final void setImageViewDrawable(int resId, int paddingStart, int paddingTop, int paddingEnd, int paddingBottom) {
        E6 e6 = this.binding;
        E6 e62 = null;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.b.setImageResource(resId);
        E6 e63 = this.binding;
        if (e63 == null) {
            Intrinsics.B("binding");
        } else {
            e62 = e63;
        }
        e62.b.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
    }

    public final void setImageViewScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.j(scaleType, "scaleType");
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.b.setScaleType(scaleType);
    }

    public final void setImageViewSize(int width, int height) {
        E6 e6 = this.binding;
        E6 e62 = null;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        ViewGroup.LayoutParams layoutParams = e6.b.getLayoutParams();
        Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.width = width;
        layoutParams2.height = height;
        E6 e63 = this.binding;
        if (e63 == null) {
            Intrinsics.B("binding");
        } else {
            e62 = e63;
        }
        e62.b.setLayoutParams(layoutParams2);
    }

    public final void setImeOptions(int imeOptions) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setImeOptions(imeOptions);
    }

    public final void setInputType(int type) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setInputType(type);
    }

    public final void setMaxLength(int maxLength) {
        if (maxLength <= 0) {
            return;
        }
        this.maxLength = maxLength;
        InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(maxLength)};
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setFilters(inputFilterArr);
    }

    public final void setMaxLines(int maxLines) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setMaxLines(maxLines);
    }

    public final void setMinLines(int minLines) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setMinLines(minLines);
    }

    public final void setQrButtonListener(Function0<Unit> function0) {
        this.qrButtonListener = function0;
    }

    public final void setSingleLine(boolean singleLine) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setSingleLine(singleLine);
    }

    public final void setText(String str) {
        l(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTextSize(int resId) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setTextSize(0, getContext().getResources().getDimension(resId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showSoftInput() {
        Context context = getContext();
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        C1094s.j(context, e6.d, 0, null, 12, null);
    }

    public final void setHint(int resId) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.d.setHint(resId);
    }

    public final void setImageViewDrawable(Drawable drawable) {
        E6 e6 = this.binding;
        if (e6 == null) {
            Intrinsics.B("binding");
            e6 = null;
        }
        e6.b.setImageDrawable(drawable);
    }
}
