package com.kakao.talk.core.ui.widget;

import IZ.a2;
import S2.i0;
import S2.o;
import S2.o0;
import S2.q;
import android.R;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.B;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.TdTextField;
import com.kakao.talk.core.ui.widget.a;
import h3.C3035a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import nr.F;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;

/* JADX INFO: compiled from: TdTextField.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010*\u0002Ð\u0001\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0010é\u0002ê\u0002ë\u0002ì\u0002í\u0002î\u0002ï\u0002ð\u0002B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u000fJ\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u000fJ\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\u000fJ\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\u000fJ\u000f\u0010)\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\u000fJ\u000f\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\u000fJ\u000f\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010\u000fJ\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u001aH\u0002¢\u0006\u0004\b-\u0010\u001fJ\u0019\u0010/\u001a\u00020\r2\b\b\u0002\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u0010\u001fJ\u000f\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u0010\u000fJ\u0019\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002032\u0006\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010\u000fJ\u000f\u0010:\u001a\u00020\rH\u0002¢\u0006\u0004\b:\u0010\u000fJ\u000f\u0010;\u001a\u00020\rH\u0002¢\u0006\u0004\b;\u0010\u000fJ\u000f\u0010<\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010\u000fJ\u0017\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\b>\u0010\u001fJ\u0017\u0010?\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\b?\u0010\u001fJ\u0017\u0010@\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\b@\u0010\u001fJ\u0017\u0010A\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\bA\u0010\u001fJ\u0017\u0010B\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\bB\u0010\u001fJ\u0017\u0010C\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\bC\u0010\u001fJ\u001f\u0010F\u001a\u00020\r2\u0006\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\bH\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\r2\u0006\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010GJ\u000f\u0010I\u001a\u00020\rH\u0002¢\u0006\u0004\bI\u0010\u000fJ\u001f\u0010M\u001a\u00020\r2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u001aH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\rH\u0002¢\u0006\u0004\bO\u0010\u000fJ\u0019\u0010R\u001a\u00020P2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\rH\u0014¢\u0006\u0004\bT\u0010\u000fJ\u000f\u0010U\u001a\u00020\rH\u0014¢\u0006\u0004\bU\u0010\u000fJ\u0015\u0010W\u001a\u00020\r2\u0006\u0010V\u001a\u00020\u001a¢\u0006\u0004\bW\u0010\u001fJ\u0015\u0010Y\u001a\u00020\r2\u0006\u0010X\u001a\u00020\b¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\r2\b\b\u0001\u0010[\u001a\u00020\b¢\u0006\u0004\b\\\u0010ZJ\u0017\u0010^\u001a\u00020\r2\b\b\u0001\u0010]\u001a\u00020\b¢\u0006\u0004\b^\u0010ZJ\u0017\u0010`\u001a\u00020\r2\b\b\u0001\u0010_\u001a\u00020\b¢\u0006\u0004\b`\u0010ZJ\u0015\u0010b\u001a\u00020\r2\u0006\u0010a\u001a\u00020\b¢\u0006\u0004\bb\u0010ZJ\u0015\u0010d\u001a\u00020\r2\u0006\u0010c\u001a\u00020P¢\u0006\u0004\bd\u0010eJ\u0017\u0010d\u001a\u00020\r2\b\b\u0001\u00106\u001a\u00020\b¢\u0006\u0004\bd\u0010ZJ\u0015\u0010g\u001a\u00020\r2\u0006\u0010f\u001a\u00020P¢\u0006\u0004\bg\u0010eJ\u0015\u0010i\u001a\u00020\r2\u0006\u0010h\u001a\u00020\b¢\u0006\u0004\bi\u0010ZJ\r\u0010j\u001a\u00020\b¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\b¢\u0006\u0004\bl\u0010kJ\u0015\u0010o\u001a\u00020\r2\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\r¢\u0006\u0004\bq\u0010\u000fJ\r\u0010r\u001a\u00020\r¢\u0006\u0004\br\u0010\u000fJ\u0015\u0010t\u001a\u00020\r2\u0006\u0010s\u001a\u00020m¢\u0006\u0004\bt\u0010pJ\u0017\u0010v\u001a\u00020\r2\b\u0010u\u001a\u0004\u0018\u000101¢\u0006\u0004\bv\u0010wJ\u0017\u0010x\u001a\u00020\r2\b\u0010u\u001a\u0004\u0018\u000101¢\u0006\u0004\bx\u0010wJ\u0015\u0010y\u001a\u00020\r2\u0006\u00106\u001a\u00020\b¢\u0006\u0004\by\u0010ZJ\u0015\u0010z\u001a\u00020\r2\u0006\u00106\u001a\u00020\b¢\u0006\u0004\bz\u0010ZJ\u0015\u0010}\u001a\u00020\r2\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J\u0018\u0010\u0080\u0001\u001a\u00020\r2\u0006\u0010|\u001a\u00020\u007f¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0018\u0010\u0083\u0001\u001a\u00020\r2\u0007\u0010\u0082\u0001\u001a\u00020\b¢\u0006\u0005\b\u0083\u0001\u0010ZJ\u0018\u0010\u0085\u0001\u001a\u00020\r2\u0007\u0010\u0084\u0001\u001a\u00020P¢\u0006\u0005\b\u0085\u0001\u0010eJ\u0019\u0010\u0086\u0001\u001a\u00020\r2\b\u0010u\u001a\u0004\u0018\u000101¢\u0006\u0005\b\u0086\u0001\u0010wJ\u0019\u0010\u0087\u0001\u001a\u00020\r2\b\u0010u\u001a\u0004\u0018\u000101¢\u0006\u0005\b\u0087\u0001\u0010wJ\u0017\u0010\u0088\u0001\u001a\u00020\r2\u0006\u00106\u001a\u00020\b¢\u0006\u0005\b\u0088\u0001\u0010ZJ\u0017\u0010\u0089\u0001\u001a\u00020\r2\u0006\u00106\u001a\u00020\b¢\u0006\u0005\b\u0089\u0001\u0010ZJ\u0017\u0010\u008a\u0001\u001a\u00020\r2\u0006\u0010|\u001a\u00020{¢\u0006\u0005\b\u008a\u0001\u0010~J\u0018\u0010\u008b\u0001\u001a\u00020\r2\u0006\u0010|\u001a\u00020\u007f¢\u0006\u0006\b\u008b\u0001\u0010\u0081\u0001J\u0018\u0010\u008c\u0001\u001a\u00020\r2\u0007\u0010\u0082\u0001\u001a\u00020\b¢\u0006\u0005\b\u008c\u0001\u0010ZJ\u0018\u0010\u008d\u0001\u001a\u00020\r2\u0007\u0010\u0084\u0001\u001a\u00020P¢\u0006\u0005\b\u008d\u0001\u0010eJ\u0019\u0010\u008e\u0001\u001a\u00020\r2\b\u0010u\u001a\u0004\u0018\u000101¢\u0006\u0005\b\u008e\u0001\u0010wJ\u0019\u0010\u008f\u0001\u001a\u00020\r2\b\u0010u\u001a\u0004\u0018\u000101¢\u0006\u0005\b\u008f\u0001\u0010wJ\u0017\u0010\u0090\u0001\u001a\u00020\r2\u0006\u00106\u001a\u00020\b¢\u0006\u0005\b\u0090\u0001\u0010ZJ\u0017\u0010\u0091\u0001\u001a\u00020\r2\u0006\u00106\u001a\u00020\b¢\u0006\u0005\b\u0091\u0001\u0010ZJ\u0017\u0010\u0092\u0001\u001a\u00020\r2\u0006\u0010|\u001a\u00020{¢\u0006\u0005\b\u0092\u0001\u0010~J\u0018\u0010\u0093\u0001\u001a\u00020\r2\u0006\u0010|\u001a\u00020\u007f¢\u0006\u0006\b\u0093\u0001\u0010\u0081\u0001J\u0018\u0010\u0094\u0001\u001a\u00020\r2\u0007\u0010\u0082\u0001\u001a\u00020\b¢\u0006\u0005\b\u0094\u0001\u0010ZJ\u0018\u0010\u0095\u0001\u001a\u00020\r2\u0007\u0010\u0084\u0001\u001a\u00020P¢\u0006\u0005\b\u0095\u0001\u0010eJ\u001a\u0010\u0098\u0001\u001a\u00020\r2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009b\u0001\u001a\u00030\u009a\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001a\u0010\u009f\u0001\u001a\u00020\r2\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0019\u0010¢\u0001\u001a\u00020\r2\u0007\u0010|\u001a\u00030¡\u0001¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001a\u0010¦\u0001\u001a\u00020\r2\b\u0010¥\u0001\u001a\u00030¤\u0001¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001b\u0010©\u0001\u001a\u00020\r2\u0007\u0010|\u001a\u00030¨\u0001H\u0007¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0011\u0010«\u0001\u001a\u00020\rH\u0014¢\u0006\u0005\b«\u0001\u0010\u000fJ\u0017\u0010¬\u0001\u001a\u00020\r2\u0006\u0010L\u001a\u00020\u001a¢\u0006\u0005\b¬\u0001\u0010\u001fJ\u000f\u0010\u00ad\u0001\u001a\u00020\r¢\u0006\u0005\b\u00ad\u0001\u0010\u000fJ4\u0010°\u0001\u001a\u00020\r2\t\b\u0002\u0010®\u0001\u001a\u00020\b2\u0017\b\u0002\u0010|\u001a\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\r\u0018\u00010¯\u0001¢\u0006\u0006\b°\u0001\u0010±\u0001J\u000f\u0010²\u0001\u001a\u00020\r¢\u0006\u0005\b²\u0001\u0010\u000fJ \u0010µ\u0001\u001a\u00020\r2\u000e\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\r0³\u0001¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0019\u0010·\u0001\u001a\u00020\r2\u0006\u0010L\u001a\u00020\u001aH\u0016¢\u0006\u0005\b·\u0001\u0010\u001fJ\u0013\u0010¹\u0001\u001a\u00030¸\u0001H\u0014¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001e\u0010¼\u0001\u001a\u00020\r2\n\u0010»\u0001\u001a\u0005\u0018\u00010¸\u0001H\u0014¢\u0006\u0006\b¼\u0001\u0010½\u0001R\u0017\u0010À\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010¿\u0001R\u001b\u0010Ã\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010Â\u0001R\u0017\u0010Ä\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00100R\u001a\u0010Æ\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010Å\u0001R\u001a\u0010Ç\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010Å\u0001R\u0017\u0010È\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010FR\u0019\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010É\u0001R \u0010Î\u0001\u001a\u00030Ê\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u001e\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R\u0017\u0010Ï\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0017\u0010Ò\u0001\u001a\u00030Ð\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010Ñ\u0001R\u001f\u0010×\u0001\u001a\u00030Ó\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b'\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u001f\u0010Ü\u0001\u001a\u00030Ø\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b-\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u001f\u0010á\u0001\u001a\u00030Ý\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b%\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001R0\u0010ç\u0001\u001a\u00020P2\u0007\u0010â\u0001\u001a\u00020P8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0005\bæ\u0001\u0010eR0\u0010ê\u0001\u001a\u00020P2\u0007\u0010â\u0001\u001a\u00020P8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010ã\u0001\u001a\u0006\bè\u0001\u0010å\u0001\"\u0005\bé\u0001\u0010eR1\u0010î\u0001\u001a\u00020P2\u0007\u0010â\u0001\u001a\u00020P8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bë\u0001\u0010ã\u0001\u001a\u0006\bì\u0001\u0010å\u0001\"\u0005\bí\u0001\u0010eR2\u0010X\u001a\u00030ï\u00012\b\u0010â\u0001\u001a\u00030ï\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u0016\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001\"\u0006\bó\u0001\u0010ô\u0001R3\u0010û\u0001\u001a\u00030õ\u00012\b\u0010â\u0001\u001a\u00030õ\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u0019\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001R3\u0010\u0082\u0002\u001a\u00030ü\u00012\b\u0010â\u0001\u001a\u00030ü\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b(\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R3\u0010\u0085\u0002\u001a\u00030ü\u00012\b\u0010â\u0001\u001a\u00030ü\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u0012\u0010ý\u0001\u001a\u0006\b\u0083\u0002\u0010ÿ\u0001\"\u0006\b\u0084\u0002\u0010\u0081\u0002R.\u0010\u0088\u0002\u001a\u00020\b2\u0007\u0010â\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0014\n\u0004\b$\u00100\u001a\u0005\b\u0086\u0002\u0010k\"\u0005\b\u0087\u0002\u0010ZR/\u0010\u008c\u0002\u001a\u00020\b2\u0007\u0010â\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0089\u0002\u00100\u001a\u0005\b\u008a\u0002\u0010k\"\u0005\b\u008b\u0002\u0010ZR4\u0010\u0094\u0002\u001a\u00030\u008d\u00022\b\u0010â\u0001\u001a\u00030\u008d\u00028\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0006\b\u0092\u0002\u0010\u0093\u0002R/\u0010\u0098\u0002\u001a\u00020\b2\u0007\u0010â\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0095\u0002\u00100\u001a\u0005\b\u0096\u0002\u0010k\"\u0005\b\u0097\u0002\u0010ZR/\u0010\u009c\u0002\u001a\u00020\b2\u0007\u0010â\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0099\u0002\u00100\u001a\u0005\b\u009a\u0002\u0010k\"\u0005\b\u009b\u0002\u0010ZR/\u0010\u009e\u0002\u001a\u00020\u001a2\u0007\u0010â\u0001\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0002\u0010F\u001a\u0005\b\u009e\u0002\u0010\u001c\"\u0005\b\u009f\u0002\u0010\u001fR8\u0010§\u0002\u001a\u0005\u0018\u00010 \u00022\n\u0010â\u0001\u001a\u0005\u0018\u00010 \u00028\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002\"\u0006\b¥\u0002\u0010¦\u0002R8\u0010«\u0002\u001a\u0005\u0018\u00010 \u00022\n\u0010â\u0001\u001a\u0005\u0018\u00010 \u00028\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¨\u0002\u0010¢\u0002\u001a\u0006\b©\u0002\u0010¤\u0002\"\u0006\bª\u0002\u0010¦\u0002R8\u0010¯\u0002\u001a\u0005\u0018\u00010 \u00022\n\u0010â\u0001\u001a\u0005\u0018\u00010 \u00028\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0002\u0010¢\u0002\u001a\u0006\b\u00ad\u0002\u0010¤\u0002\"\u0006\b®\u0002\u0010¦\u0002R(\u0010±\u0002\u001a\u00020\u001a2\u0007\u0010â\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b°\u0002\u0010F\u001a\u0005\b±\u0002\u0010\u001cR/\u0010³\u0002\u001a\u00020\u001a2\u0007\u0010â\u0001\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b²\u0002\u0010F\u001a\u0005\b³\u0002\u0010\u001c\"\u0005\b´\u0002\u0010\u001fR\u0018\u0010¶\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bµ\u0002\u0010FR\"\u0010¹\u0002\u001a\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0002\u0010¸\u0002R\u0016\u0010»\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bº\u0002\u0010kR\u0016\u0010½\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¼\u0002\u0010kR\u0016\u0010¿\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¾\u0002\u0010kR\u0016\u0010Á\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0002\u0010kR\u0016\u0010Ã\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0002\u0010kR\u0016\u0010Å\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0002\u0010kR\u0018\u0010Ç\u0002\u001a\u00030 \u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÆ\u0002\u0010¤\u0002R\u0018\u0010É\u0002\u001a\u00030 \u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÈ\u0002\u0010¤\u0002R\u0016\u0010Ë\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0002\u0010kR\u0016\u0010Í\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0002\u0010kR\u0016\u0010Ï\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0002\u0010kR0\u0010Õ\u0002\u001a\u0005\u0018\u00010Ð\u00022\n\u0010â\u0001\u001a\u0005\u0018\u00010Ð\u00028F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÑ\u0002\u0010Ò\u0002\"\u0006\bÓ\u0002\u0010Ô\u0002R(\u0010Ø\u0002\u001a\u00020\b2\u0007\u0010â\u0001\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÖ\u0002\u0010k\"\u0005\b×\u0002\u0010ZR(\u0010Û\u0002\u001a\u00020\b2\u0007\u0010â\u0001\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÙ\u0002\u0010k\"\u0005\bÚ\u0002\u0010ZR.\u0010c\u001a\u0005\u0018\u00010Ü\u00022\n\u0010â\u0001\u001a\u0005\u0018\u00010Ü\u00028F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\bÝ\u0002\u0010Þ\u0002\"\u0005\bd\u0010ß\u0002R:\u0010æ\u0002\u001a\n\u0012\u0005\u0012\u00030á\u00020à\u00022\u000f\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030á\u00020à\u00028F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bâ\u0002\u0010ã\u0002\"\u0006\bä\u0002\u0010å\u0002R(\u0010ç\u0002\u001a\u00020\u001a2\u0007\u0010â\u0001\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bç\u0002\u0010\u001c\"\u0005\bè\u0002\u0010\u001f¨\u0006ñ\u0002"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField;", "Landroid/widget/FrameLayout;", "Lcom/kakao/talk/core/ui/widget/a;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "E0", "()V", "q0", "P", "V", "H", "F", "E", "S", "K", "Q", "T", "", "s0", "()Z", "isFocused", "J", "(Z)V", "Landroid/widget/ImageButton;", "clearIconView", "C", "(Landroid/widget/ImageButton;)V", "W", "O", "G", "M", "U", "L", "J0", "M0", "hasFocus", "N", "retry", "z", "I", "Landroid/graphics/drawable/Drawable;", "defaultDrawable", "Landroid/graphics/drawable/StateListDrawable;", "u0", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/StateListDrawable;", "resId", "t0", "(I)Landroid/graphics/drawable/StateListDrawable;", "h0", "d0", "l0", "D", "withAnimation", "D0", "p0", "C0", "o0", "A0", "m0", "prevColor", "newColor", "Z", "(II)V", "X", "b0", "Landroid/view/ViewGroup;", "vg", "enabled", "v0", "(Landroid/view/ViewGroup;Z)V", "y0", "", "count", "c0", "(Ljava/lang/String;)Ljava/lang/String;", "onAttachedToWindow", "onDetachedFromWindow", "isSingleLine", "setSingleLine", "type", "setRawInputType", "(I)V", "height", "setInputBoxHeight", "minHeight", "setInputBoxMinHeight", "maxHeight", "setInputBoxMaxHeight", "lines", "setLines", "text", "setText", "(Ljava/lang/String;)V", "hint", "setHint", "index", "setSelection", "getSelectionStart", "()I", "getSelectionEnd", "Landroid/text/TextWatcher;", "textWatcher", "y", "(Landroid/text/TextWatcher;)V", "B0", "n0", "watcher", "w0", "drawable", "setRawStartTrailingIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "setStartTrailingIconDrawable", "setRawStartTrailingIconResource", "setStartTrailingIconResource", "Landroid/view/View$OnClickListener;", "listener", "setStartTrailingIconClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/View$OnLongClickListener;", "setStartTrailingIconLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "visibility", "setStartTrailingIconVisibility", "contentDescription", "setStartTrailingIconContentDescription", "setRawEndTrailingIconDrawable", "setEndTrailingIconDrawable", "setRawEndTrailingIconResource", "setEndTrailingIconResource", "setEndTrailingIconClickListener", "setEndTrailingIconLongClickListener", "setEndTrailingIconVisibility", "setEndTrailingIconContentDescription", "setRawLeadingIconDrawable", "setLeadingIconDrawable", "setRawLeadingIconResource", "setLeadingIconResource", "setLeadingIconClickListener", "setLeadingIconLongClickListener", "setLeadingIconVisibility", "setLeadingIconContentDescription", "Lcom/kakao/talk/core/ui/widget/TdTextField$b;", "filledBgColor", "setFilledBgColor", "(Lcom/kakao/talk/core/ui/widget/TdTextField$b;)V", "", "getInputTextSize", "()F", "Lcom/kakao/talk/core/ui/widget/TdTextField$c;", "inputTextSize", "setInputTextSize", "(Lcom/kakao/talk/core/ui/widget/TdTextField$c;)V", "Landroid/view/View$OnFocusChangeListener;", "setEditTextFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "Landroid/widget/TextView$OnEditorActionListener;", "l", "setOnEditorActionListener", "(Landroid/widget/TextView$OnEditorActionListener;)V", "Landroid/view/View$OnTouchListener;", "setEditTextTouchListener", "(Landroid/view/View$OnTouchListener;)V", "drawableStateChanged", "setEditTextEnabled", "F0", "delay", "Lkotlin/Function1;", "G0", "(ILkotlin/jvm/functions/Function1;)V", "x0", "Lkotlin/Function0;", "onClear", "setOnClear", "(Lkotlin/jvm/functions/Function0;)V", "setEnabled", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Lnr/F;", "Lnr/F;", "binding", "Lcom/kakao/talk/core/ui/widget/TdTextField$d;", "Lcom/kakao/talk/core/ui/widget/TdTextField$d;", "labelState", "inputBoxHeight", "Ljava/lang/Integer;", "inputBoxMinHeight", "inputBoxMaxHeight", "inDrawableStateChanged", "Lcom/kakao/talk/core/ui/widget/TdTextField$b;", "LIZ/a2;", "Lkotlin/Lazy;", "getThemeManager", "()LIZ/a2;", "themeManager", "nLines", "com/kakao/talk/core/ui/widget/TdTextField$k", "Lcom/kakao/talk/core/ui/widget/TdTextField$k;", "mTextWatcher", "Lqr/b;", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "Lor/a;", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "tdDebugOverlayDelegator", "value", "Ljava/lang/String;", "getLabelText", "()Ljava/lang/String;", "setLabelText", "labelText", "getPlaceholderText", "setPlaceholderText", "placeholderText", "R", "getHelpText", "setHelpText", "helpText", "Lcom/kakao/talk/core/ui/widget/TdTextField$g;", "Lcom/kakao/talk/core/ui/widget/TdTextField$g;", "getType", "()Lcom/kakao/talk/core/ui/widget/TdTextField$g;", "setType", "(Lcom/kakao/talk/core/ui/widget/TdTextField$g;)V", "Lcom/kakao/talk/core/ui/widget/TdTextField$e;", "Lcom/kakao/talk/core/ui/widget/TdTextField$e;", "getLabelType", "()Lcom/kakao/talk/core/ui/widget/TdTextField$e;", "setLabelType", "(Lcom/kakao/talk/core/ui/widget/TdTextField$e;)V", "labelType", "Lcom/kakao/talk/core/ui/widget/TdTextField$f;", "Lcom/kakao/talk/core/ui/widget/TdTextField$f;", "getEndTrailingIconMode", "()Lcom/kakao/talk/core/ui/widget/TdTextField$f;", "setEndTrailingIconMode", "(Lcom/kakao/talk/core/ui/widget/TdTextField$f;)V", "endTrailingIconMode", "getStartTrailingIconMode", "setStartTrailingIconMode", "startTrailingIconMode", "getMaxLines", "setMaxLines", "maxLines", "V0", "getMinLines", "setMinLines", "minLines", "Lcom/kakao/talk/core/ui/widget/TdTextField$a;", "i1", "Lcom/kakao/talk/core/ui/widget/TdTextField$a;", "getCounterMode", "()Lcom/kakao/talk/core/ui/widget/TdTextField$a;", "setCounterMode", "(Lcom/kakao/talk/core/ui/widget/TdTextField$a;)V", "counterMode", "x1", "getCounterMaxLength", "setCounterMaxLength", "counterMaxLength", "y1", "getMaxLength", "setMaxLength", "maxLength", "A1", "isRequired", "setRequired", "Landroid/content/res/ColorStateList;", "B1", "Landroid/content/res/ColorStateList;", "getLeadingIconTint", "()Landroid/content/res/ColorStateList;", "setLeadingIconTint", "(Landroid/content/res/ColorStateList;)V", "leadingIconTint", "C1", "getStartTrailingIconTint", "setStartTrailingIconTint", "startTrailingIconTint", "Q1", "getEndTrailingIconTint", "setEndTrailingIconTint", "endTrailingIconTint", "V1", "isShowingError", "X1", "isCountViaGraphemeLength", "setCountViaGraphemeLength", "i2", "lastFocusState", "x2", "Lkotlin/jvm/functions/Function0;", "onClearListener", "getTopLabelColor", "topLabelColor", "getFloatingLabelColor", "floatingLabelColor", "getContainerBgColor", "containerBgColor", "getActiveFilledBorderColor", "activeFilledBorderColor", "getInactiveUnderlineColor", "inactiveUnderlineColor", "getActiveUnderlineColor", "activeUnderlineColor", "getPlaceholderColor", "placeholderColor", "getInputTextColor", "inputTextColor", "getHelpCounterColor", "helpCounterColor", "getDefaultIconTint", "defaultIconTint", "getErrorColor", "errorColor", "Landroid/text/method/TransformationMethod;", "getTransformationMethod", "()Landroid/text/method/TransformationMethod;", "setTransformationMethod", "(Landroid/text/method/TransformationMethod;)V", "transformationMethod", "getImeOptions", "setImeOptions", "imeOptions", "getInputType", "setInputType", "inputType", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "(Landroid/text/Editable;)V", "", "Landroid/text/InputFilter;", "getFilters", "()[Landroid/text/InputFilter;", "setFilters", "([Landroid/text/InputFilter;)V", "filters", "isCursorVisible", "setCursorVisible", "g", "e", "f", "a", "d", "b", "c", "TdTextFieldSavedState", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class TdTextField extends FrameLayout implements com.kakao.talk.core.ui.widget.a {

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public boolean isRequired;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public ColorStateList leadingIconTint;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final F binding;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public ColorStateList startTrailingIconTint;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public d labelState;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int inputBoxHeight;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Integer inputBoxMinHeight;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Integer inputBoxMaxHeight;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean inDrawableStateChanged;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public b filledBgColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Lazy themeManager;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public int nLines;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final k mTextWatcher;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final C3035a tdDebugOverlayDelegator;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public String labelText;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public String placeholderText;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public ColorStateList endTrailingIconTint;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public String helpText;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public g type;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public e labelType;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public f endTrailingIconMode;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public f startTrailingIconMode;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public int minLines;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public boolean isShowingError;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public int maxLines;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public boolean isCountViaGraphemeLength;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public a counterMode;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean lastFocusState;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public int counterMaxLength;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public Function0<Unit> onClearListener;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public int maxLength;

    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$TdTextFieldSavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "state", "editTextState", "<init>", "(Landroid/os/Parcelable;Landroid/os/Parcelable;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "C", "Landroid/os/Parcelable;", "b", "()Landroid/os/Parcelable;", "D", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TdTextFieldSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<TdTextFieldSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Parcelable state;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final Parcelable editTextState;

        /* JADX INFO: compiled from: TdTextField.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<TdTextFieldSavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TdTextFieldSavedState createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new TdTextFieldSavedState(parcel.readParcelable(TdTextFieldSavedState.class.getClassLoader()), parcel.readParcelable(TdTextFieldSavedState.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TdTextFieldSavedState[] newArray(int i) {
                return new TdTextFieldSavedState[i];
            }
        }

        public TdTextFieldSavedState(Parcelable parcelable, Parcelable parcelable2) {
            super(parcelable);
            this.state = parcelable;
            this.editTextState = parcelable2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Parcelable getEditTextState() {
            return this.editTextState;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Parcelable getState() {
            return this.state;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeParcelable(this.state, flags);
            dest.writeParcelable(this.editTextState, flags);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$a;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "None", "Top", "Bottom", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final a None = new a("None", 0);
        public static final a Top = new a("Top", 1);
        public static final a Bottom = new a("Bottom", 2);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdTextField$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: TdTextField.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$a$a;", "", "<init>", "()V", "", "value", "Lcom/kakao/talk/core/ui/widget/TdTextField$a;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdTextField$a;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(int value) {
                a aVar = (a) CollectionsKt.getOrNull(a.getEntries(), value);
                return aVar == null ? a.None : aVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{None, Top, Bottom};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
            INSTANCE = new Companion(null);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$b;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Gray050A", "White001S", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final b Gray050A = new b("Gray050A", 0);
        public static final b White001S = new b("White001S", 1);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdTextField$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdTextField.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$b$a;", "", "<init>", "()V", "", "value", "Lcom/kakao/talk/core/ui/widget/TdTextField$b;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdTextField$b;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(int value) {
                b bVar = (b) CollectionsKt.getOrNull(b.getEntries(), value);
                return bVar == null ? b.Gray050A : bVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{Gray050A, White001S};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
            INSTANCE = new Companion(null);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$c;", "", "", "size", "<init>", "(Ljava/lang/String;IF)V", "F", "getSize", "()F", "Companion", "a", "Medium", "Small", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final c Medium = new c("Medium", 0, 17.0f);
        public static final c Small = new c("Small", 1, 15.0f);
        private final float size;

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdTextField$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdTextField.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$c$a;", "", "<init>", "()V", "", "value", "Lcom/kakao/talk/core/ui/widget/TdTextField$c;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdTextField$c;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a(int value) {
                c cVar = (c) CollectionsKt.getOrNull(c.getEntries(), value);
                return cVar == null ? c.Medium : cVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ c[] $values() {
            return new c[]{Medium, Small};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntriesKt.a(cVarArr$values);
            INSTANCE = new Companion(null);
        }

        private c(String str, int i, float f) {
            this.size = f;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final float getSize() {
            return this.size;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$d;", "", "<init>", "(Ljava/lang/String;I)V", "FloatingLabelVisible", "FloatingLabelInvisible", "Default", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d FloatingLabelVisible = new d("FloatingLabelVisible", 0);
        public static final d FloatingLabelInvisible = new d("FloatingLabelInvisible", 1);
        public static final d Default = new d("Default", 2);

        private static final /* synthetic */ d[] $values() {
            return new d[]{FloatingLabelVisible, FloatingLabelInvisible, Default};
        }

        static {
            d[] dVarArr$values = $values();
            $VALUES = dVarArr$values;
            $ENTRIES = EnumEntriesKt.a(dVarArr$values);
        }

        private d(String str, int i) {
        }

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$e;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Top", "Floating", "None", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final e Top = new e("Top", 0);
        public static final e Floating = new e("Floating", 1);
        public static final e None = new e("None", 2);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdTextField$e$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdTextField.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$e$a;", "", "<init>", "()V", "", "value", "Lcom/kakao/talk/core/ui/widget/TdTextField$e;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdTextField$e;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final e a(int value) {
                e eVar = (e) CollectionsKt.getOrNull(e.getEntries(), value);
                return eVar == null ? e.None : eVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ e[] $values() {
            return new e[]{Top, Floating, None};
        }

        static {
            e[] eVarArr$values = $values();
            $VALUES = eVarArr$values;
            $ENTRIES = EnumEntriesKt.a(eVarArr$values);
            INSTANCE = new Companion(null);
        }

        private e(String str, int i) {
        }

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$f;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "None", "Clear", "Password", "Info", "Custom", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ f[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final f None = new f("None", 0);
        public static final f Clear = new f("Clear", 1);
        public static final f Password = new f("Password", 2);
        public static final f Info = new f("Info", 3);
        public static final f Custom = new f("Custom", 4);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdTextField$f$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdTextField.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$f$a;", "", "<init>", "()V", "", "value", "Lcom/kakao/talk/core/ui/widget/TdTextField$f;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdTextField$f;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final f a(int value) {
                f fVar = (f) CollectionsKt.getOrNull(f.getEntries(), value);
                return fVar == null ? f.None : fVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ f[] $values() {
            return new f[]{None, Clear, Password, Info, Custom};
        }

        static {
            f[] fVarArr$values = $values();
            $VALUES = fVarArr$values;
            $ENTRIES = EnumEntriesKt.a(fVarArr$values);
            INSTANCE = new Companion(null);
        }

        private f(String str, int i) {
        }

        public static EnumEntries<f> getEntries() {
            return $ENTRIES;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$g;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Filled", "Underlined", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ g[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final g Filled = new g("Filled", 0);
        public static final g Underlined = new g("Underlined", 1);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdTextField$g$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdTextField.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextField$g$a;", "", "<init>", "()V", "", "value", "Lcom/kakao/talk/core/ui/widget/TdTextField$g;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdTextField$g;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final g a(int value) {
                g gVar = (g) CollectionsKt.getOrNull(g.getEntries(), value);
                return gVar == null ? g.Filled : gVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ g[] $values() {
            return new g[]{Filled, Underlined};
        }

        static {
            g[] gVarArr$values = $values();
            $VALUES = gVarArr$values;
            $ENTRIES = EnumEntriesKt.a(gVarArr$values);
            INSTANCE = new Companion(null);
        }

        private g(String str, int i) {
        }

        public static EnumEntries<g> getEntries() {
            return $ENTRIES;
        }

        public static g valueOf(String str) {
            return (g) Enum.valueOf(g.class, str);
        }

        public static g[] values() {
            return (g[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class h {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
            int[] iArr2 = new int[e.values().length];
            try {
                iArr2[e.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[e.Floating.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            b = iArr2;
            int[] iArr3 = new int[f.values().length];
            try {
                iArr3[f.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr3[f.Clear.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[f.Password.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[f.Info.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[f.Custom.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdTextField$i", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i extends AbstractC3096b {
        public i() {
        }

        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) {
            Intrinsics.j(colorMode, "colorMode");
            TdTextField.this.D();
        }
    }

    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdTextField$j", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j extends AbstractC3097c {
        public j() {
        }

        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
            TdTextField.this.D();
        }
    }

    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/core/ui/widget/TdTextField$l", "LS2/a;", "Landroid/view/View;", "host", "LT2/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;LT2/j;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class l extends S2.a {
        public void onInitializeAccessibilityNodeInfo(View host, T2.j info) {
            Intrinsics.j(host, "host");
            Intrinsics.j(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.i0(EditText.class.getName());
            info.p0(true);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdTextField(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    public static /* synthetic */ void A(TdTextField tdTextField, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        tdTextField.z(z);
    }

    public static final void B(TdTextField tdTextField, boolean z) {
        if (tdTextField.binding.d.getLayout() == null) {
            if (z) {
                tdTextField.z(false);
                return;
            }
            return;
        }
        if (tdTextField.binding.d.getLineCount() <= 1) {
            Integer num = tdTextField.inputBoxMinHeight;
            if ((num != null ? num.intValue() : 0) <= 0 && tdTextField.inputBoxHeight <= 0 && tdTextField.binding.d.getMinLines() <= 1) {
                ConstraintLayout constraintLayout = tdTextField.binding.w;
                Intrinsics.i(constraintLayout, "trailingIconFrame");
                ConstraintLayout.b layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.b bVar = layoutParams;
                bVar.i = tdTextField.binding.q.getId();
                constraintLayout.setLayoutParams(bVar);
                EditText editText = tdTextField.binding.d;
                Intrinsics.i(editText, "editText");
                ConstraintLayout.b layoutParams2 = editText.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.b bVar2 = layoutParams2;
                bVar2.l = tdTextField.binding.q.getId();
                editText.setLayoutParams(bVar2);
                ConstraintLayout constraintLayout2 = tdTextField.binding.n;
                Intrinsics.i(constraintLayout2, "placeholderLabelFrame");
                ConstraintLayout.b layoutParams3 = constraintLayout2.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.b bVar3 = layoutParams3;
                bVar3.l = tdTextField.binding.q.getId();
                constraintLayout2.setLayoutParams(bVar3);
                if (tdTextField.labelType == e.Floating) {
                    EditText editText2 = tdTextField.binding.d;
                    Intrinsics.i(editText2, "editText");
                    editText2.setPadding(editText2.getPaddingLeft(), (int) (Resources.getSystem().getDisplayMetrics().density * 0.0f), editText2.getPaddingRight(), (int) (Resources.getSystem().getDisplayMetrics().density * 6.0f));
                    return;
                } else {
                    EditText editText3 = tdTextField.binding.d;
                    Intrinsics.i(editText3, "editText");
                    editText3.setPadding(editText3.getPaddingLeft(), (int) (Resources.getSystem().getDisplayMetrics().density * 11.0f), editText3.getPaddingRight(), (int) (Resources.getSystem().getDisplayMetrics().density * 11.0f));
                    return;
                }
            }
        }
        ConstraintLayout constraintLayout3 = tdTextField.binding.w;
        Intrinsics.i(constraintLayout3, "trailingIconFrame");
        ConstraintLayout.b layoutParams4 = constraintLayout3.getLayoutParams();
        if (layoutParams4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar4 = layoutParams4;
        bVar4.i = -1;
        constraintLayout3.setLayoutParams(bVar4);
        if (tdTextField.labelType == e.Floating) {
            EditText editText4 = tdTextField.binding.d;
            Intrinsics.i(editText4, "editText");
            editText4.setPadding(editText4.getPaddingLeft(), (int) (Resources.getSystem().getDisplayMetrics().density * 0.0f), editText4.getPaddingRight(), (int) (Resources.getSystem().getDisplayMetrics().density * 11.0f));
        } else {
            EditText editText5 = tdTextField.binding.d;
            Intrinsics.i(editText5, "editText");
            editText5.setPadding(editText5.getPaddingLeft(), (int) (Resources.getSystem().getDisplayMetrics().density * 11.0f), editText5.getPaddingRight(), (int) (Resources.getSystem().getDisplayMetrics().density * 11.0f));
        }
        EditText editText6 = tdTextField.binding.d;
        Intrinsics.i(editText6, "editText");
        ConstraintLayout.b layoutParams5 = editText6.getLayoutParams();
        if (layoutParams5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar5 = layoutParams5;
        bVar5.l = -1;
        editText6.setLayoutParams(bVar5);
        ConstraintLayout constraintLayout4 = tdTextField.binding.n;
        Intrinsics.i(constraintLayout4, "placeholderLabelFrame");
        ConstraintLayout.b layoutParams6 = constraintLayout4.getLayoutParams();
        if (layoutParams6 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar6 = layoutParams6;
        bVar6.l = -1;
        constraintLayout4.setLayoutParams(bVar6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        this.binding.t.setTextColor(getTopLabelColor());
        I();
        this.binding.h.setTextColor(getFloatingLabelColor());
        this.binding.m.setTextColor(getPlaceholderColor());
        this.binding.d.setHintTextColor(getPlaceholderColor());
        this.binding.d.setTextColor(getInputTextColor());
        this.binding.k.setTextColor(getHelpCounterColor());
        this.binding.s.setTextColor(getHelpCounterColor());
        this.binding.c.setTextColor(getHelpCounterColor());
        F f2 = this.binding;
        f2.x.setBackgroundColor(f2.d.isFocused() ? getActiveUnderlineColor() : getInactiveUnderlineColor());
        this.binding.b.setBackgroundTintList(ColorStateList.valueOf(getActiveFilledBorderColor()));
        P();
        V();
        H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void H0(TdTextField tdTextField, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 200;
        }
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        tdTextField.G0(i2, function1);
    }

    public static final void I0(TdTextField tdTextField, Function1 function1) {
        Object systemService = tdTextField.getContext().getSystemService("input_method");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        boolean zShowSoftInput = ((InputMethodManager) systemService).showSoftInput(tdTextField.binding.d, 1);
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zShowSoftInput));
        }
    }

    public static final void K0(ArgbEvaluator argbEvaluator, TdTextField tdTextField, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "valueAnimator");
        Object objEvaluate = argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(tdTextField.getPlaceholderColor().getDefaultColor()), Integer.valueOf(tdTextField.getFloatingLabelColor()));
        Integer num = objEvaluate instanceof Integer ? (Integer) objEvaluate : null;
        if (num != null) {
            tdTextField.binding.m.setTextColor(num.intValue());
        }
    }

    public static final void L0(TdTextField tdTextField) {
        ConstraintLayout constraintLayout = tdTextField.binding.i;
        Intrinsics.i(constraintLayout, "floatingLabelFrame");
        s50.h.o(constraintLayout);
        ConstraintLayout constraintLayout2 = tdTextField.binding.n;
        Intrinsics.i(constraintLayout2, "placeholderLabelFrame");
        s50.h.e(constraintLayout2);
        tdTextField.binding.n.setScaleX(1.0f);
        tdTextField.binding.n.setScaleY(1.0f);
        tdTextField.binding.n.setTranslationX(0.0f);
        tdTextField.binding.n.setTranslationY(0.0f);
        tdTextField.binding.m.setTextColor(tdTextField.getPlaceholderColor());
        tdTextField.binding.d.setImportantForAccessibility(1);
        tdTextField.binding.q.setImportantForAccessibility(2);
    }

    public static final void N0(ArgbEvaluator argbEvaluator, TdTextField tdTextField, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "valueAnimator");
        Object objEvaluate = argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(tdTextField.getFloatingLabelColor()), Integer.valueOf(tdTextField.getPlaceholderColor().getDefaultColor()));
        Integer num = objEvaluate instanceof Integer ? (Integer) objEvaluate : null;
        if (num != null) {
            tdTextField.binding.h.setTextColor(num.intValue());
        }
    }

    public static final void O0(TdTextField tdTextField) {
        ConstraintLayout constraintLayout = tdTextField.binding.n;
        Intrinsics.i(constraintLayout, "placeholderLabelFrame");
        s50.h.o(constraintLayout);
        ConstraintLayout constraintLayout2 = tdTextField.binding.i;
        Intrinsics.i(constraintLayout2, "floatingLabelFrame");
        s50.h.f(constraintLayout2);
        tdTextField.binding.i.setScaleX(1.0f);
        tdTextField.binding.i.setScaleY(1.0f);
        tdTextField.binding.i.setTranslationX(0.0f);
        tdTextField.binding.i.setTranslationY(0.0f);
        tdTextField.binding.h.setTextColor(tdTextField.getFloatingLabelColor());
        tdTextField.binding.d.setImportantForAccessibility(2);
        tdTextField.binding.q.setImportantForAccessibility(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2 P0() {
        return a2.m.c();
    }

    public static final void R(TdTextField tdTextField, int i2) {
        ConstraintLayout constraintLayout = tdTextField.binding.i;
        Intrinsics.i(constraintLayout, "floatingLabelFrame");
        if (constraintLayout.getVisibility() != 8) {
            int measuredHeight = tdTextField.binding.i.getMeasuredHeight();
            ConstraintLayout constraintLayout2 = tdTextField.binding.i;
            Intrinsics.i(constraintLayout2, "floatingLabelFrame");
            ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i3 = measuredHeight + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
            ConstraintLayout constraintLayout3 = tdTextField.binding.i;
            Intrinsics.i(constraintLayout3, "floatingLabelFrame");
            ViewGroup.LayoutParams layoutParams2 = constraintLayout3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int i4 = i3 + (marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0);
            EditText editText = tdTextField.binding.d;
            Intrinsics.i(editText, "editText");
            ViewGroup.LayoutParams layoutParams3 = editText.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            i = (marginLayoutParams3 != null ? marginLayoutParams3.topMargin : 0) + i4;
        }
        tdTextField.binding.d.setMaxHeight(((i2 - tdTextField.binding.q.getPaddingTop()) - tdTextField.binding.q.getPaddingBottom()) - i);
    }

    public static final void Y(ArgbEvaluator argbEvaluator, int i2, int i3, TdTextField tdTextField, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object objEvaluate = argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(i2), Integer.valueOf(i3));
        Integer num = objEvaluate instanceof Integer ? (Integer) objEvaluate : null;
        if (num != null) {
            tdTextField.binding.k.setTextColor(num.intValue());
        }
    }

    public static final void a0(ArgbEvaluator argbEvaluator, int i2, int i3, TdTextField tdTextField, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        Object objEvaluate = argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(i2), Integer.valueOf(i3));
        Integer num = objEvaluate instanceof Integer ? (Integer) objEvaluate : null;
        if (num != null) {
            tdTextField.binding.x.setBackgroundColor(num.intValue());
        }
    }

    private final void b0() {
        this.binding.d.getText().clear();
        Function0<Unit> function0 = this.onClearListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void f0(TdTextField tdTextField, View view) {
        tdTextField.b0();
    }

    public static final void g0(TdTextField tdTextField, View view) {
        int selectionEnd = tdTextField.binding.d.getSelectionEnd();
        if (tdTextField.binding.d.getTransformationMethod() instanceof PasswordTransformationMethod) {
            tdTextField.binding.d.setTransformationMethod(null);
            tdTextField.setEndTrailingIconResource(S2.l.X);
            tdTextField.setEndTrailingIconContentDescription(s50.h.c(tdTextField, o.l));
        } else {
            tdTextField.binding.d.setTransformationMethod(PasswordTransformationMethod.getInstance());
            tdTextField.setEndTrailingIconResource(S2.l.Y);
            tdTextField.setEndTrailingIconContentDescription(s50.h.c(tdTextField, o.m));
        }
        if (selectionEnd >= 0) {
            tdTextField.binding.d.setSelection(selectionEnd);
        }
    }

    private final int getActiveFilledBorderColor() {
        if (!isInEditMode()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (r0(context, getThemeManager()) && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                a2 themeManager = getThemeManager();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                return c50.b.b(a2.B(themeManager, context2, m00.b.l, 0, (i.a) null, 12, (Object) null), 40);
            }
        }
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        return S2.b.b(context3, S2.j.d0, getColorModeDelegate().getColorMode());
    }

    private final int getActiveUnderlineColor() {
        if (!isInEditMode()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (r0(context, getThemeManager()) && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                a2 themeManager = getThemeManager();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                return c50.b.b(a2.B(themeManager, context2, m00.b.l, 0, (i.a) null, 12, (Object) null), 70);
            }
        }
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        return S2.b.b(context3, S2.j.g0, getColorModeDelegate().getColorMode());
    }

    private final int getContainerBgColor() {
        if (!isInEditMode()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (r0(context, getThemeManager()) && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                a2 themeManager = getThemeManager();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                return c50.b.b(a2.B(themeManager, context2, m00.b.l, 0, (i.a) null, 12, (Object) null), 6);
            }
        }
        if (this.filledBgColor == b.Gray050A) {
            Context context3 = getContext();
            Intrinsics.i(context3, "getContext(...)");
            return S2.b.b(context3, S2.j.T, getColorModeDelegate().getColorMode());
        }
        Context context4 = getContext();
        Intrinsics.i(context4, "getContext(...)");
        return S2.b.b(context4, S2.j.v0, getColorModeDelegate().getColorMode());
    }

    private final int getDefaultIconTint() {
        if (!isInEditMode()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (r0(context, getThemeManager()) && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                a2 themeManager = getThemeManager();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                return a2.B(themeManager, context2, m00.b.g, 0, (i.a) null, 12, (Object) null);
            }
        }
        if (this.type == g.Filled) {
            Context context3 = getContext();
            Intrinsics.i(context3, "getContext(...)");
            return S2.b.b(context3, S2.j.f0, getColorModeDelegate().getColorMode());
        }
        Context context4 = getContext();
        Intrinsics.i(context4, "getContext(...)");
        return S2.b.b(context4, S2.j.e0, getColorModeDelegate().getColorMode());
    }

    private final int getErrorColor() {
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return S2.b.b(context, S2.j.p0, getColorModeDelegate().getColorMode());
    }

    private final int getFloatingLabelColor() {
        if (!isInEditMode()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (r0(context, getThemeManager()) && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                a2 themeManager = getThemeManager();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                return a2.B(themeManager, context2, m00.b.g, 0, (i.a) null, 12, (Object) null);
            }
        }
        if (this.type == g.Filled) {
            Context context3 = getContext();
            Intrinsics.i(context3, "getContext(...)");
            return S2.b.b(context3, S2.j.h0, getColorModeDelegate().getColorMode());
        }
        Context context4 = getContext();
        Intrinsics.i(context4, "getContext(...)");
        return S2.b.b(context4, S2.j.g0, getColorModeDelegate().getColorMode());
    }

    private final int getHelpCounterColor() {
        if (!isInEditMode()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (r0(context, getThemeManager()) && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                a2 themeManager = getThemeManager();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                return a2.B(themeManager, context2, m00.b.g, 0, (i.a) null, 12, (Object) null);
            }
        }
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        return S2.b.b(context3, S2.j.g0, getColorModeDelegate().getColorMode());
    }

    private final int getInactiveUnderlineColor() {
        if (!isInEditMode()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (r0(context, getThemeManager()) && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                a2 themeManager = getThemeManager();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                return c50.b.b(a2.B(themeManager, context2, m00.b.l, 0, (i.a) null, 12, (Object) null), 30);
            }
        }
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        return S2.b.b(context3, S2.j.c0, getColorModeDelegate().getColorMode());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.content.res.ColorStateList getInputTextColor() {
        /*
            r9 = this;
            boolean r0 = r9.isInEditMode()
            java.lang.String r1 = "getContext(...)"
            if (r0 != 0) goto L3a
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            IZ.a2 r2 = r9.getThemeManager()
            boolean r0 = r9.r0(r0, r2)
            if (r0 == 0) goto L3a
            qr.c r0 = r9.getCustomThemeDelegate()
            boolean r0 = r0.getIsCustomThemeAllowed()
            if (r0 == 0) goto L3a
            IZ.a2 r2 = r9.getThemeManager()
            android.content.Context r3 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.i(r3, r1)
            int r4 = m00.b.l
            r7 = 12
            r8 = 0
            r5 = 0
            r6 = 0
            int r9 = IZ.a2.B(r2, r3, r4, r5, r6, r7, r8)
            goto L4f
        L3a:
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            int r1 = S2.j.l0
            qr.b r9 = r9.getColorModeDelegate()
            com.kakao.talk.core.ui.widget.ColorMode r9 = r9.getColorMode()
            int r9 = S2.b.b(r0, r1, r9)
        L4f:
            android.content.res.ColorStateList r0 = new android.content.res.ColorStateList
            r1 = 16842910(0x101009e, float:2.3694E-38)
            int[] r1 = new int[]{r1}
            r2 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r2 = new int[]{r2}
            int[][] r1 = new int[][]{r1, r2}
            r2 = 25
            int r2 = c50.b.b(r9, r2)
            int[] r9 = new int[]{r9, r2}
            r0.<init>(r1, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdTextField.getInputTextColor():android.content.res.ColorStateList");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.content.res.ColorStateList getPlaceholderColor() {
        /*
            r9 = this;
            boolean r0 = r9.isInEditMode()
            java.lang.String r1 = "getContext(...)"
            if (r0 != 0) goto L40
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            IZ.a2 r2 = r9.getThemeManager()
            boolean r0 = r9.r0(r0, r2)
            if (r0 == 0) goto L40
            qr.c r0 = r9.getCustomThemeDelegate()
            boolean r0 = r0.getIsCustomThemeAllowed()
            if (r0 == 0) goto L40
            IZ.a2 r2 = r9.getThemeManager()
            android.content.Context r3 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.i(r3, r1)
            int r4 = m00.b.l
            r7 = 12
            r8 = 0
            r5 = 0
            r6 = 0
            int r9 = IZ.a2.B(r2, r3, r4, r5, r6, r7, r8)
            r0 = 50
            int r9 = c50.b.b(r9, r0)
            goto L71
        L40:
            com.kakao.talk.core.ui.widget.TdTextField$g r0 = r9.type
            com.kakao.talk.core.ui.widget.TdTextField$g r2 = com.kakao.talk.core.ui.widget.TdTextField.g.Filled
            if (r0 != r2) goto L5c
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            int r1 = S2.j.f0
            qr.b r9 = r9.getColorModeDelegate()
            com.kakao.talk.core.ui.widget.ColorMode r9 = r9.getColorMode()
            int r9 = S2.b.b(r0, r1, r9)
            goto L71
        L5c:
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            int r1 = S2.j.e0
            qr.b r9 = r9.getColorModeDelegate()
            com.kakao.talk.core.ui.widget.ColorMode r9 = r9.getColorMode()
            int r9 = S2.b.b(r0, r1, r9)
        L71:
            android.content.res.ColorStateList r0 = new android.content.res.ColorStateList
            r1 = 16842910(0x101009e, float:2.3694E-38)
            int[] r1 = new int[]{r1}
            r2 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r2 = new int[]{r2}
            int[][] r1 = new int[][]{r1, r2}
            r2 = 25
            int r2 = c50.b.b(r9, r2)
            int[] r9 = new int[]{r9, r2}
            r0.<init>(r1, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdTextField.getPlaceholderColor():android.content.res.ColorStateList");
    }

    private final a2 getThemeManager() {
        return (a2) this.themeManager.getValue();
    }

    private final int getTopLabelColor() {
        if (!isInEditMode()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (r0(context, getThemeManager()) && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                a2 themeManager = getThemeManager();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                return a2.B(themeManager, context2, m00.b.l, 0, (i.a) null, 12, (Object) null);
            }
        }
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        return S2.b.b(context3, S2.j.l0, getColorModeDelegate().getColorMode());
    }

    public static final void j0(TdTextField tdTextField, View view) {
        tdTextField.b0();
    }

    public static final void k0(TdTextField tdTextField, View view) {
        int selectionEnd = tdTextField.binding.d.getSelectionEnd();
        if (tdTextField.binding.d.getTransformationMethod() instanceof PasswordTransformationMethod) {
            tdTextField.binding.d.setTransformationMethod(null);
            tdTextField.setStartTrailingIconResource(S2.l.X);
            tdTextField.setStartTrailingIconContentDescription(s50.h.c(tdTextField, o.l));
        } else {
            tdTextField.binding.d.setTransformationMethod(PasswordTransformationMethod.getInstance());
            tdTextField.setStartTrailingIconResource(S2.l.Y);
            tdTextField.setStartTrailingIconContentDescription(s50.h.c(tdTextField, o.m));
        }
        if (selectionEnd >= 0) {
            tdTextField.binding.d.setSelection(selectionEnd);
        }
    }

    public static final void r(TdTextField tdTextField, View view) {
        tdTextField.x0();
        tdTextField.F0();
    }

    public final void A0(boolean withAnimation) {
        if (withAnimation) {
            this.binding.b.animate().alpha(1.0f).setDuration(200L).start();
        } else {
            this.binding.b.setAlpha(1.0f);
        }
    }

    public final void B0() {
        this.isShowingError = true;
        if (this.type == g.Filled) {
            p0(false);
            C0(true);
        } else {
            o0(false);
            D0(true);
        }
        X(this.binding.k.getCurrentTextColor(), getErrorColor());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(android.widget.ImageButton r3) {
        /*
            r2 = this;
            nr.F r0 = r2.binding
            android.widget.EditText r0 = r0.d
            boolean r0 = r0.isFocused()
            if (r0 == 0) goto L21
            nr.F r0 = r2.binding
            android.widget.EditText r0 = r0.d
            android.text.Editable r0 = r0.getText()
            java.lang.String r1 = "getText(...)"
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            int r0 = r0.length()
            if (r0 <= 0) goto L21
            s50.h.o(r3)
            goto L3e
        L21:
            nr.F r0 = r2.binding
            android.widget.EditText r0 = r0.d
            boolean r0 = r0.isSingleLine()
            if (r0 == 0) goto L2c
            goto L37
        L2c:
            nr.F r0 = r2.binding
            android.widget.EditText r0 = r0.d
            int r0 = r0.getMaxLines()
            r1 = 1
            if (r0 != r1) goto L3b
        L37:
            s50.h.e(r3)
            goto L3e
        L3b:
            s50.h.f(r3)
        L3e:
            r2.l0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdTextField.C(android.widget.ImageButton):void");
    }

    public final void C0(boolean withAnimation) {
        if (withAnimation) {
            this.binding.f.animate().alpha(1.0f).setDuration(200L).start();
        } else {
            this.binding.f.setAlpha(1.0f);
        }
    }

    public final void D0(boolean withAnimation) {
        if (withAnimation) {
            this.binding.g.animate().alpha(1.0f).setDuration(200L).start();
        } else {
            this.binding.g.setAlpha(1.0f);
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void E() {
        int length;
        if (this.isCountViaGraphemeLength) {
            Editable text = this.binding.d.getText();
            Intrinsics.i(text, "getText(...)");
            length = n50.b.e(text);
        } else {
            length = this.binding.d.length();
        }
        String str = length + "/" + this.counterMaxLength;
        this.binding.s.setText(str);
        this.binding.c.setText(str);
        this.binding.s.setContentDescription(c0(str));
        this.binding.c.setContentDescription(c0(str));
    }

    public final void E0() {
        this.isShowingError = true;
        if (this.type == g.Filled) {
            p0(false);
            C0(false);
        } else {
            o0(false);
            D0(false);
        }
        this.binding.k.setTextColor(getErrorColor());
    }

    public final void F() {
        TextView textView = this.binding.s;
        Intrinsics.i(textView, "topCountText");
        textView.setVisibility(this.counterMode == a.Top ? 0 : 8);
        TextView textView2 = this.binding.c;
        Intrinsics.i(textView2, "bottomCountText");
        textView2.setVisibility(this.counterMode == a.Bottom ? 0 : 8);
    }

    public final void F0() {
        if (!this.binding.d.isEnabled() || getInputType() == 0) {
            return;
        }
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(this.binding.d, 1);
    }

    public final void G() {
        if (this.labelType == e.Floating || this.placeholderText.length() == 0) {
            this.binding.d.setHint(this.labelText);
            this.binding.d.setHintTextColor(D2.b.getColor(getContext(), S2.j.B2));
        } else {
            this.binding.d.setHint(this.placeholderText);
            this.binding.d.setHintTextColor(getPlaceholderColor());
        }
    }

    public final void G0(int delay, final Function1<? super Boolean, Unit> listener) {
        if (!this.binding.d.isEnabled() || getInputType() == 0) {
            return;
        }
        postDelayed(new Runnable() { // from class: qr.F
            @Override // java.lang.Runnable
            public final void run() {
                TdTextField.I0(this.C, listener);
            }
        }, delay);
    }

    public final void H() {
        ImageButton imageButton = this.binding.e;
        ColorStateList colorStateListValueOf = this.endTrailingIconTint;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(getDefaultIconTint());
            Intrinsics.i(colorStateListValueOf, "valueOf(...)");
        }
        imageButton.setImageTintList(colorStateListValueOf);
    }

    public final void I() {
        if (this.type != g.Filled) {
            this.binding.q.setBackground(null);
        } else {
            this.binding.q.setBackgroundResource(S2.l.V);
            this.binding.q.setBackgroundTintList(ColorStateList.valueOf(getContainerBgColor()));
        }
    }

    public final void J(boolean isFocused) {
        if (this.lastFocusState == isFocused) {
            return;
        }
        this.lastFocusState = isFocused;
        if (isFocused) {
            Z(getInactiveUnderlineColor(), getActiveUnderlineColor());
            A0(true);
        } else {
            Z(getActiveUnderlineColor(), getInactiveUnderlineColor());
            m0(true);
        }
        f fVar = this.endTrailingIconMode;
        f fVar2 = f.Clear;
        if (fVar == fVar2) {
            ImageButton imageButton = this.binding.e;
            Intrinsics.i(imageButton, "endTrailingIcon");
            C(imageButton);
        }
        if (this.startTrailingIconMode == fVar2) {
            ImageButton imageButton2 = this.binding.p;
            Intrinsics.i(imageButton2, "startTrailingIcon");
            C(imageButton2);
        }
    }

    public final void J0() {
        final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        float textSize = this.binding.h.getTextSize() / this.binding.m.getTextSize();
        this.binding.n.animate().x(this.binding.i.getX()).y(this.binding.i.getY()).scaleX(textSize).scaleY(textSize).setDuration(200L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qr.C
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TdTextField.K0(argbEvaluator, this, valueAnimator);
            }
        }).withEndAction(new Runnable() { // from class: qr.K
            @Override // java.lang.Runnable
            public final void run() {
                TdTextField.L0(this.C);
            }
        }).start();
    }

    public final void K() {
        ConstraintLayout constraintLayout = this.binding.q;
        Intrinsics.i(constraintLayout, "textInputFrame");
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = this.inputBoxHeight;
        constraintLayout.setLayoutParams(layoutParams);
        A(this, false, 1, null);
    }

    public final void L() {
        this.binding.k.setText(this.helpText);
        TextView textView = this.binding.k;
        Intrinsics.i(textView, "helpText");
        textView.setVisibility(this.helpText.length() > 0 ? 0 : 8);
    }

    public final void M() {
        int i2 = h.b[this.labelType.ordinal()];
        if (i2 == 1) {
            ConstraintLayout constraintLayout = this.binding.u;
            Intrinsics.i(constraintLayout, "topLabelFrame");
            s50.h.o(constraintLayout);
            ConstraintLayout constraintLayout2 = this.binding.i;
            Intrinsics.i(constraintLayout2, "floatingLabelFrame");
            s50.h.e(constraintLayout2);
            ConstraintLayout constraintLayout3 = this.binding.n;
            Intrinsics.i(constraintLayout3, "placeholderLabelFrame");
            s50.h.f(constraintLayout3);
            this.binding.q.setImportantForAccessibility(2);
            this.binding.d.setImportantForAccessibility(1);
            this.binding.m.setImportantForAccessibility(2);
        } else if (i2 != 2) {
            ConstraintLayout constraintLayout4 = this.binding.u;
            Intrinsics.i(constraintLayout4, "topLabelFrame");
            s50.h.e(constraintLayout4);
            ConstraintLayout constraintLayout5 = this.binding.i;
            Intrinsics.i(constraintLayout5, "floatingLabelFrame");
            s50.h.e(constraintLayout5);
            ConstraintLayout constraintLayout6 = this.binding.n;
            Intrinsics.i(constraintLayout6, "placeholderLabelFrame");
            s50.h.f(constraintLayout6);
            this.binding.q.setImportantForAccessibility(2);
            this.binding.d.setImportantForAccessibility(1);
            this.binding.m.setImportantForAccessibility(2);
        } else {
            ConstraintLayout constraintLayout7 = this.binding.u;
            Intrinsics.i(constraintLayout7, "topLabelFrame");
            s50.h.e(constraintLayout7);
            if (this.binding.d.isFocused() || this.binding.d.length() > 0) {
                ConstraintLayout constraintLayout8 = this.binding.i;
                Intrinsics.i(constraintLayout8, "floatingLabelFrame");
                s50.h.o(constraintLayout8);
                ConstraintLayout constraintLayout9 = this.binding.n;
                Intrinsics.i(constraintLayout9, "placeholderLabelFrame");
                s50.h.f(constraintLayout9);
                this.binding.q.setImportantForAccessibility(2);
                this.binding.d.setImportantForAccessibility(1);
                this.binding.m.setImportantForAccessibility(2);
            } else {
                ConstraintLayout constraintLayout10 = this.binding.i;
                Intrinsics.i(constraintLayout10, "floatingLabelFrame");
                s50.h.f(constraintLayout10);
                ConstraintLayout constraintLayout11 = this.binding.n;
                Intrinsics.i(constraintLayout11, "placeholderLabelFrame");
                s50.h.o(constraintLayout11);
                this.binding.q.setImportantForAccessibility(1);
                this.binding.d.setImportantForAccessibility(2);
                this.binding.m.setImportantForAccessibility(1);
            }
        }
        G();
        O();
    }

    public final void M0() {
        final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        float textSize = this.binding.m.getTextSize() / this.binding.h.getTextSize();
        this.binding.i.animate().x(this.binding.n.getX()).y(this.binding.n.getY()).scaleX(textSize).scaleY(textSize).setDuration(200L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qr.H
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TdTextField.N0(argbEvaluator, this, valueAnimator);
            }
        }).withEndAction(new Runnable() { // from class: qr.I
            @Override // java.lang.Runnable
            public final void run() {
                TdTextField.O0(this.C);
            }
        }).start();
    }

    public final void N(boolean hasFocus) {
        if (this.labelType != e.Floating) {
            d dVar = this.labelState;
            d dVar2 = d.Default;
            if (dVar == dVar2) {
                return;
            }
            this.labelState = dVar2;
            return;
        }
        if (hasFocus || this.binding.d.length() > 0) {
            if (this.labelState == d.FloatingLabelInvisible) {
                J0();
            }
            this.labelState = d.FloatingLabelVisible;
            return;
        }
        d dVar3 = this.labelState;
        d dVar4 = d.FloatingLabelInvisible;
        if (dVar3 == dVar4) {
            return;
        }
        if (dVar3 == d.FloatingLabelVisible) {
            M0();
        }
        this.labelState = dVar4;
    }

    public final void O() {
        this.binding.t.setText(this.labelText);
        this.binding.m.setText(this.labelText);
        this.binding.h.setText(this.labelText);
    }

    public final void P() {
        ImageButton imageButton = this.binding.l;
        ColorStateList colorStateListValueOf = this.leadingIconTint;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(getDefaultIconTint());
            Intrinsics.i(colorStateListValueOf, "valueOf(...)");
        }
        imageButton.setImageTintList(colorStateListValueOf);
    }

    public final void Q() {
        Integer num = this.inputBoxMaxHeight;
        if (num != null) {
            final int iIntValue = num.intValue();
            this.binding.i.post(new Runnable() { // from class: qr.L
                @Override // java.lang.Runnable
                public final void run() {
                    TdTextField.R(this.C, iIntValue);
                }
            });
        }
    }

    public final void S() {
        InputFilter[] filters = this.binding.d.getFilters();
        Intrinsics.i(filters, "getFilters(...)");
        ArrayList arrayList = new ArrayList();
        for (InputFilter inputFilter : filters) {
            if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                arrayList.add(inputFilter);
            }
        }
        List mutableList = CollectionsKt.toMutableList(arrayList);
        if (this.maxLength < 0) {
            this.binding.d.setFilters((InputFilter[]) mutableList.toArray(new InputFilter[0]));
            return;
        }
        if (!this.isCountViaGraphemeLength) {
            List list = mutableList;
            list.add(new InputFilter.LengthFilter(this.maxLength));
            this.binding.d.setFilters((InputFilter[]) list.toArray(new InputFilter[0]));
            if (this.binding.d.getText().length() > this.maxLength) {
                EditText editText = this.binding.d;
                editText.setText(editText.getText());
                return;
            }
            return;
        }
        List list2 = mutableList;
        list2.add(new Cr.a(this.maxLength));
        this.binding.d.setFilters((InputFilter[]) list2.toArray(new InputFilter[0]));
        Editable text = this.binding.d.getText();
        Intrinsics.i(text, "getText(...)");
        if (n50.b.e(text) > this.maxLength) {
            EditText editText2 = this.binding.d;
            editText2.setText(editText2.getText());
        }
    }

    public final void T() {
        Integer num = this.inputBoxMinHeight;
        if (num != null) {
            this.binding.q.setMinHeight(num.intValue());
            return;
        }
        if (!s0()) {
            if (this.labelType == e.Floating) {
                this.binding.q.setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 56.0f));
                return;
            } else {
                this.binding.q.setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 48.0f));
                return;
            }
        }
        if (this.inputBoxHeight != -2) {
            this.binding.q.setMinHeight(0);
        } else if (this.labelType == e.Floating) {
            this.binding.q.setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 56.0f));
        } else {
            this.binding.q.setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 48.0f));
        }
    }

    public final void U() {
        ConstraintLayout constraintLayout = this.binding.j;
        Intrinsics.i(constraintLayout, "floatingLabelRequiredMark");
        constraintLayout.setVisibility(this.isRequired ? 0 : 8);
        ConstraintLayout constraintLayout2 = this.binding.o;
        Intrinsics.i(constraintLayout2, "placeholderLabelRequiredMark");
        constraintLayout2.setVisibility(this.isRequired ? 0 : 8);
        ConstraintLayout constraintLayout3 = this.binding.v;
        Intrinsics.i(constraintLayout3, "topLabelRequiredMark");
        constraintLayout3.setVisibility(this.isRequired ? 0 : 8);
        if (!this.isRequired) {
            F f2 = this.binding;
            f2.i.setContentDescription(f2.h.getText());
            F f3 = this.binding;
            f3.n.setContentDescription(f3.m.getText());
            F f4 = this.binding;
            f4.u.setContentDescription(f4.t.getText());
            return;
        }
        ConstraintLayout constraintLayout4 = this.binding.i;
        StringBuilder sb = new StringBuilder();
        sb.append(this.binding.h.getText());
        sb.append(", ");
        Context context = getContext();
        int i2 = o.i;
        sb.append(context.getString(i2));
        constraintLayout4.setContentDescription(sb);
        ConstraintLayout constraintLayout5 = this.binding.n;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.binding.m.getText());
        sb2.append(", ");
        sb2.append(getContext().getString(i2));
        constraintLayout5.setContentDescription(sb2);
        ConstraintLayout constraintLayout6 = this.binding.u;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.binding.t.getText());
        sb3.append(", ");
        sb3.append(getContext().getString(i2));
        constraintLayout6.setContentDescription(sb3);
    }

    public final void V() {
        ImageButton imageButton = this.binding.p;
        ColorStateList colorStateListValueOf = this.startTrailingIconTint;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(getDefaultIconTint());
            Intrinsics.i(colorStateListValueOf, "valueOf(...)");
        }
        imageButton.setImageTintList(colorStateListValueOf);
    }

    public final void W() {
        D();
        if (h.a[this.type.ordinal()] == 1) {
            View view = this.binding.b;
            Intrinsics.i(view, "activeBorder");
            view.setVisibility(0);
            View view2 = this.binding.f;
            Intrinsics.i(view2, "errorBorder");
            view2.setVisibility(0);
            View view3 = this.binding.x;
            Intrinsics.i(view3, "underline");
            view3.setVisibility(8);
            View view4 = this.binding.g;
            Intrinsics.i(view4, "errorUnderline");
            view4.setVisibility(8);
            ConstraintLayout constraintLayout = this.binding.i;
            Intrinsics.i(constraintLayout, "floatingLabelFrame");
            ConstraintLayout.b layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar = layoutParams;
            bVar.B = (int) (Resources.getSystem().getDisplayMetrics().density * 16.0f);
            bVar.A = (int) (Resources.getSystem().getDisplayMetrics().density * 16.0f);
            constraintLayout.setLayoutParams(bVar);
            ConstraintLayout constraintLayout2 = this.binding.n;
            Intrinsics.i(constraintLayout2, "placeholderLabelFrame");
            ConstraintLayout.b layoutParams2 = constraintLayout2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar2 = layoutParams2;
            bVar2.B = (int) (Resources.getSystem().getDisplayMetrics().density * 16.0f);
            bVar2.A = (int) (Resources.getSystem().getDisplayMetrics().density * 16.0f);
            constraintLayout2.setLayoutParams(bVar2);
            EditText editText = this.binding.d;
            Intrinsics.i(editText, "editText");
            ConstraintLayout.b layoutParams3 = editText.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar3 = layoutParams3;
            bVar3.B = (int) (Resources.getSystem().getDisplayMetrics().density * 16.0f);
            bVar3.A = (int) (Resources.getSystem().getDisplayMetrics().density * 16.0f);
            editText.setLayoutParams(bVar3);
            ImageButton imageButton = this.binding.l;
            Intrinsics.i(imageButton, "leadingIcon");
            s50.h.k(imageButton, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * 8.0f)), (Integer) null, (Integer) null, (Integer) null, 14, (Object) null);
            ConstraintLayout constraintLayout3 = this.binding.w;
            Intrinsics.i(constraintLayout3, "trailingIconFrame");
            s50.h.k(constraintLayout3, (Integer) null, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * 8.0f)), (Integer) null, (Integer) null, 13, (Object) null);
        } else {
            View view5 = this.binding.b;
            Intrinsics.i(view5, "activeBorder");
            view5.setVisibility(8);
            View view6 = this.binding.f;
            Intrinsics.i(view6, "errorBorder");
            view6.setVisibility(8);
            View view7 = this.binding.x;
            Intrinsics.i(view7, "underline");
            view7.setVisibility(0);
            View view8 = this.binding.g;
            Intrinsics.i(view8, "errorUnderline");
            view8.setVisibility(0);
            ConstraintLayout constraintLayout4 = this.binding.i;
            Intrinsics.i(constraintLayout4, "floatingLabelFrame");
            ConstraintLayout.b layoutParams4 = constraintLayout4.getLayoutParams();
            if (layoutParams4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar4 = layoutParams4;
            bVar4.B = 0;
            bVar4.A = 0;
            constraintLayout4.setLayoutParams(bVar4);
            ConstraintLayout constraintLayout5 = this.binding.n;
            Intrinsics.i(constraintLayout5, "placeholderLabelFrame");
            ConstraintLayout.b layoutParams5 = constraintLayout5.getLayoutParams();
            if (layoutParams5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar5 = layoutParams5;
            bVar5.B = 0;
            bVar5.A = 0;
            constraintLayout5.setLayoutParams(bVar5);
            EditText editText2 = this.binding.d;
            Intrinsics.i(editText2, "editText");
            ConstraintLayout.b layoutParams6 = editText2.getLayoutParams();
            if (layoutParams6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar6 = layoutParams6;
            bVar6.B = 0;
            bVar6.A = 0;
            editText2.setLayoutParams(bVar6);
            ImageButton imageButton2 = this.binding.l;
            Intrinsics.i(imageButton2, "leadingIcon");
            s50.h.k(imageButton2, Integer.valueOf(-((int) (Resources.getSystem().getDisplayMetrics().density * 6.0f))), (Integer) null, (Integer) null, (Integer) null, 14, (Object) null);
            ConstraintLayout constraintLayout6 = this.binding.w;
            Intrinsics.i(constraintLayout6, "trailingIconFrame");
            s50.h.k(constraintLayout6, (Integer) null, Integer.valueOf(-((int) (Resources.getSystem().getDisplayMetrics().density * 6.0f))), (Integer) null, (Integer) null, 13, (Object) null);
        }
        if (this.isShowingError) {
            E0();
        } else {
            q0();
        }
    }

    public final void X(final int prevColor, final int newColor) {
        final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        this.binding.k.animate().setDuration(200L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qr.J
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TdTextField.Y(argbEvaluator, prevColor, newColor, this, valueAnimator);
            }
        }).start();
    }

    public final void Z(final int prevColor, final int newColor) {
        final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        this.binding.x.animate().setDuration(200L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qr.G
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TdTextField.a0(argbEvaluator, prevColor, newColor, this, valueAnimator);
            }
        }).start();
    }

    public final String c0(String count) {
        String[] strArr;
        List listO;
        if (count == null || (listO = new Regex("/").o(count, 0)) == null || (strArr = (String[]) listO.toArray(new String[0])) == null) {
            strArr = new String[]{"", ""};
        }
        String string = getContext().getString(o.h);
        String str = (string != null ? string : "") + strArr[0] + " / " + strArr[1];
        Intrinsics.i(str, "toString(...)");
        return str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d0() throws NoWhenBranchMatchedException {
        setEndTrailingIconClickListener(new View.OnClickListener() { // from class: qr.Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TdTextField.e0(view);
            }
        });
        int i2 = h.c[this.endTrailingIconMode.ordinal()];
        if (i2 == 1) {
            setEndTrailingIconVisibility(8);
        } else if (i2 == 2) {
            setEndTrailingIconResource(S2.l.U);
            setEndTrailingIconContentDescription(s50.h.c(this, o.j));
            setEndTrailingIconClickListener(new View.OnClickListener() { // from class: qr.S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TdTextField.f0(this.C, view);
                }
            });
            ImageButton imageButton = this.binding.e;
            Intrinsics.i(imageButton, "endTrailingIcon");
            C(imageButton);
        } else if (i2 == 3) {
            setEndTrailingIconResource(S2.l.Y);
            setEndTrailingIconContentDescription(s50.h.c(this, o.m));
            this.binding.d.setTransformationMethod(PasswordTransformationMethod.getInstance());
            setEndTrailingIconClickListener(new View.OnClickListener() { // from class: qr.T
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TdTextField.g0(this.C, view);
                }
            });
            setEndTrailingIconVisibility(0);
        } else if (i2 == 4) {
            setEndTrailingIconResource(S2.l.W);
            setEndTrailingIconContentDescription(s50.h.c(this, o.k));
            setEndTrailingIconVisibility(0);
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            setEndTrailingIconVisibility(0);
        }
        l0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.inDrawableStateChanged) {
            return;
        }
        this.inDrawableStateChanged = true;
        N(this.binding.d.isFocused());
        J(this.binding.d.isFocused());
        this.inDrawableStateChanged = false;
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return this.colorModeDelegate;
    }

    public final int getCounterMaxLength() {
        return this.counterMaxLength;
    }

    public final a getCounterMode() {
        return this.counterMode;
    }

    public AbstractC3097c getCustomThemeDelegate() {
        return this.customThemeDelegate;
    }

    public final f getEndTrailingIconMode() {
        return this.endTrailingIconMode;
    }

    public final ColorStateList getEndTrailingIconTint() {
        return this.endTrailingIconTint;
    }

    public final InputFilter[] getFilters() {
        InputFilter[] filters = this.binding.d.getFilters();
        Intrinsics.i(filters, "getFilters(...)");
        return filters;
    }

    public final String getHelpText() {
        return this.helpText;
    }

    public final int getImeOptions() {
        return this.binding.d.getImeOptions();
    }

    public final float getInputTextSize() {
        return this.binding.d.getTextSize();
    }

    public final int getInputType() {
        return this.binding.d.getInputType();
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final e getLabelType() {
        return this.labelType;
    }

    public final ColorStateList getLeadingIconTint() {
        return this.leadingIconTint;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    public final int getMaxLines() {
        return this.maxLines;
    }

    public final int getMinLines() {
        return this.minLines;
    }

    public final String getPlaceholderText() {
        return this.placeholderText;
    }

    public final int getSelectionEnd() {
        return this.binding.d.getSelectionEnd();
    }

    public final int getSelectionStart() {
        return this.binding.d.getSelectionStart();
    }

    public final f getStartTrailingIconMode() {
        return this.startTrailingIconMode;
    }

    public final ColorStateList getStartTrailingIconTint() {
        return this.startTrailingIconTint;
    }

    public C3035a getTdDebugOverlayDelegator() {
        return this.tdDebugOverlayDelegator;
    }

    public final Editable getText() {
        return this.binding.d.getText();
    }

    public final TransformationMethod getTransformationMethod() {
        return this.binding.d.getTransformationMethod();
    }

    public final g getType() {
        return this.type;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h0() throws NoWhenBranchMatchedException {
        setStartTrailingIconClickListener(new View.OnClickListener() { // from class: qr.N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TdTextField.i0(view);
            }
        });
        int i2 = h.c[this.startTrailingIconMode.ordinal()];
        if (i2 == 1) {
            setStartTrailingIconVisibility(8);
        } else if (i2 == 2) {
            setStartTrailingIconResource(S2.l.U);
            setStartTrailingIconContentDescription(s50.h.c(this, o.j));
            setStartTrailingIconClickListener(new View.OnClickListener() { // from class: qr.O
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TdTextField.j0(this.C, view);
                }
            });
            ImageButton imageButton = this.binding.p;
            Intrinsics.i(imageButton, "startTrailingIcon");
            C(imageButton);
        } else if (i2 == 3) {
            setStartTrailingIconResource(S2.l.Y);
            setStartTrailingIconContentDescription(s50.h.c(this, o.m));
            this.binding.d.setTransformationMethod(PasswordTransformationMethod.getInstance());
            setStartTrailingIconClickListener(new View.OnClickListener() { // from class: qr.P
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TdTextField.k0(this.C, view);
                }
            });
            setStartTrailingIconVisibility(0);
        } else if (i2 == 4) {
            setStartTrailingIconResource(S2.l.W);
            setStartTrailingIconContentDescription(s50.h.c(this, o.k));
            setStartTrailingIconVisibility(0);
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            setStartTrailingIconVisibility(0);
        }
        l0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l0() {
        /*
            r4 = this;
            nr.F r0 = r4.binding
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.w
            java.lang.String r1 = "trailingIconFrame"
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            nr.F r1 = r4.binding
            android.widget.ImageButton r1 = r1.p
            java.lang.String r2 = "startTrailingIcon"
            kotlin.jvm.internal.Intrinsics.i(r1, r2)
            int r1 = r1.getVisibility()
            r2 = 0
            r3 = 8
            if (r1 != r3) goto L2c
            nr.F r4 = r4.binding
            android.widget.ImageButton r4 = r4.e
            java.lang.String r1 = "endTrailingIcon"
            kotlin.jvm.internal.Intrinsics.i(r4, r1)
            int r4 = r4.getVisibility()
            if (r4 != r3) goto L2c
            r4 = r2
            goto L2d
        L2c:
            r4 = 1
        L2d:
            if (r4 == 0) goto L30
            goto L31
        L30:
            r2 = r3
        L31:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdTextField.l0():void");
    }

    public final void m0(boolean withAnimation) {
        if (withAnimation) {
            this.binding.b.animate().alpha(0.0f).setDuration(200L).start();
        } else {
            this.binding.b.setAlpha(0.0f);
        }
    }

    public final void n0() {
        this.isShowingError = false;
        p0(true);
        o0(true);
        X(this.binding.k.getCurrentTextColor(), getHelpCounterColor());
    }

    public final void o0(boolean withAnimation) {
        if (withAnimation) {
            this.binding.f.animate().alpha(0.0f).setDuration(200L).start();
        } else {
            this.binding.f.setAlpha(0.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof TdTextFieldSavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        TdTextFieldSavedState tdTextFieldSavedState = (TdTextFieldSavedState) state;
        super.onRestoreInstanceState(tdTextFieldSavedState.getState());
        this.binding.d.onRestoreInstanceState(tdTextFieldSavedState.getEditTextState());
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new TdTextFieldSavedState(super.onSaveInstanceState(), this.binding.d.onSaveInstanceState());
    }

    public final void p0(boolean withAnimation) {
        if (withAnimation) {
            this.binding.g.animate().alpha(0.0f).setDuration(200L).start();
        } else {
            this.binding.g.setAlpha(0.0f);
        }
    }

    public final void q0() {
        this.isShowingError = false;
        p0(false);
        o0(false);
        this.binding.k.setTextColor(getHelpCounterColor());
    }

    public boolean r0(Context context, a2 a2Var) {
        return a.C0284a.a(this, context, a2Var);
    }

    public final boolean s0() {
        return (this.binding.d.getInputType() & 131087) == 131073;
    }

    public final void setCountViaGraphemeLength(boolean z) {
        this.isCountViaGraphemeLength = z;
        E();
        S();
    }

    public final void setCounterMaxLength(int i2) {
        this.counterMaxLength = i2;
        E();
    }

    public final void setCounterMode(a aVar) {
        Intrinsics.j(aVar, "value");
        this.counterMode = aVar;
        F();
    }

    public final void setCursorVisible(boolean z) {
        this.binding.d.setCursorVisible(z);
    }

    public final void setEditTextEnabled(boolean enabled) {
        this.binding.d.setEnabled(enabled);
        this.binding.m.setEnabled(enabled);
    }

    public final void setEditTextFocusChangeListener(View.OnFocusChangeListener listener) {
        Intrinsics.j(listener, "listener");
        this.binding.d.setOnFocusChangeListener(listener);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setEditTextTouchListener(View.OnTouchListener listener) {
        Intrinsics.j(listener, "listener");
        this.binding.d.setOnTouchListener(listener);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        v0(this, enabled);
        super.setEnabled(enabled);
    }

    public final void setEndTrailingIconClickListener(View.OnClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.binding.e.setOnClickListener(listener);
    }

    public final void setEndTrailingIconContentDescription(String contentDescription) {
        Intrinsics.j(contentDescription, "contentDescription");
        this.binding.e.setContentDescription(contentDescription);
    }

    public final void setEndTrailingIconDrawable(Drawable drawable) {
        setRawEndTrailingIconDrawable(u0(drawable));
    }

    public final void setEndTrailingIconLongClickListener(View.OnLongClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.binding.e.setOnLongClickListener(listener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setEndTrailingIconMode(f fVar) throws NoWhenBranchMatchedException {
        Intrinsics.j(fVar, "value");
        this.endTrailingIconMode = fVar;
        d0();
    }

    public final void setEndTrailingIconResource(int resId) {
        setRawEndTrailingIconDrawable(t0(resId));
    }

    public final void setEndTrailingIconTint(ColorStateList colorStateList) {
        this.endTrailingIconTint = colorStateList;
        H();
    }

    public final void setEndTrailingIconVisibility(int visibility) {
        if (this.endTrailingIconMode != f.None || visibility == 8) {
            this.binding.e.setVisibility(visibility);
            l0();
        }
    }

    public final void setFilledBgColor(b filledBgColor) {
        Intrinsics.j(filledBgColor, "filledBgColor");
        this.filledBgColor = filledBgColor;
        I();
    }

    public final void setFilters(InputFilter[] inputFilterArr) {
        Intrinsics.j(inputFilterArr, "value");
        this.binding.d.setFilters(inputFilterArr);
        S();
    }

    public final void setHelpText(String str) {
        Intrinsics.j(str, "value");
        this.helpText = str;
        L();
    }

    public final void setHint(String hint) {
        Intrinsics.j(hint, "hint");
        this.binding.d.setHint(hint);
    }

    public final void setImeOptions(int i2) {
        this.binding.d.setImeOptions(i2);
    }

    public final void setInputBoxHeight(int height) {
        this.inputBoxHeight = height;
        K();
        T();
    }

    public final void setInputBoxMaxHeight(int maxHeight) {
        this.inputBoxMaxHeight = Integer.valueOf(maxHeight);
        Q();
    }

    public final void setInputBoxMinHeight(int minHeight) {
        this.inputBoxMinHeight = Integer.valueOf(minHeight);
        T();
        A(this, false, 1, null);
    }

    public final void setInputTextSize(c inputTextSize) {
        Intrinsics.j(inputTextSize, "inputTextSize");
        this.binding.d.setTextSize(inputTextSize.getSize());
        this.binding.m.setTextSize(inputTextSize.getSize());
    }

    public final void setInputType(int i2) {
        this.binding.d.setInputType(i2);
        T();
        A(this, false, 1, null);
    }

    public final void setLabelText(String str) {
        Intrinsics.j(str, "value");
        this.labelText = str;
        M();
    }

    public final void setLabelType(e eVar) {
        Intrinsics.j(eVar, "value");
        this.labelType = eVar;
        if (eVar == e.Floating) {
            ImageButton imageButton = this.binding.l;
            Intrinsics.i(imageButton, "leadingIcon");
            s50.h.k(imageButton, (Integer) null, (Integer) null, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * 4.0f)), (Integer) null, 11, (Object) null);
        } else {
            ImageButton imageButton2 = this.binding.l;
            Intrinsics.i(imageButton2, "leadingIcon");
            s50.h.k(imageButton2, (Integer) null, (Integer) null, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * 0.0f)), (Integer) null, 11, (Object) null);
        }
        T();
        Q();
        A(this, false, 1, null);
        M();
        N(this.binding.d.isFocused());
    }

    public final void setLeadingIconClickListener(View.OnClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.binding.l.setOnClickListener(listener);
    }

    public final void setLeadingIconContentDescription(String contentDescription) {
        Intrinsics.j(contentDescription, "contentDescription");
        this.binding.l.setContentDescription(contentDescription);
    }

    public final void setLeadingIconDrawable(Drawable drawable) {
        setRawLeadingIconDrawable(u0(drawable));
    }

    public final void setLeadingIconLongClickListener(View.OnLongClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.binding.l.setOnLongClickListener(listener);
    }

    public final void setLeadingIconResource(int resId) {
        setRawLeadingIconDrawable(t0(resId));
    }

    public final void setLeadingIconTint(ColorStateList colorStateList) {
        this.leadingIconTint = colorStateList;
        P();
    }

    public final void setLeadingIconVisibility(int visibility) {
        this.binding.l.setVisibility(visibility);
    }

    public final void setLines(int lines) {
        this.binding.d.setLines(lines);
    }

    public final void setMaxLength(int i2) {
        this.maxLength = i2;
        S();
    }

    public final void setMaxLines(int i2) {
        this.binding.d.setMaxLines(i2);
        this.maxLines = i2;
    }

    public final void setMinLines(int i2) {
        this.binding.d.setMinLines(i2);
        this.minLines = i2;
    }

    public final void setOnClear(Function0<Unit> onClear) {
        Intrinsics.j(onClear, "onClear");
        this.onClearListener = onClear;
    }

    public final void setOnEditorActionListener(TextView.OnEditorActionListener l2) {
        Intrinsics.j(l2, "l");
        this.binding.d.setOnEditorActionListener(l2);
    }

    public final void setPlaceholderText(String str) {
        Intrinsics.j(str, "value");
        this.placeholderText = str;
        M();
    }

    public final void setRawEndTrailingIconDrawable(Drawable drawable) {
        this.binding.e.setImageDrawable(drawable);
    }

    public final void setRawEndTrailingIconResource(int resId) {
        this.binding.e.setImageResource(resId);
    }

    public final void setRawInputType(int type) {
        this.binding.d.setRawInputType(type);
        A(this, false, 1, null);
    }

    public final void setRawLeadingIconDrawable(Drawable drawable) {
        this.binding.l.setImageDrawable(drawable);
        if (drawable == null) {
            setLeadingIconVisibility(8);
        } else {
            setLeadingIconVisibility(0);
        }
    }

    public final void setRawLeadingIconResource(int resId) {
        this.binding.l.setImageResource(resId);
        setLeadingIconVisibility(0);
    }

    public final void setRawStartTrailingIconDrawable(Drawable drawable) {
        this.binding.p.setImageDrawable(drawable);
    }

    public final void setRawStartTrailingIconResource(int resId) {
        this.binding.p.setImageResource(resId);
    }

    public final void setRequired(boolean z) {
        this.isRequired = z;
        U();
    }

    public final void setSelection(int index) {
        this.binding.d.setSelection(index);
    }

    public final void setSingleLine(boolean isSingleLine) {
        this.binding.d.setSingleLine(isSingleLine);
        T();
        A(this, false, 1, null);
    }

    public final void setStartTrailingIconClickListener(View.OnClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.binding.p.setOnClickListener(listener);
    }

    public final void setStartTrailingIconContentDescription(String contentDescription) {
        Intrinsics.j(contentDescription, "contentDescription");
        this.binding.p.setContentDescription(contentDescription);
    }

    public final void setStartTrailingIconDrawable(Drawable drawable) {
        setRawStartTrailingIconDrawable(u0(drawable));
    }

    public final void setStartTrailingIconLongClickListener(View.OnLongClickListener listener) {
        Intrinsics.j(listener, "listener");
        this.binding.p.setOnLongClickListener(listener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setStartTrailingIconMode(f fVar) throws NoWhenBranchMatchedException {
        Intrinsics.j(fVar, "value");
        this.startTrailingIconMode = fVar;
        h0();
    }

    public final void setStartTrailingIconResource(int resId) {
        setRawStartTrailingIconDrawable(t0(resId));
    }

    public final void setStartTrailingIconTint(ColorStateList colorStateList) {
        this.startTrailingIconTint = colorStateList;
        V();
    }

    public final void setStartTrailingIconVisibility(int visibility) {
        if (this.startTrailingIconMode != f.None || visibility == 8) {
            this.binding.p.setVisibility(visibility);
            l0();
        }
    }

    public final void setText(Editable editable) {
        this.binding.d.setText(editable);
    }

    public final void setTransformationMethod(TransformationMethod transformationMethod) {
        this.binding.d.setTransformationMethod(transformationMethod);
    }

    public final void setType(g gVar) {
        Intrinsics.j(gVar, "value");
        this.type = gVar;
        W();
    }

    public final StateListDrawable t0(int resId) {
        return u0(D2.b.getDrawable(getContext(), resId));
    }

    public final StateListDrawable u0(Drawable defaultDrawable) {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable drawableMutate = (defaultDrawable == null || (constantState = defaultDrawable.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable()) == null) ? null : drawableNewDrawable.mutate();
        if (drawableMutate != null) {
            drawableMutate.setAlpha(179);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableMutate);
        stateListDrawable.addState(new int[0], defaultDrawable);
        return stateListDrawable;
    }

    public final void v0(ViewGroup vg, boolean enabled) {
        for (View view : o0.b(vg)) {
            view.setEnabled(enabled);
            if (view instanceof ViewGroup) {
                v0((ViewGroup) view, enabled);
            }
        }
    }

    public final void w0(TextWatcher watcher) {
        Intrinsics.j(watcher, "watcher");
        this.binding.d.removeTextChangedListener(watcher);
    }

    public final void x0() {
        this.binding.q.setImportantForAccessibility(2);
        this.binding.d.setImportantForAccessibility(1);
        this.binding.d.requestFocus();
    }

    public final void y(TextWatcher textWatcher) {
        Intrinsics.j(textWatcher, "textWatcher");
        this.binding.d.addTextChangedListener(textWatcher);
    }

    public final void y0() {
        i0.r0(this.binding.q, new l());
    }

    public final void z(final boolean retry) {
        this.binding.d.post(new Runnable() { // from class: qr.M
            @Override // java.lang.Runnable
            public final void run() {
                TdTextField.B(this.C, retry);
            }
        });
    }

    public void z0(ColorMode colorMode, ColorMode colorMode2, boolean z) {
        a.C0284a.b(this, colorMode, colorMode2, z);
    }

    public /* synthetic */ TdTextField(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }

    public final void setText(String text) {
        Intrinsics.j(text, "text");
        this.binding.d.setText(text);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdTextField(Context context, AttributeSet attributeSet, int i2, int i3) throws NoWhenBranchMatchedException {
        Object objB;
        Editable text;
        super(context, attributeSet, i2, i3);
        Intrinsics.j(context, "context");
        F fC = F.c(LayoutInflater.from(context), this, true);
        Intrinsics.i(fC, "inflate(...)");
        this.binding = fC;
        this.inputBoxHeight = -2;
        this.filledBgColor = b.Gray050A;
        this.themeManager = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.D
            public final Object invoke() {
                return TdTextField.P0();
            }
        });
        this.mTextWatcher = new k();
        this.colorModeDelegate = new i();
        this.customThemeDelegate = new j();
        B b2 = null;
        this.tdDebugOverlayDelegator = new C3035a(b2, 1, b2);
        this.labelText = "";
        this.placeholderText = "";
        this.helpText = "";
        this.type = g.Filled;
        this.labelType = e.Top;
        f fVar = f.None;
        this.endTrailingIconMode = fVar;
        this.startTrailingIconMode = fVar;
        this.maxLines = Integer.MAX_VALUE;
        this.counterMode = a.None;
        this.maxLength = -1;
        y0();
        setAddStatesFromChildren(true);
        fC.getRoot().setAddStatesFromChildren(true);
        fC.q.setAddStatesFromChildren(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{S2.i.b});
        ColorMode.Companion companion = ColorMode.INSTANCE;
        ColorMode colorModeA = companion.a(typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal()));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, q.v, i2, i3);
        z0(colorModeA, companion.a(typedArrayObtainStyledAttributes2.getInt(q.w, colorModeA.ordinal())), false);
        getCustomThemeDelegate().setCustomThemeAllow(typedArrayObtainStyledAttributes2.getBoolean(q.x, true), false);
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, q.D0, i2, i3);
        setType(g.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.g1, 0)));
        setLabelType(e.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.Z0, 0)));
        String string = typedArrayObtainStyledAttributes3.getString(q.Y0);
        setLabelText(string == null ? "" : string);
        String string2 = typedArrayObtainStyledAttributes3.getString(q.c1);
        setPlaceholderText(string2 == null ? "" : string2);
        String string3 = typedArrayObtainStyledAttributes3.getString(q.R0);
        setHelpText(string3 == null ? "" : string3);
        try {
            Result.Companion companion2 = Result.D;
            objB = Result.b(Integer.valueOf(typedArrayObtainStyledAttributes3.getDimensionPixelSize(q.S0, -2)));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        this.inputBoxHeight = ((Number) (Result.e(objB) != null ? Integer.valueOf(typedArrayObtainStyledAttributes3.getInt(q.S0, -2)) : objB)).intValue();
        int i4 = q.T0;
        if (typedArrayObtainStyledAttributes3.hasValue(i4)) {
            this.inputBoxMaxHeight = Integer.valueOf(typedArrayObtainStyledAttributes3.getDimensionPixelSize(i4, Integer.MAX_VALUE));
        }
        int i5 = q.U0;
        if (typedArrayObtainStyledAttributes3.hasValue(i5)) {
            this.inputBoxMinHeight = Integer.valueOf(typedArrayObtainStyledAttributes3.getDimensionPixelSize(i5, 0));
        }
        setCounterMode(a.INSTANCE.a(typedArrayObtainStyledAttributes3.getInteger(q.M0, 0)));
        setCounterMaxLength(typedArrayObtainStyledAttributes3.getInteger(q.L0, 0));
        setRequired(typedArrayObtainStyledAttributes3.getBoolean(q.X0, false));
        f.Companion companion4 = f.INSTANCE;
        setEndTrailingIconMode(companion4.a(typedArrayObtainStyledAttributes3.getInteger(q.N0, 0)));
        setStartTrailingIconMode(companion4.a(typedArrayObtainStyledAttributes3.getInteger(q.d1, 0)));
        this.filledBgColor = b.INSTANCE.a(typedArrayObtainStyledAttributes3.getInteger(q.Q0, 0));
        setCountViaGraphemeLength(typedArrayObtainStyledAttributes3.getBoolean(q.W0, false));
        setInputTextSize(c.INSTANCE.a(typedArrayObtainStyledAttributes3.getInteger(q.V0, 0)));
        Drawable drawable = typedArrayObtainStyledAttributes3.getDrawable(q.a1);
        if (drawable != null) {
            setLeadingIconDrawable(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes3.getDrawable(q.e1);
        if (drawable2 != null) {
            setStartTrailingIconDrawable(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes3.getDrawable(q.O0);
        if (drawable3 != null) {
            setEndTrailingIconDrawable(drawable3);
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes3.getColorStateList(q.b1);
        if (colorStateList != null) {
            setLeadingIconTint(colorStateList);
        }
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes3.getColorStateList(q.f1);
        if (colorStateList2 != null) {
            setStartTrailingIconTint(colorStateList2);
        }
        ColorStateList colorStateList3 = typedArrayObtainStyledAttributes3.getColorStateList(q.P0);
        if (colorStateList3 != null) {
            setEndTrailingIconTint(colorStateList3);
        }
        int i6 = q.F0;
        if (typedArrayObtainStyledAttributes3.hasValue(i6)) {
            setMaxLines(typedArrayObtainStyledAttributes3.getInteger(i6, Integer.MAX_VALUE));
        }
        int i7 = q.H0;
        if (typedArrayObtainStyledAttributes3.hasValue(i7)) {
            setMinLines(typedArrayObtainStyledAttributes3.getInteger(i7, 0));
        }
        int i8 = q.G0;
        if (typedArrayObtainStyledAttributes3.hasValue(i8)) {
            setLines(typedArrayObtainStyledAttributes3.getInteger(i8, -1));
        }
        int i9 = q.E0;
        if (typedArrayObtainStyledAttributes3.hasValue(i9) && ((text = this.binding.d.getText()) == null || text.length() == 0)) {
            String string4 = typedArrayObtainStyledAttributes3.getString(i9);
            setText(string4 != null ? string4 : "");
        }
        int i10 = q.I0;
        if (typedArrayObtainStyledAttributes3.hasValue(i10)) {
            setMaxLength(typedArrayObtainStyledAttributes3.getInteger(i10, -1));
        }
        setInputType(typedArrayObtainStyledAttributes3.getInt(q.J0, this.binding.d.getInputType()));
        setImeOptions(typedArrayObtainStyledAttributes3.getInt(q.K0, this.binding.d.getImeOptions()));
        typedArrayObtainStyledAttributes3.recycle();
        K();
        T();
        Q();
        A(this, false, 1, null);
        y(this.mTextWatcher);
        this.binding.q.setOnClickListener(new View.OnClickListener() { // from class: qr.E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TdTextField.r(this.C, view);
            }
        });
    }

    public final void setText(int resId) {
        this.binding.d.setText(resId);
    }

    public static final void e0(View view) {
    }

    public static final void i0(View view) {
    }

    /* JADX INFO: compiled from: TdTextField.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/kakao/talk/core/ui/widget/TdTextField$k", "Landroid/text/TextWatcher;", "", "text", "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k implements TextWatcher {
        public k() {
        }

        @Override // android.text.TextWatcher
        @SuppressLint({"SetTextI18n"})
        public void afterTextChanged(Editable text) {
            TdTextField.this.E();
            f endTrailingIconMode = TdTextField.this.getEndTrailingIconMode();
            f fVar = f.Clear;
            if (endTrailingIconMode == fVar) {
                TdTextField tdTextField = TdTextField.this;
                ImageButton imageButton = tdTextField.binding.e;
                Intrinsics.i(imageButton, "endTrailingIcon");
                tdTextField.C(imageButton);
            }
            if (TdTextField.this.getStartTrailingIconMode() == fVar) {
                TdTextField tdTextField2 = TdTextField.this;
                ImageButton imageButton2 = tdTextField2.binding.p;
                Intrinsics.i(imageButton2, "startTrailingIcon");
                tdTextField2.C(imageButton2);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
            int lineCount = TdTextField.this.binding.d.getLineCount();
            if ((lineCount <= 1 || TdTextField.this.nLines > 1) && (lineCount > 1 || TdTextField.this.nLines <= 1)) {
                return;
            }
            TdTextField.this.nLines = lineCount;
            TdTextField.A(TdTextField.this, false, 1, null);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }
    }
}
