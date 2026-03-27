package com.kakao.talk.core.ui.widget;

import IZ.a2;
import S2.j;
import S2.l;
import S2.m;
import S2.q;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.core.ui.widget.a;
import h3.C3035a;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pr.AbstractC3063b;
import ry0.A0;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;
import ry0.K;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: compiled from: TdChip.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b)\b\u0007\u0018\u0000 Ú\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0006Û\u0002Ü\u0002Ý\u0002B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0019\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010\u001cJ\u000f\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010\u0015J\u000f\u0010+\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010\u0015J\u0011\u0010,\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b.\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b/\u0010-J\u0017\u00101\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0019H\u0002¢\u0006\u0004\b1\u0010\u001cJ\u000f\u00102\u001a\u00020\u0013H\u0002¢\u0006\u0004\b2\u0010\u0015J\u000f\u00103\u001a\u00020\u0013H\u0002¢\u0006\u0004\b3\u0010\u0015J\u000f\u00104\u001a\u00020\u0013H\u0014¢\u0006\u0004\b4\u0010\u0015J\u000f\u00105\u001a\u00020\u0013H\u0014¢\u0006\u0004\b5\u0010\u0015J\r\u00106\u001a\u00020\u0013¢\u0006\u0004\b6\u0010\u0015J/\u0010;\u001a\u00020\u00132\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\bH\u0014¢\u0006\u0004\b;\u0010<J\u001f\u0010?\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\bH\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00132\u0006\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020\bH\u0014¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u0013¢\u0006\u0004\bI\u0010\u0015J\u000f\u0010J\u001a\u00020\u0013H\u0007¢\u0006\u0004\bJ\u0010\u0015J\u0019\u0010M\u001a\u00020\u00192\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0013H\u0007¢\u0006\u0004\bO\u0010\u0015J\u0017\u0010Q\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u0010H\u0007¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0013H\u0007¢\u0006\u0004\bS\u0010\u0015J\u000f\u0010T\u001a\u00020\u0013H\u0007¢\u0006\u0004\bT\u0010\u0015J!\u0010W\u001a\u00020\u00132\b\b\u0001\u0010U\u001a\u00020\b2\b\b\u0002\u0010V\u001a\u00020\u0019¢\u0006\u0004\bW\u0010XJ!\u0010Y\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010V\u001a\u00020\u0019¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b[\u0010#J!\u0010_\u001a\u00020\u00132\b\b\u0002\u0010]\u001a\u00020\\2\b\b\u0002\u0010^\u001a\u00020\b¢\u0006\u0004\b_\u0010`J#\u0010d\u001a\u00020\u00132\b\u0010]\u001a\u0004\u0018\u00010a2\b\u0010c\u001a\u0004\u0018\u00010bH\u0016¢\u0006\u0004\bd\u0010eJ!\u0010g\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\\2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bg\u0010hJ\u0015\u0010j\u001a\u00020\u00132\u0006\u0010i\u001a\u00020\u0019¢\u0006\u0004\bj\u0010\u001cJ\u0015\u0010l\u001a\u00020\u00132\u0006\u0010k\u001a\u00020\u0019¢\u0006\u0004\bl\u0010\u001cJ\u001b\u0010o\u001a\u00020\u00132\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00130m¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\u0013¢\u0006\u0004\bq\u0010\u0015J\u001f\u0010t\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010s\u001a\u00020rH\u0016¢\u0006\u0004\bt\u0010uJ\u0015\u0010x\u001a\u00020\u00132\u0006\u0010w\u001a\u00020v¢\u0006\u0004\bx\u0010yJ\u0015\u0010{\u001a\u00020\u00132\u0006\u0010z\u001a\u00020\u0019¢\u0006\u0004\b{\u0010\u001cJ\r\u0010|\u001a\u00020\b¢\u0006\u0004\b|\u0010}R\u001d\u0010\u0082\u0001\u001a\u00020~8\u0016X\u0096\u0004¢\u0006\u000e\n\u0004\b\u0018\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0087\u0001\u001a\u00030\u0083\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bq\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001f\u0010\u008c\u0001\u001a\u00030\u0088\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\"\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008e\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010\u008d\u0001R\u0018\u0010w\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R1\u0010\u0093\u0001\u001a\u00020\u00192\u0007\u0010\u0091\u0001\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010\u008d\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0005\b\u0095\u0001\u0010\u001cR\u0019\u0010\u0097\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u008d\u0001R\u001f\u0010s\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R+\u0010c\u001a\u00030\u009c\u00012\b\u0010\u0091\u0001\u001a\u00030\u009c\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010¤\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0016\u0010¦\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¥\u0001\u0010\"R/\u0010ª\u0001\u001a\u00020\b2\u0007\u0010\u0091\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0004\bt\u0010\"\u001a\u0005\b§\u0001\u0010}\"\u0006\b¨\u0001\u0010©\u0001R,\u0010°\u0001\u001a\u00030«\u00012\b\u0010\u0091\u0001\u001a\u00030«\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R3\u0010·\u0001\u001a\u00030±\u00012\b\u0010\u0091\u0001\u001a\u00030±\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b&\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R\u0017\u0010¸\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\"R\u001a\u0010¼\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001a\u0010¾\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bW\u0010½\u0001R\u001b\u0010À\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010½\u0001R1\u0010Â\u0001\u001a\u00020\u00192\u0007\u0010\u0091\u0001\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÁ\u0001\u0010\u008d\u0001\u001a\u0006\bÂ\u0001\u0010\u0094\u0001\"\u0005\bÃ\u0001\u0010\u001cR\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010½\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010½\u0001R5\u0010Í\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0005\bÌ\u0001\u0010RR5\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÎ\u0001\u0010É\u0001\u001a\u0006\bÏ\u0001\u0010Ë\u0001\"\u0005\bÐ\u0001\u0010RR5\u0010Õ\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÒ\u0001\u0010É\u0001\u001a\u0006\bÓ\u0001\u0010Ë\u0001\"\u0005\bÔ\u0001\u0010RR5\u0010Ù\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÖ\u0001\u0010É\u0001\u001a\u0006\b×\u0001\u0010Ë\u0001\"\u0005\bØ\u0001\u0010RR5\u0010Ý\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÚ\u0001\u0010É\u0001\u001a\u0006\bÛ\u0001\u0010Ë\u0001\"\u0005\bÜ\u0001\u0010RR5\u0010á\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÞ\u0001\u0010É\u0001\u001a\u0006\bß\u0001\u0010Ë\u0001\"\u0005\bà\u0001\u0010RR'\u0010å\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bâ\u0001\u0010\"\u001a\u0005\bã\u0001\u0010}\"\u0006\bä\u0001\u0010©\u0001R'\u0010é\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bæ\u0001\u0010\"\u001a\u0005\bç\u0001\u0010}\"\u0006\bè\u0001\u0010©\u0001R*\u0010í\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bê\u0001\u0010É\u0001\u001a\u0006\bë\u0001\u0010Ë\u0001\"\u0005\bì\u0001\u0010RR*\u0010ñ\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bî\u0001\u0010É\u0001\u001a\u0006\bï\u0001\u0010Ë\u0001\"\u0005\bð\u0001\u0010RR*\u0010õ\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010É\u0001\u001a\u0006\bó\u0001\u0010Ë\u0001\"\u0005\bô\u0001\u0010RR*\u0010ù\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bö\u0001\u0010É\u0001\u001a\u0006\b÷\u0001\u0010Ë\u0001\"\u0005\bø\u0001\u0010RR*\u0010ý\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bú\u0001\u0010É\u0001\u001a\u0006\bû\u0001\u0010Ë\u0001\"\u0005\bü\u0001\u0010RR?\u0010\u0086\u0002\u001a\u0018\u0012\u0005\u0012\u00030ÿ\u0001\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0013\u0018\u00010þ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002\"\u0006\b\u0084\u0002\u0010\u0085\u0002R!\u0010\u0089\u0002\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0019\u0010\u008b\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008d\u0001R!\u0010\u008d\u0002\u001a\u00020\u00198B@\u0002X\u0082\u000e¢\u0006\u0010\n\u0006\b\u008c\u0002\u0010\u008d\u0001\u001a\u0006\b¢\u0001\u0010\u0094\u0001R!\u0010\u0090\u0002\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008e\u0002\u0010\u0099\u0001\u001a\u0005\b\u008f\u0002\u0010-R!\u0010\u0093\u0002\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0091\u0002\u0010\u0099\u0001\u001a\u0005\b\u0092\u0002\u0010-R!\u0010\u0096\u0002\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0094\u0002\u0010\u0099\u0001\u001a\u0005\b\u0095\u0002\u0010-R!\u0010\u0099\u0002\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0097\u0002\u0010\u0099\u0001\u001a\u0005\b\u0098\u0002\u0010-R!\u0010\u009c\u0002\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009a\u0002\u0010\u0099\u0001\u001a\u0005\b\u009b\u0002\u0010-R\u0018\u0010k\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u008d\u0001R\u001b\u0010 \u0002\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R0\u0010¤\u0002\u001a\u00020\b2\u0007\u0010\u0091\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0005\b¡\u0002\u0010\"\u001a\u0005\b¢\u0002\u0010}\"\u0006\b£\u0002\u0010©\u0001R\u001c\u0010¨\u0002\u001a\u0005\u0018\u00010¥\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010§\u0002R\u0019\u0010«\u0002\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u0018\u0010\u00ad\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¬\u0002\u0010\"R\u0017\u0010°\u0002\u001a\u00030®\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¯\u0002\u0010\u0017R\u0018\u0010²\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0002\u0010\"R\u001b\u0010´\u0002\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0002\u0010ª\u0002R\u001c\u0010¸\u0002\u001a\u0005\u0018\u00010µ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010·\u0002R\u001b\u0010»\u0002\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010º\u0002R\u0017\u0010¼\u0002\u001a\u00020\u00198BX\u0082\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010\u0094\u0001R\u0017\u0010½\u0002\u001a\u00020\u00198BX\u0082\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010\u0094\u0001R\u0017\u0010¿\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\b¾\u0002\u0010Ë\u0001R\u0017\u0010Á\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÀ\u0002\u0010Ë\u0001R\u0017\u0010Ã\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÂ\u0002\u0010Ë\u0001R\u0019\u0010Å\u0002\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÄ\u0002\u0010Ë\u0001R\u0017\u0010Ç\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÆ\u0002\u0010Ë\u0001R\u0017\u0010É\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÈ\u0002\u0010Ë\u0001R\u0019\u0010Ë\u0002\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÊ\u0002\u0010Ë\u0001R\u0017\u0010Í\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÌ\u0002\u0010Ë\u0001R\u0017\u0010Ï\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÎ\u0002\u0010Ë\u0001R\u0019\u0010Ñ\u0002\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÐ\u0002\u0010Ë\u0001R\u0017\u0010Ó\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÒ\u0002\u0010Ë\u0001R\u0017\u0010Õ\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÔ\u0002\u0010Ë\u0001R\u0017\u0010×\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÖ\u0002\u0010Ë\u0001R\u0014\u0010Ù\u0002\u001a\u00020\u00108G¢\u0006\b\u001a\u0006\bØ\u0002\u0010Ë\u0001¨\u0006Þ\u0002"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdChip;", "Landroidx/appcompat/widget/AppCompatCheckBox;", "Lcom/kakao/talk/core/ui/widget/a;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/TypedArray;", "typedArray", "index", "Landroid/content/res/ColorStateList;", "J", "(Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;", "", "a0", "()V", "E", "F", "G", "", "applyChipIconTint", "setIconDrawable", "(Z)V", "u0", "g0", "s0", "Landroid/graphics/Bitmap;", "bitmap", "I", "(Landroid/graphics/Bitmap;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "T", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "isChecked", "t0", "l0", "i0", "getChipIconDrawable", "()Landroid/graphics/drawable/Drawable;", "getFoldDrawable", "getCloseDrawable", "pressed", "setCloseIconPressed", "o0", "p0", "onAttachedToWindow", "onDetachedFromWindow", "D", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "extraSpace", "", "onCreateDrawableState", "(I)[I", "h0", "r0", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "j0", "colorStateList", "k0", "(Landroid/content/res/ColorStateList;)V", "n0", "q0", "drawableId", "updateChipDrawableTint", "W", "(IZ)V", "X", "(Landroid/graphics/drawable/Drawable;Z)V", "setChipIcon", "", "text", "count", "U", "(Ljava/lang/String;I)V", "", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "number", "d0", "(Ljava/lang/String;Ljava/lang/Integer;)V", "holdState", "setRequestChipFocus", "isTransparentBackground", "setTransparentBackground", "Lkotlin/Function0;", "callback", "setOnCloseIconListener", "(Lkotlin/jvm/functions/Function0;)V", "H", "LIZ/a2;", "themeManager", "R", "(Landroid/content/Context;LIZ/a2;)Z", "Lcom/kakao/talk/core/ui/widget/TdChip$b$c;", "clickAction", "m0", "(Lcom/kakao/talk/core/ui/widget/TdChip$b$c;)V", "enable", "setBlurEnable", "getBadgeDrawableSpace", "()I", "Lqr/b;", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "Lor/a;", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "tdDebugOverlayDelegator", "Z", "requestMatchParentHeight", "K", "Lcom/kakao/talk/core/ui/widget/TdChip$b$c;", "value", "L", "isCustomThemeEnabled", "()Z", "setCustomThemeEnabled", "M", "closeIconPressed", "N", "Lkotlin/Lazy;", "getThemeManager", "()LIZ/a2;", "Lcom/kakao/talk/core/ui/widget/TdChip$b$f;", "O", "Lcom/kakao/talk/core/ui/widget/TdChip$b$f;", "getType", "()Lcom/kakao/talk/core/ui/widget/TdChip$b$f;", "Lcom/kakao/talk/core/ui/widget/TdChip$b$d;", "P", "Lcom/kakao/talk/core/ui/widget/TdChip$b$d;", "shape", "Q", "originPaddingStart", "getChipPaddingStart", "setChipPaddingStart", "(I)V", "chipPaddingStart", "Lcom/kakao/talk/core/ui/widget/TdChip$b$b;", "S", "Lcom/kakao/talk/core/ui/widget/TdChip$b$b;", "getChipOptionType", "()Lcom/kakao/talk/core/ui/widget/TdChip$b$b;", "chipOptionType", "Lcom/kakao/talk/core/ui/widget/TdChip$b$a;", "Lcom/kakao/talk/core/ui/widget/TdChip$b$a;", "getChipIconShape", "()Lcom/kakao/talk/core/ui/widget/TdChip$b$a;", "setChipIconShape", "(Lcom/kakao/talk/core/ui/widget/TdChip$b$a;)V", "chipIconShape", "chipDrawablePadding", "Lcom/kakao/talk/core/ui/widget/TdChip$b$e;", "V", "Lcom/kakao/talk/core/ui/widget/TdChip$b$e;", "size", "Landroid/graphics/drawable/Drawable;", "chipIcon", "V0", "chipIconPlaceHolder", "i1", "isAllowChipIconTint", "setAllowChipIconTint", "x1", "foldIcon", "y1", "closeIcon", "A1", "Landroid/content/res/ColorStateList;", "getCustomBackgroundColorStateList", "()Landroid/content/res/ColorStateList;", "setCustomBackgroundColorStateList", "customBackgroundColorStateList", "B1", "getCustomBorderColorStateList", "setCustomBorderColorStateList", "customBorderColorStateList", "C1", "getCustomTextColorStateList", "setCustomTextColorStateList", "customTextColorStateList", "Q1", "getCustomChipIconColorStateList", "setCustomChipIconColorStateList", "customChipIconColorStateList", "V1", "getCustomFoldIconColorStateList", "setCustomFoldIconColorStateList", "customFoldIconColorStateList", "X1", "getCustomCloseIconColorStateList", "setCustomCloseIconColorStateList", "customCloseIconColorStateList", "i2", "getCustomCloseIconColor", "setCustomCloseIconColor", "customCloseIconColor", "x2", "getCustomFoldIconColor", "setCustomFoldIconColor", "customFoldIconColor", "y2", "getBackgroundTintColorOnBlur", "setBackgroundTintColorOnBlur", "backgroundTintColorOnBlur", "A2", "getTextColorOnBlur", "setTextColorOnBlur", "textColorOnBlur", "B2", "getBorderColorOnBlur", "setBorderColorOnBlur", "borderColorOnBlur", "C2", "getRippleColorOnBlur", "setRippleColorOnBlur", "rippleColorOnBlur", "P2", "getChipIconTintColorOnBlur", "setChipIconTintColorOnBlur", "chipIconTintColorOnBlur", "Lkotlin/Function2;", "Landroid/widget/CompoundButton;", "Q2", "Lkotlin/jvm/functions/Function2;", "getOnCheckedChangeListener", "()Lkotlin/jvm/functions/Function2;", "setOnCheckedChangeListener", "(Lkotlin/jvm/functions/Function2;)V", "onCheckedChangeListener", "V2", "Lkotlin/jvm/functions/Function0;", "onCloseIconListener", "X2", "isChipItemHeld", "P3", "isChipIconVisible", "Q3", "getIconCloseButtonLarge", "iconCloseButtonLarge", "V3", "getIconCloseButtonMedium", "iconCloseButtonMedium", "X4", "getIconCloseButtonSmall", "iconCloseButtonSmall", "L5", "getIconFoldLarge", "iconFoldLarge", "M5", "getIconFoldMedium", "iconFoldMedium", "N5", "O5", "Ljava/lang/Integer;", "numberText", "P5", "getMaxNumber", "setMaxNumber", "maxNumber", "Lpr/b;", "Q5", "Lpr/b;", "badgeDrawable", "R5", "Ljava/lang/String;", "badgeText", "S5", "badgeMaxCount", "", "T5", "badgePaddingStart", "U5", "chipIconSizeForIconOnlyStyle", "V5", "chipSeparatedText", "Lry0/A0;", "W5", "Lry0/A0;", "circleCropJob", "X5", "Landroid/graphics/Bitmap;", "circleCropBitmap", "isCloseIconVisible", "isFoldIconVisible", "getFoldDrawableColorStateList", "foldDrawableColorStateList", "getCloseDrawableColorStateList", "closeDrawableColorStateList", "getThemeBackgroundColorStateList", "themeBackgroundColorStateList", "getThemeBorderColorStateList", "themeBorderColorStateList", "getThemeTextColorStateList", "themeTextColorStateList", "getThemeRippleColorStateList", "themeRippleColorStateList", "getThemeChipDrawableColorStateList", "themeChipDrawableColorStateList", "getThemeFoldDrawableColorStateList", "themeFoldDrawableColorStateList", "getThemeCloseDrawableColorStateList", "themeCloseDrawableColorStateList", "getBorderColorStateList", "borderColorStateList", "getBackgroundColorStateList", "backgroundColorStateList", "getTextColorStateList", "textColorStateList", "getRippleColorStateList", "rippleColorStateList", "getChipDrawableColorStateList", "chipDrawableColorStateList", "Y5", "a", "b", "c", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ClickableViewAccessibility", "CustomViewStyleable"})
@SourceDebugExtension
public final class TdChip extends AppCompatCheckBox implements com.kakao.talk.core.ui.widget.a {
    public static final int Z5 = 8;

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public ColorStateList customBackgroundColorStateList;

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public ColorStateList textColorOnBlur;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public ColorStateList customBorderColorStateList;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public ColorStateList borderColorOnBlur;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public ColorStateList customTextColorStateList;

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public ColorStateList rippleColorOnBlur;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final C3035a tdDebugOverlayDelegator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public boolean requestMatchParentHeight;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public Companion.c clickAction;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean isCustomThemeEnabled;

    /* JADX INFO: renamed from: L5, reason: from kotlin metadata */
    public final Lazy iconFoldLarge;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public boolean closeIconPressed;

    /* JADX INFO: renamed from: M5, reason: from kotlin metadata */
    public final Lazy iconFoldMedium;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Lazy themeManager;

    /* JADX INFO: renamed from: N5, reason: from kotlin metadata */
    public boolean isTransparentBackground;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public Companion.f type;

    /* JADX INFO: renamed from: O5, reason: from kotlin metadata */
    public Integer numberText;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public Companion.d shape;

    /* JADX INFO: renamed from: P2, reason: from kotlin metadata */
    public ColorStateList chipIconTintColorOnBlur;

    /* JADX INFO: renamed from: P3, reason: from kotlin metadata */
    public boolean isChipIconVisible;

    /* JADX INFO: renamed from: P5, reason: from kotlin metadata */
    public int maxNumber;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final int originPaddingStart;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public ColorStateList customChipIconColorStateList;

    /* JADX INFO: renamed from: Q2, reason: from kotlin metadata */
    public Function2<? super CompoundButton, ? super Boolean, Unit> onCheckedChangeListener;

    /* JADX INFO: renamed from: Q3, reason: from kotlin metadata */
    public final Lazy iconCloseButtonLarge;

    /* JADX INFO: renamed from: Q5, reason: from kotlin metadata */
    public AbstractC3063b badgeDrawable;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public int chipPaddingStart;

    /* JADX INFO: renamed from: R5, reason: from kotlin metadata */
    public String badgeText;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public Companion.EnumC0282b chipOptionType;

    /* JADX INFO: renamed from: S5, reason: from kotlin metadata */
    public int badgeMaxCount;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public Companion.a chipIconShape;

    /* JADX INFO: renamed from: T5, reason: from kotlin metadata */
    public final float badgePaddingStart;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public int chipDrawablePadding;

    /* JADX INFO: renamed from: U5, reason: from kotlin metadata */
    public int chipIconSizeForIconOnlyStyle;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public Companion.e size;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public Drawable chipIconPlaceHolder;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public ColorStateList customFoldIconColorStateList;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    public Function0<Unit> onCloseIconListener;

    /* JADX INFO: renamed from: V3, reason: from kotlin metadata */
    public final Lazy iconCloseButtonMedium;

    /* JADX INFO: renamed from: V5, reason: from kotlin metadata */
    public String chipSeparatedText;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public Drawable chipIcon;

    /* JADX INFO: renamed from: W5, reason: from kotlin metadata */
    public A0 circleCropJob;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public ColorStateList customCloseIconColorStateList;

    /* JADX INFO: renamed from: X2, reason: from kotlin metadata */
    public boolean isChipItemHeld;

    /* JADX INFO: renamed from: X4, reason: from kotlin metadata */
    public final Lazy iconCloseButtonSmall;

    /* JADX INFO: renamed from: X5, reason: from kotlin metadata */
    public Bitmap circleCropBitmap;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public boolean isAllowChipIconTint;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public int customCloseIconColor;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public Drawable foldIcon;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public int customFoldIconColor;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public Drawable closeIcon;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public ColorStateList backgroundTintColorOnBlur;

    /* JADX INFO: compiled from: TdChip.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdChip$a;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "Landroid/content/res/ColorStateList;", "colorStateList", "<init>", "(Landroid/content/res/ColorStateList;)V", "Landroid/text/TextPaint;", "tp", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "C", "Landroid/content/res/ColorStateList;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends CharacterStyle implements UpdateAppearance {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final ColorStateList colorStateList;

        public a(ColorStateList colorStateList) {
            this.colorStateList = colorStateList;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint tp2) {
            Intrinsics.j(tp2, "tp");
            ColorStateList colorStateList = this.colorStateList;
            if (colorStateList != null) {
                tp2.setColor(colorStateList.getColorForState(tp2.drawableState, tp2.getColor()));
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdChip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdChip$c;", "", "<init>", "(Ljava/lang/String;I)V", "Both", "Start", "End", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c Both = new c("Both", 0);
        public static final c Start = new c("Start", 1);
        public static final c End = new c("End", 2);

        private static final /* synthetic */ c[] $values() {
            return new c[]{Both, Start, End};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntriesKt.a(cVarArr$values);
        }

        private c(String str, int i) {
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
    }

    /* JADX INFO: compiled from: TdChip.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[Companion.f.values().length];
            try {
                iArr[Companion.f.Tab.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Companion.f.Curation.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Companion.f.Option.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[Companion.EnumC0282b.values().length];
            try {
                iArr2[Companion.EnumC0282b.Close.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Companion.EnumC0282b.Fold.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
            int[] iArr3 = new int[Companion.a.values().length];
            try {
                iArr3[Companion.a.Circle.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            c = iArr3;
            int[] iArr4 = new int[Companion.e.values().length];
            try {
                iArr4[Companion.e.XLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[Companion.e.Large.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[Companion.e.Medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[Companion.e.Small.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            d = iArr4;
        }
    }

    /* JADX INFO: compiled from: TdChip.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdChip$e", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends AbstractC3096b {
        public e() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) throws NoWhenBranchMatchedException {
            Intrinsics.j(colorMode, "colorMode");
            TdChip.this.a0();
        }
    }

    /* JADX INFO: compiled from: TdChip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.TdChip$cropCircleBitmap$1", f = "TdChip.kt", l = {1065}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class f extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ Bitmap F;

        /* JADX INFO: compiled from: TdChip.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lry0/M;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.TdChip$cropCircleBitmap$1$1", f = "TdChip.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Bitmap>, Object> {
            public int C;
            public final /* synthetic */ Bitmap D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Bitmap bitmap, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = bitmap;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return c50.a.c(this.D, (Integer) null, 1, (Object) null);
            }

            public final Object invoke(M m, Continuation<? super Bitmap> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Bitmap bitmap, Continuation<? super f> continuation) {
            super(2, continuation);
            this.F = bitmap;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TdChip.this.new f(this.F, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Type inference failed for: r11v2, types: [android.view.View, com.kakao.talk.core.ui.widget.TdChip] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            TdChip tdChip;
            Object objF = rx0.a.f();
            int i = this.D;
            if (i == 0) {
                ResultKt.b(obj);
                TdChip tdChip2 = TdChip.this;
                K kB = d0.b();
                a aVar = new a(this.F, null);
                this.C = tdChip2;
                this.D = 1;
                Object objG = i.g(kB, aVar, this);
                if (objG == objF) {
                    return objF;
                }
                tdChip = tdChip2;
                obj = objG;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tdChip = (TdChip) this.C;
                ResultKt.b(obj);
            }
            tdChip.circleCropBitmap = (Bitmap) obj;
            Bitmap bitmap = TdChip.this.circleCropBitmap;
            if (bitmap != null) {
                ?? r11 = TdChip.this;
                Resources resources = r11.getResources();
                Intrinsics.i(resources, "getResources(...)");
                Drawable drawableT = r11.T(new BitmapDrawable(resources, bitmap));
                float f = ((float) 0.5d) * Resources.getSystem().getDisplayMetrics().density;
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                Paint paint = shapeDrawable.getPaint();
                Context context = r11.getContext();
                Intrinsics.i(context, "getContext(...)");
                paint.setColor(S2.b.b(context, j.Y, r11.getColorModeDelegate().getColorMode()));
                shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
                shapeDrawable.getPaint().setStrokeWidth(f);
                shapeDrawable.getPaint().setAntiAlias(true);
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableT, shapeDrawable});
                int i2 = (int) f;
                layerDrawable.setLayerInset(1, i2, i2, i2, i2);
                r11.chipIcon = layerDrawable;
                r11.isChipIconVisible = r11.chipIcon != null;
                r11.setIconDrawable(false);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: TdChip.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/TdChip$g", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends AbstractC3097c {
        public g() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) throws NoWhenBranchMatchedException {
            TdChip.this.a0();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    public static final Drawable K(Context context) {
        return D2.b.getDrawable(context, l.f);
    }

    public static final Drawable L(Context context) {
        return D2.b.getDrawable(context, l.g);
    }

    public static final Drawable M(Context context) {
        return D2.b.getDrawable(context, l.h);
    }

    public static final Drawable N(Context context) {
        return D2.b.getDrawable(context, l.B);
    }

    public static final Drawable O(Context context) {
        return D2.b.getDrawable(context, l.C);
    }

    private final boolean Q() {
        return this.chipOptionType == Companion.EnumC0282b.Close;
    }

    public static /* synthetic */ void V(TdChip tdChip, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        tdChip.U(str, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void Y(TdChip tdChip, int i, boolean z, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 2) != 0) {
            z = true;
        }
        tdChip.W(i, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void Z(TdChip tdChip, Drawable drawable, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            z = true;
        }
        tdChip.X(drawable, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void b0(TdChip tdChip, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            z = true;
        }
        tdChip.setIconDrawable(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void e0(TdChip tdChip, String str, Integer num, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            num = null;
        }
        tdChip.d0(str, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2 f0() {
        return a2.m.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getBackgroundColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.a(context, this.type, getColorModeDelegate().getColorMode(), this.isTransparentBackground);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getBorderColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.b(context, this.type, getColorModeDelegate().getColorMode());
    }

    private final Drawable getChipIconDrawable() {
        if (P()) {
            return this.chipIcon;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Drawable getCloseDrawable() throws NoWhenBranchMatchedException {
        Drawable iconCloseButtonMedium;
        Drawable drawableMutate = null;
        if (Q()) {
            Drawable drawable = this.closeIcon;
            if (drawable != null) {
                return drawable;
            }
            int i = d.a[this.type.ordinal()];
            if (i == 2) {
                int i2 = d.d[this.size.ordinal()];
                if (i2 == 3) {
                    Drawable iconCloseButtonLarge = getIconCloseButtonLarge();
                    if (iconCloseButtonLarge != null) {
                        drawableMutate = iconCloseButtonLarge.mutate();
                    }
                } else if (i2 != 4) {
                    Drawable iconCloseButtonMedium2 = getIconCloseButtonMedium();
                    if (iconCloseButtonMedium2 != null) {
                        drawableMutate = iconCloseButtonMedium2.mutate();
                    }
                } else {
                    Drawable iconCloseButtonMedium3 = getIconCloseButtonMedium();
                    if (iconCloseButtonMedium3 != null) {
                        drawableMutate = iconCloseButtonMedium3.mutate();
                    }
                }
            } else if (i != 3) {
                int i3 = d.d[this.size.ordinal()];
                if (i3 == 1) {
                    Drawable iconCloseButtonLarge2 = getIconCloseButtonLarge();
                    if (iconCloseButtonLarge2 != null) {
                        drawableMutate = iconCloseButtonLarge2.mutate();
                    }
                } else if (i3 == 2) {
                    Drawable iconCloseButtonLarge3 = getIconCloseButtonLarge();
                    if (iconCloseButtonLarge3 != null) {
                        drawableMutate = iconCloseButtonLarge3.mutate();
                    }
                } else if (i3 == 3) {
                    Drawable iconCloseButtonMedium4 = getIconCloseButtonMedium();
                    if (iconCloseButtonMedium4 != null) {
                        drawableMutate = iconCloseButtonMedium4.mutate();
                    }
                } else {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Drawable iconCloseButtonSmall = getIconCloseButtonSmall();
                    if (iconCloseButtonSmall != null) {
                        drawableMutate = iconCloseButtonSmall.mutate();
                    }
                }
            } else {
                int i4 = d.d[this.size.ordinal()];
                if (i4 == 2) {
                    Drawable iconCloseButtonLarge4 = getIconCloseButtonLarge();
                    if (iconCloseButtonLarge4 != null) {
                        drawableMutate = iconCloseButtonLarge4.mutate();
                    }
                } else if (i4 == 3) {
                    Drawable iconCloseButtonLarge5 = getIconCloseButtonLarge();
                    if (iconCloseButtonLarge5 != null) {
                        drawableMutate = iconCloseButtonLarge5.mutate();
                    }
                } else if (i4 == 4 && (iconCloseButtonMedium = getIconCloseButtonMedium()) != null) {
                    drawableMutate = iconCloseButtonMedium.mutate();
                }
            }
        }
        this.closeIcon = drawableMutate;
        return drawableMutate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getCloseDrawableColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.c(context, getColorModeDelegate().getColorMode());
    }

    private final Drawable getFoldDrawable() {
        Drawable drawableMutate = null;
        if (S()) {
            Drawable drawable = this.foldIcon;
            if (drawable != null) {
                return drawable;
            }
            if (d.a[this.type.ordinal()] != 3) {
                throw new IllegalArgumentException("not defined type as fold icon.");
            }
            int i = d.d[this.size.ordinal()];
            if (i == 2) {
                Drawable iconFoldLarge = getIconFoldLarge();
                if (iconFoldLarge != null) {
                    drawableMutate = iconFoldLarge.mutate();
                }
            } else if (i == 3) {
                Drawable iconFoldLarge2 = getIconFoldLarge();
                if (iconFoldLarge2 != null) {
                    drawableMutate = iconFoldLarge2.mutate();
                }
            } else {
                if (i != 4) {
                    throw new IllegalArgumentException("not defined type as fold icon.");
                }
                Drawable iconFoldMedium = getIconFoldMedium();
                if (iconFoldMedium != null) {
                    drawableMutate = iconFoldMedium.mutate();
                }
            }
        }
        this.foldIcon = drawableMutate;
        return drawableMutate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getFoldDrawableColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.f(context, getColorModeDelegate().getColorMode());
    }

    private final Drawable getIconCloseButtonLarge() {
        return (Drawable) this.iconCloseButtonLarge.getValue();
    }

    private final Drawable getIconCloseButtonMedium() {
        return (Drawable) this.iconCloseButtonMedium.getValue();
    }

    private final Drawable getIconCloseButtonSmall() {
        return (Drawable) this.iconCloseButtonSmall.getValue();
    }

    private final Drawable getIconFoldLarge() {
        return (Drawable) this.iconFoldLarge.getValue();
    }

    private final Drawable getIconFoldMedium() {
        return (Drawable) this.iconFoldMedium.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getRippleColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.i(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getTextColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.l(context, this.type, getColorModeDelegate().getColorMode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getThemeBackgroundColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.m(context, this.type, new Function0() { // from class: qr.m
            public final Object invoke() {
                return TdChip.o(this.C);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getThemeBorderColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.n(context, this.type, new Function0() { // from class: qr.n
            public final Object invoke() {
                return TdChip.p(this.C);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getThemeChipDrawableColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.p(context, this.type, new Function0() { // from class: qr.j
            public final Object invoke() {
                return TdChip.q(this.C);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getThemeCloseDrawableColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.o(context, new Function0() { // from class: qr.p
            public final Object invoke() {
                return TdChip.r(this.C);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getThemeFoldDrawableColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.q(context, new Function0() { // from class: qr.l
            public final Object invoke() {
                return TdChip.s(this.C);
            }
        });
    }

    private final a2 getThemeManager() {
        return (a2) this.themeManager.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getThemeRippleColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.r(context, this.type, getThemeManager());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getThemeTextColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.s(context, this.type, new Function0() { // from class: qr.o
            public final Object invoke() {
                return TdChip.t(this.C);
            }
        });
    }

    public static final a2 o(TdChip tdChip) {
        return tdChip.getThemeManager();
    }

    public static final a2 p(TdChip tdChip) {
        return tdChip.getThemeManager();
    }

    public static final a2 q(TdChip tdChip) {
        return tdChip.getThemeManager();
    }

    public static final a2 r(TdChip tdChip) {
        return tdChip.getThemeManager();
    }

    public static final a2 s(TdChip tdChip) {
        return tdChip.getThemeManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setCloseIconPressed(boolean pressed) {
        if (this.closeIconPressed != pressed) {
            this.closeIconPressed = pressed;
            refreshDrawableState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setIconDrawable(boolean applyChipIconTint) throws NoWhenBranchMatchedException {
        Drawable foldDrawable;
        Drawable chipIconDrawable = getChipIconDrawable();
        int i = this.chipIconSizeForIconOnlyStyle;
        if (i > 0) {
            if (chipIconDrawable != null) {
                chipIconDrawable.setBounds(0, 0, i, i);
            }
        } else if (chipIconDrawable != null) {
            chipIconDrawable.setBounds(0, 0, chipIconDrawable.getIntrinsicWidth(), chipIconDrawable.getIntrinsicHeight());
        }
        if (Q()) {
            foldDrawable = getCloseDrawable();
        } else {
            foldDrawable = S() ? getFoldDrawable() : null;
            if (foldDrawable != null) {
                foldDrawable.setBounds(0, 0, foldDrawable.getIntrinsicWidth(), foldDrawable.getIntrinsicHeight());
            } else {
                foldDrawable = null;
            }
        }
        setCompoundDrawablesRelative(chipIconDrawable, (Drawable) null, foldDrawable, (Drawable) null);
        if (applyChipIconTint) {
            j0();
        }
        s0();
        CharSequence text = getText();
        Intrinsics.i(text, "getText(...)");
        if (text.length() == 0 && chipIconDrawable != null) {
            setMinimumWidth(0);
            setMinWidth(0);
        }
        i0();
    }

    public static final a2 t(TdChip tdChip) {
        return tdChip.getThemeManager();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void u(TdChip tdChip, CompoundButton compoundButton, boolean z) throws NoWhenBranchMatchedException {
        Intrinsics.j(compoundButton, "<unused var>");
        Function2<? super CompoundButton, ? super Boolean, Unit> function2 = tdChip.onCheckedChangeListener;
        if (function2 != null) {
            function2.invoke(tdChip, Boolean.valueOf(z));
        }
        int i = d.a[tdChip.type.ordinal()];
        boolean z2 = true;
        if (i == 1 || i == 2) {
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        tdChip.r0();
        if (!z && !tdChip.isChipItemHeld) {
            z2 = false;
        }
        tdChip.t0(z2);
    }

    public final void D() {
        E();
        F();
        G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E() {
        Drawable drawableMutate;
        Drawable background = getBackground();
        LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
        if (layerDrawable != null) {
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(m.E0);
            RippleDrawable rippleDrawable = drawableFindDrawableByLayerId instanceof RippleDrawable ? (RippleDrawable) drawableFindDrawableByLayerId : null;
            if (rippleDrawable != null) {
                Drawable drawableFindDrawableByLayerId2 = rippleDrawable.findDrawableByLayerId(m.G0);
                if (drawableFindDrawableByLayerId2 != null && (drawableMutate = drawableFindDrawableByLayerId2.mutate()) != null) {
                    drawableMutate.setTintList(getThemeBackgroundColorStateList());
                }
                rippleDrawable.setColor(getThemeRippleColorStateList());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        Drawable drawableFindDrawableByLayerId;
        Drawable drawableMutate;
        Drawable background = getBackground();
        LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
        if (layerDrawable == null || (drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(m.g)) == null || (drawableMutate = drawableFindDrawableByLayerId.mutate()) == null) {
            return;
        }
        GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
        if (gradientDrawable != null) {
            gradientDrawable.setStroke((int) (1 * Resources.getSystem().getDisplayMetrics().density), getThemeBorderColorStateList());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G() {
        setTextColor(getThemeTextColorStateList());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void H() throws NoWhenBranchMatchedException {
        setCustomBackgroundColorStateList(null);
        setCustomBorderColorStateList(null);
        setCustomTextColorStateList(null);
        setCustomChipIconColorStateList(null);
        this.customCloseIconColor = 0;
        setCustomCloseIconColorStateList(null);
        this.customFoldIconColor = 0;
        setCustomFoldIconColorStateList(null);
    }

    public final void I(Bitmap bitmap) {
        A0 a0;
        A0 a02 = this.circleCropJob;
        if (a02 != null && a02.isActive() && (a0 = this.circleCropJob) != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
        }
        this.circleCropJob = i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new f(bitmap, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ColorStateList J(TypedArray typedArray, int index) {
        int resourceId = typedArray.getResourceId(index, 0);
        if (resourceId == 0) {
            return typedArray.getColorStateList(index);
        }
        a2 themeManager = getThemeManager();
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return a2.F(themeManager, context, resourceId, 0, (i.a) null, 12, (Object) null);
    }

    public final boolean P() {
        return this.chipIcon != null;
    }

    public boolean R(Context context, a2 themeManager) {
        Intrinsics.j(context, "context");
        Intrinsics.j(themeManager, "themeManager");
        return this.isCustomThemeEnabled && a.C0284a.a(this, context, themeManager);
    }

    public final boolean S() {
        return this.chipOptionType == Companion.EnumC0282b.Fold;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final Drawable T(Drawable drawable) throws NoWhenBranchMatchedException {
        int i;
        int i2 = d.d[this.size.ordinal()];
        if (i2 == 1) {
            i = l.N;
        } else if (i2 == 2) {
            i = l.K;
        } else if (i2 == 3) {
            i = l.L;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = l.M;
        }
        Drawable drawable2 = D2.b.getDrawable(getContext(), i);
        Drawable drawableMutate = drawable2 != null ? drawable2.mutate() : null;
        LayerDrawable layerDrawable = drawableMutate instanceof LayerDrawable ? (LayerDrawable) drawableMutate : null;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(m.q0, drawable);
        }
        return layerDrawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U(String text, int count) {
        Intrinsics.j(text, "text");
        if (count >= 0) {
            int i = this.badgeMaxCount;
            if (i <= 0 || count <= i) {
                text = String.valueOf(count);
            } else {
                text = i + "+";
            }
        }
        this.badgeText = text;
        AbstractC3063b abstractC3063b = this.badgeDrawable;
        if (abstractC3063b != null) {
            abstractC3063b.c(text);
        }
        requestLayout();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void W(int drawableId, boolean updateChipDrawableTint) throws NoWhenBranchMatchedException {
        Drawable drawable = D2.b.getDrawable(getContext(), drawableId);
        X(drawable != null ? drawable.mutate() : null, updateChipDrawableTint);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void X(Drawable drawable, boolean updateChipDrawableTint) throws NoWhenBranchMatchedException {
        if (drawable == null) {
            this.chipIcon = drawable;
            this.isChipIconVisible = drawable != null;
            setChipIconShape(Companion.a.None);
            setIconDrawable(updateChipDrawableTint);
            return;
        }
        if (d.c[this.chipIconShape.ordinal()] == 1) {
            I(H2.b.b(drawable, 0, 0, Bitmap.Config.ARGB_8888, 3, (Object) null));
            return;
        }
        if (this.chipIconShape == Companion.a.None) {
            setChipIconShape(drawable.getIntrinsicWidth() == drawable.getIntrinsicHeight() ? Companion.a.Square : Companion.a.Rectangle);
        }
        this.chipIcon = drawable;
        this.isChipIconVisible = true;
        setIconDrawable(updateChipDrawableTint);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a0() throws NoWhenBranchMatchedException {
        if (!isInEditMode() && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            if (R(context, getThemeManager())) {
                D();
            }
        }
        g0();
        h0();
        u0();
        j0();
        s0();
        t0(isChecked() || this.isChipItemHeld);
    }

    public void c0(ColorMode colorMode, ColorMode colorMode2, boolean z) {
        a.C0284a.b(this, colorMode, colorMode2, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0(java.lang.String r18, java.lang.Integer r19) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.d0(java.lang.String, java.lang.Integer):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g0() {
        /*
            r5 = this;
            android.content.res.ColorStateList r0 = r5.backgroundTintColorOnBlur
            java.lang.String r1 = "getContext(...)"
            if (r0 != 0) goto L2e
            android.content.res.ColorStateList r0 = r5.customBackgroundColorStateList
            if (r0 != 0) goto L2e
            qr.c r0 = r5.getCustomThemeDelegate()
            boolean r0 = r0.getIsCustomThemeAllowed()
            if (r0 == 0) goto L2a
            android.content.Context r0 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            IZ.a2 r2 = r5.getThemeManager()
            boolean r0 = r5.R(r0, r2)
            if (r0 == 0) goto L2a
            android.content.res.ColorStateList r0 = r5.getThemeBackgroundColorStateList()
            goto L2e
        L2a:
            android.content.res.ColorStateList r0 = r5.getBackgroundColorStateList()
        L2e:
            android.graphics.drawable.Drawable r2 = r5.getBackground()
            boolean r3 = r2 instanceof android.graphics.drawable.LayerDrawable
            r4 = 0
            if (r3 == 0) goto L3a
            android.graphics.drawable.LayerDrawable r2 = (android.graphics.drawable.LayerDrawable) r2
            goto L3b
        L3a:
            r2 = r4
        L3b:
            if (r2 == 0) goto L8a
            int r3 = S2.m.E0
            android.graphics.drawable.Drawable r2 = r2.findDrawableByLayerId(r3)
            boolean r3 = r2 instanceof android.graphics.drawable.RippleDrawable
            if (r3 == 0) goto L4a
            r4 = r2
            android.graphics.drawable.RippleDrawable r4 = (android.graphics.drawable.RippleDrawable) r4
        L4a:
            if (r4 == 0) goto L8a
            android.content.res.ColorStateList r2 = r5.rippleColorOnBlur
            if (r2 != 0) goto L76
            qr.c r2 = r5.getCustomThemeDelegate()
            boolean r2 = r2.getIsCustomThemeAllowed()
            if (r2 == 0) goto L71
            android.content.Context r2 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.i(r2, r1)
            IZ.a2 r1 = r5.getThemeManager()
            boolean r1 = r5.R(r2, r1)
            if (r1 == 0) goto L71
            android.content.res.ColorStateList r5 = r5.getThemeRippleColorStateList()
        L6f:
            r2 = r5
            goto L76
        L71:
            android.content.res.ColorStateList r5 = r5.getRippleColorStateList()
            goto L6f
        L76:
            r4.setColor(r2)
            int r5 = S2.m.G0
            android.graphics.drawable.Drawable r5 = r4.findDrawableByLayerId(r5)
            if (r5 == 0) goto L8a
            android.graphics.drawable.Drawable r5 = r5.mutate()
            if (r5 == 0) goto L8a
            r5.setTintList(r0)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.g0():void");
    }

    public final ColorStateList getBackgroundTintColorOnBlur() {
        return this.backgroundTintColorOnBlur;
    }

    public final int getBadgeDrawableSpace() {
        if (this.badgeDrawable == null || this.badgeText.length() <= 0) {
            return 0;
        }
        AbstractC3063b abstractC3063b = this.badgeDrawable;
        return (abstractC3063b != null ? abstractC3063b.getIntrinsicWidth() : 0) + ((int) this.badgePaddingStart);
    }

    public final ColorStateList getBorderColorOnBlur() {
        return this.borderColorOnBlur;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ColorStateList getChipDrawableColorStateList() {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        return bVar.e(context, this.type, getColorModeDelegate().getColorMode());
    }

    public final Companion.a getChipIconShape() {
        return this.chipIconShape;
    }

    public final ColorStateList getChipIconTintColorOnBlur() {
        return this.chipIconTintColorOnBlur;
    }

    public final Companion.EnumC0282b getChipOptionType() {
        return this.chipOptionType;
    }

    public final int getChipPaddingStart() {
        return this.chipPaddingStart;
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return this.colorModeDelegate;
    }

    public final ColorStateList getCustomBackgroundColorStateList() {
        return this.customBackgroundColorStateList;
    }

    public final ColorStateList getCustomBorderColorStateList() {
        return this.customBorderColorStateList;
    }

    public final ColorStateList getCustomChipIconColorStateList() {
        return this.customChipIconColorStateList;
    }

    public final int getCustomCloseIconColor() {
        return this.customCloseIconColor;
    }

    public final ColorStateList getCustomCloseIconColorStateList() {
        return this.customCloseIconColorStateList;
    }

    public final int getCustomFoldIconColor() {
        return this.customFoldIconColor;
    }

    public final ColorStateList getCustomFoldIconColorStateList() {
        return this.customFoldIconColorStateList;
    }

    public final ColorStateList getCustomTextColorStateList() {
        return this.customTextColorStateList;
    }

    public AbstractC3097c getCustomThemeDelegate() {
        return this.customThemeDelegate;
    }

    public final int getMaxNumber() {
        return this.maxNumber;
    }

    public final Function2<CompoundButton, Boolean, Unit> getOnCheckedChangeListener() {
        return this.onCheckedChangeListener;
    }

    public final ColorStateList getRippleColorOnBlur() {
        return this.rippleColorOnBlur;
    }

    public C3035a getTdDebugOverlayDelegator() {
        return this.tdDebugOverlayDelegator;
    }

    public final ColorStateList getTextColorOnBlur() {
        return this.textColorOnBlur;
    }

    public final Companion.f getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h0() {
        /*
            r3 = this;
            android.content.res.ColorStateList r0 = r3.borderColorOnBlur
            if (r0 != 0) goto L2e
            android.content.res.ColorStateList r0 = r3.customBorderColorStateList
            if (r0 != 0) goto L2e
            qr.c r0 = r3.getCustomThemeDelegate()
            boolean r0 = r0.getIsCustomThemeAllowed()
            if (r0 == 0) goto L2a
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            IZ.a2 r1 = r3.getThemeManager()
            boolean r0 = r3.R(r0, r1)
            if (r0 == 0) goto L2a
            android.content.res.ColorStateList r0 = r3.getThemeBorderColorStateList()
            goto L2e
        L2a:
            android.content.res.ColorStateList r0 = r3.getBorderColorStateList()
        L2e:
            android.graphics.drawable.Drawable r3 = r3.getBackground()
            boolean r1 = r3 instanceof android.graphics.drawable.LayerDrawable
            r2 = 0
            if (r1 == 0) goto L3a
            android.graphics.drawable.LayerDrawable r3 = (android.graphics.drawable.LayerDrawable) r3
            goto L3b
        L3a:
            r3 = r2
        L3b:
            if (r3 == 0) goto L65
            int r1 = S2.m.g
            android.graphics.drawable.Drawable r3 = r3.findDrawableByLayerId(r1)
            if (r3 == 0) goto L65
            android.graphics.drawable.Drawable r3 = r3.mutate()
            if (r3 == 0) goto L65
            boolean r1 = r3 instanceof android.graphics.drawable.GradientDrawable
            if (r1 == 0) goto L52
            r2 = r3
            android.graphics.drawable.GradientDrawable r2 = (android.graphics.drawable.GradientDrawable) r2
        L52:
            if (r2 == 0) goto L65
            r3 = 1
            float r3 = (float) r3
            android.content.res.Resources r1 = android.content.res.Resources.getSystem()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            float r3 = r3 * r1
            int r3 = (int) r3
            r2.setStroke(r3, r0)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.h0():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i0() {
        /*
            r5 = this;
            int r0 = r5.chipDrawablePadding
            r1 = -1
            if (r0 <= r1) goto L6
            goto L57
        L6:
            boolean r0 = r5.P()
            if (r0 == 0) goto L1b
            boolean r0 = r5.Q()
            if (r0 != 0) goto L18
            boolean r0 = r5.S()
            if (r0 == 0) goto L1b
        L18:
            com.kakao.talk.core.ui.widget.TdChip$c r0 = com.kakao.talk.core.ui.widget.TdChip.c.Both
            goto L36
        L1b:
            boolean r0 = r5.P()
            if (r0 == 0) goto L24
            com.kakao.talk.core.ui.widget.TdChip$c r0 = com.kakao.talk.core.ui.widget.TdChip.c.Start
            goto L36
        L24:
            boolean r0 = r5.Q()
            if (r0 != 0) goto L34
            boolean r0 = r5.S()
            if (r0 == 0) goto L31
            goto L34
        L31:
            com.kakao.talk.core.ui.widget.TdChip$c r0 = com.kakao.talk.core.ui.widget.TdChip.c.Start
            goto L36
        L34:
            com.kakao.talk.core.ui.widget.TdChip$c r0 = com.kakao.talk.core.ui.widget.TdChip.c.End
        L36:
            com.kakao.talk.core.ui.widget.TdChip$c r1 = com.kakao.talk.core.ui.widget.TdChip.c.Both
            if (r0 == r1) goto L4b
            java.lang.CharSequence r1 = r5.getText()
            java.lang.String r2 = "getText(...)"
            kotlin.jvm.internal.Intrinsics.i(r1, r2)
            int r1 = r1.length()
            if (r1 != 0) goto L4b
            r0 = 0
            goto L57
        L4b:
            Cr.b r1 = Cr.b.a
            com.kakao.talk.core.ui.widget.TdChip$b$f r2 = r5.type
            com.kakao.talk.core.ui.widget.TdChip$b$e r3 = r5.size
            com.kakao.talk.core.ui.widget.TdChip$b$a r4 = r5.chipIconShape
            int r0 = r1.t(r2, r3, r4, r0)
        L57:
            r5.setCompoundDrawablePadding(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.i0():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j0() {
        /*
            r2 = this;
            boolean r0 = r2.P()
            if (r0 == 0) goto L44
            boolean r0 = r2.isAllowChipIconTint
            if (r0 == 0) goto L44
            android.content.res.ColorStateList r0 = r2.chipIconTintColorOnBlur
            if (r0 == 0) goto Lf
            goto L3a
        Lf:
            android.content.res.ColorStateList r0 = r2.customChipIconColorStateList
            if (r0 == 0) goto L14
            goto L3a
        L14:
            qr.c r0 = r2.getCustomThemeDelegate()
            boolean r0 = r0.getIsCustomThemeAllowed()
            if (r0 == 0) goto L36
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            IZ.a2 r1 = r2.getThemeManager()
            boolean r0 = r2.R(r0, r1)
            if (r0 == 0) goto L36
            android.content.res.ColorStateList r0 = r2.getThemeChipDrawableColorStateList()
            goto L3a
        L36:
            android.content.res.ColorStateList r0 = r2.getChipDrawableColorStateList()
        L3a:
            android.graphics.drawable.Drawable r2 = r2.getChipIconDrawable()
            if (r2 == 0) goto L4e
            H2.a.o(r2, r0)
            return
        L44:
            android.graphics.drawable.Drawable r2 = r2.getChipIconDrawable()
            if (r2 == 0) goto L4e
            r0 = 0
            H2.a.o(r2, r0)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.j0():void");
    }

    public final void k0(ColorStateList colorStateList) {
        Drawable chipIconDrawable;
        Intrinsics.j(colorStateList, "colorStateList");
        if (!P() || (chipIconDrawable = getChipIconDrawable()) == null) {
            return;
        }
        H2.a.o(chipIconDrawable, colorStateList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() throws NoWhenBranchMatchedException {
        int iU = this.chipPaddingStart;
        if (iU <= -1) {
            iU = Cr.b.a.u(this.type, this.size, this.shape, this.chipIconShape, this.originPaddingStart);
        }
        setPaddingRelative(iU, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
    }

    public final void m0(Companion.c clickAction) {
        Intrinsics.j(clickAction, "clickAction");
        this.clickAction = clickAction;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n0() throws kotlin.NoWhenBranchMatchedException {
        /*
            r11 = this;
            boolean r0 = r11.Q()
            if (r0 == 0) goto Lad
            android.graphics.drawable.Drawable r0 = r11.getCloseDrawable()
            if (r0 == 0) goto Lad
            com.kakao.talk.core.ui.widget.TdChip$b$f r1 = r11.type
            int[] r2 = com.kakao.talk.core.ui.widget.TdChip.d.a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto Lad
            r2 = 2
            java.lang.String r3 = "getContext(...)"
            if (r1 == r2) goto L55
            r2 = 3
            if (r1 != r2) goto L4f
            android.content.res.ColorStateList r1 = r11.customCloseIconColorStateList
            if (r1 != 0) goto L4b
            qr.c r1 = r11.getCustomThemeDelegate()
            boolean r1 = r1.getIsCustomThemeAllowed()
            if (r1 == 0) goto L46
            android.content.Context r1 = r11.getContext()
            kotlin.jvm.internal.Intrinsics.i(r1, r3)
            IZ.a2 r2 = r11.getThemeManager()
            boolean r1 = r11.R(r1, r2)
            if (r1 == 0) goto L46
            android.content.res.ColorStateList r11 = r11.getThemeCloseDrawableColorStateList()
        L44:
            r1 = r11
            goto L4b
        L46:
            android.content.res.ColorStateList r11 = r11.getCloseDrawableColorStateList()
            goto L44
        L4b:
            H2.a.o(r0, r1)
            return
        L4f:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L55:
            int r1 = r11.customCloseIconColor
            if (r1 == 0) goto L5d
            H2.a.n(r0, r1)
            return
        L5d:
            qr.c r1 = r11.getCustomThemeDelegate()
            boolean r1 = r1.getIsCustomThemeAllowed()
            if (r1 == 0) goto L95
            android.content.Context r1 = r11.getContext()
            kotlin.jvm.internal.Intrinsics.i(r1, r3)
            IZ.a2 r2 = r11.getThemeManager()
            boolean r1 = r11.R(r1, r2)
            if (r1 == 0) goto L95
            IZ.a2 r4 = r11.getThemeManager()
            android.content.Context r5 = r11.getContext()
            kotlin.jvm.internal.Intrinsics.i(r5, r3)
            int r6 = m00.b.l
            r9 = 12
            r10 = 0
            r7 = 0
            r8 = 0
            int r11 = IZ.a2.B(r4, r5, r6, r7, r8, r9, r10)
            r1 = 70
            int r11 = c50.b.b(r11, r1)
            goto Laa
        L95:
            android.content.Context r1 = r11.getContext()
            kotlin.jvm.internal.Intrinsics.i(r1, r3)
            int r2 = S2.j.f0
            qr.b r11 = r11.getColorModeDelegate()
            com.kakao.talk.core.ui.widget.ColorMode r11 = r11.getColorMode()
            int r11 = S2.b.b(r1, r2, r11)
        Laa:
            H2.a.n(r0, r11)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.n0():void");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o0() throws NoWhenBranchMatchedException {
        Cr.b bVar = Cr.b.a;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        Map<String, ColorStateList> mapD = bVar.d(context, this.type);
        this.backgroundTintColorOnBlur = mapD.get("backgroundColor");
        this.textColorOnBlur = mapD.get("textColor");
        this.borderColorOnBlur = mapD.get("borderColor");
        this.rippleColorOnBlur = mapD.get("rippleColor");
        if (this.chipIconSizeForIconOnlyStyle > 0) {
            this.chipIconTintColorOnBlur = mapD.get("chipIconTintColor");
        }
        setShadowLayer(4.0f, 0.0f, 0.0f, 855638016);
        t0(isChecked() || this.isChipItemHeld);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] onCreateDrawableState(int extraSpace) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(extraSpace + 1);
        View.mergeDrawableStates(iArrOnCreateDrawableState, this.isChipItemHeld ? new int[]{S2.i.a} : new int[]{-S2.i.a});
        Intrinsics.g(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        A0 a0 = this.circleCropJob;
        if (a0 != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
        }
        Bitmap bitmap = this.circleCropBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        super/*android.view.View*/.onDraw(canvas);
        int iSave = canvas.save();
        try {
            AbstractC3063b abstractC3063b = this.badgeDrawable;
            if (abstractC3063b != null) {
                canvas.translate((getMeasuredWidth() - getPaddingEnd()) - abstractC3063b.getIntrinsicWidth(), (getMeasuredHeight() - abstractC3063b.getIntrinsicHeight()) / 2.0f);
                abstractC3063b.draw(canvas);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super/*android.view.View*/.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.badgeDrawable != null && this.badgeText.length() > 0) {
            int measuredWidth = getMeasuredWidth();
            AbstractC3063b abstractC3063b = this.badgeDrawable;
            setMeasuredDimension(measuredWidth + (abstractC3063b != null ? abstractC3063b.getIntrinsicWidth() : 0) + ((int) this.badgePaddingStart), getMeasuredHeight());
        }
        if (this.requestMatchParentHeight) {
            CharSequence text = getText();
            Object parent = getParent();
            Intrinsics.h(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).getMeasuredHeight();
            getMeasuredHeight();
            Objects.toString(text);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        Drawable drawableFindDrawableByLayerId;
        Drawable drawableMutate;
        Drawable drawableFindDrawableByLayerId2;
        Drawable drawableFindDrawableByLayerId3;
        super/*android.view.View*/.onSizeChanged(w, h, oldw, oldh);
        if (this.shape == Companion.d.Ellipse) {
            Drawable background = getBackground();
            LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
            Drawable drawableFindDrawableByLayerId4 = layerDrawable != null ? layerDrawable.findDrawableByLayerId(m.E0) : null;
            boolean z = drawableFindDrawableByLayerId4 instanceof RippleDrawable;
            RippleDrawable rippleDrawable = z ? (RippleDrawable) drawableFindDrawableByLayerId4 : null;
            if (rippleDrawable != null && (drawableFindDrawableByLayerId3 = rippleDrawable.findDrawableByLayerId(R.id.mask)) != null) {
                GradientDrawable gradientDrawable = drawableFindDrawableByLayerId3 instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId3 : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadius(h / 2);
                }
            }
            RippleDrawable rippleDrawable2 = z ? (RippleDrawable) drawableFindDrawableByLayerId4 : null;
            if (rippleDrawable2 != null && (drawableFindDrawableByLayerId2 = rippleDrawable2.findDrawableByLayerId(m.G0)) != null) {
                GradientDrawable gradientDrawable2 = drawableFindDrawableByLayerId2 instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId2 : null;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setCornerRadius(h / 2);
                }
            }
            Drawable background2 = getBackground();
            LayerDrawable layerDrawable2 = background2 instanceof LayerDrawable ? (LayerDrawable) background2 : null;
            if (layerDrawable2 == null || (drawableFindDrawableByLayerId = layerDrawable2.findDrawableByLayerId(m.g)) == null || (drawableMutate = drawableFindDrawableByLayerId.mutate()) == null) {
                return;
            }
            GradientDrawable gradientDrawable3 = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable3 != null) {
                gradientDrawable3.setCornerRadius(h / 2);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent event) throws NoWhenBranchMatchedException {
        boolean z;
        Rect bounds;
        if (event == null) {
            return false;
        }
        if (isChecked() && this.clickAction == Companion.c.Click) {
            return true;
        }
        Drawable closeDrawable = getCloseDrawable();
        boolean z2 = Q() && this.onCloseIconListener != null && event.getRawX() >= ((float) getRight()) - ((((float) ((closeDrawable == null || (bounds = closeDrawable.getBounds()) == null) ? 0 : bounds.width())) + (((float) 4) * Resources.getSystem().getDisplayMetrics().density)) + ((float) getPaddingEnd()));
        int action = event.getAction();
        if (action == 0) {
            if (z2) {
                setCloseIconPressed(true);
                z = true;
            }
            z = false;
        } else if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    setCloseIconPressed(false);
                }
            } else if (this.closeIconPressed) {
                if (!z2) {
                    setCloseIconPressed(false);
                }
                z = true;
            }
            z = false;
        } else {
            if (this.closeIconPressed) {
                Function0<Unit> function0 = this.onCloseIconListener;
                if (function0 != null) {
                    function0.invoke();
                }
                z = true;
            } else {
                z = false;
            }
            setCloseIconPressed(false);
        }
        return z || super/*android.view.View*/.onTouchEvent(event);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p0() throws NoWhenBranchMatchedException {
        this.backgroundTintColorOnBlur = null;
        this.textColorOnBlur = null;
        this.borderColorOnBlur = null;
        this.rippleColorOnBlur = null;
        this.chipIconTintColorOnBlur = null;
        setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        t0(isChecked() || this.isChipItemHeld);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q0() {
        /*
            r2 = this;
            boolean r0 = r2.S()
            if (r0 == 0) goto L39
            android.content.res.ColorStateList r0 = r2.customFoldIconColorStateList
            if (r0 != 0) goto L30
            qr.c r0 = r2.getCustomThemeDelegate()
            boolean r0 = r0.getIsCustomThemeAllowed()
            if (r0 == 0) goto L2c
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            IZ.a2 r1 = r2.getThemeManager()
            boolean r0 = r2.R(r0, r1)
            if (r0 == 0) goto L2c
            android.content.res.ColorStateList r0 = r2.getThemeFoldDrawableColorStateList()
            goto L30
        L2c:
            android.content.res.ColorStateList r0 = r2.getFoldDrawableColorStateList()
        L30:
            android.graphics.drawable.Drawable r2 = r2.getFoldDrawable()
            if (r2 == 0) goto L39
            H2.a.o(r2, r0)
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.q0():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0() {
        setCompoundDrawablesRelativeWithIntrinsicBounds(getChipIconDrawable(), null, Q() ? getCloseDrawable() : S() ? getFoldDrawable() : null, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void s0() throws NoWhenBranchMatchedException {
        int i = d.b[this.chipOptionType.ordinal()];
        if (i == 1) {
            n0();
        } else {
            if (i != 2) {
                return;
            }
            q0();
        }
    }

    public final void setAllowChipIconTint(boolean z) {
        this.isAllowChipIconTint = z;
        j0();
    }

    public final void setBackgroundTintColorOnBlur(ColorStateList colorStateList) {
        this.backgroundTintColorOnBlur = colorStateList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setBlurEnable(boolean enable) throws NoWhenBranchMatchedException {
        if (enable) {
            o0();
            getCustomThemeDelegate().setCustomThemeAllow(false, true);
        } else {
            p0();
            getCustomThemeDelegate().setCustomThemeAllow(true, true);
        }
    }

    public final void setBorderColorOnBlur(ColorStateList colorStateList) {
        this.borderColorOnBlur = colorStateList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setChipIcon(Bitmap bitmap) throws NoWhenBranchMatchedException {
        Intrinsics.j(bitmap, "bitmap");
        if (d.c[this.chipIconShape.ordinal()] == 1) {
            I(bitmap);
            return;
        }
        Resources resources = getResources();
        Intrinsics.i(resources, "getResources(...)");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
        if (this.chipIconShape == Companion.a.None) {
            setChipIconShape(bitmapDrawable.getIntrinsicWidth() == bitmapDrawable.getIntrinsicHeight() ? Companion.a.Square : Companion.a.Rectangle);
        }
        this.chipIcon = bitmapDrawable;
        this.isChipIconVisible = true;
        setIconDrawable(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setChipIconShape(Companion.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.j(aVar, "value");
        this.chipIconShape = aVar;
        l0();
    }

    public final void setChipIconTintColorOnBlur(ColorStateList colorStateList) {
        this.chipIconTintColorOnBlur = colorStateList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setChipPaddingStart(int i) throws NoWhenBranchMatchedException {
        this.chipPaddingStart = i;
        l0();
    }

    public final void setCustomBackgroundColorStateList(ColorStateList colorStateList) {
        if (this.type == Companion.f.Curation) {
            this.customBackgroundColorStateList = colorStateList;
            g0();
        }
    }

    public final void setCustomBorderColorStateList(ColorStateList colorStateList) {
        if (this.type == Companion.f.Curation) {
            this.customBorderColorStateList = colorStateList;
            h0();
        }
    }

    public final void setCustomChipIconColorStateList(ColorStateList colorStateList) {
        this.customChipIconColorStateList = colorStateList;
        j0();
    }

    public final void setCustomCloseIconColor(int i) {
        this.customCloseIconColor = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setCustomCloseIconColorStateList(ColorStateList colorStateList) throws NoWhenBranchMatchedException {
        this.customCloseIconColorStateList = colorStateList;
        n0();
    }

    public final void setCustomFoldIconColor(int i) {
        this.customFoldIconColor = i;
    }

    public final void setCustomFoldIconColorStateList(ColorStateList colorStateList) {
        this.customFoldIconColorStateList = colorStateList;
        q0();
    }

    public final void setCustomTextColorStateList(ColorStateList colorStateList) {
        if (this.type == Companion.f.Curation) {
            this.customTextColorStateList = colorStateList;
            u0();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setCustomThemeEnabled(boolean z) throws NoWhenBranchMatchedException {
        this.isCustomThemeEnabled = z;
        g0();
        h0();
        u0();
        j0();
        n0();
        q0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setMaxNumber(int i) throws NoWhenBranchMatchedException {
        this.maxNumber = kotlin.ranges.b.m(i, 999);
        if (this.numberText != null) {
            t0(isChecked() || this.isChipItemHeld);
        }
    }

    public final void setOnCheckedChangeListener(Function2<? super CompoundButton, ? super Boolean, Unit> function2) {
        this.onCheckedChangeListener = function2;
    }

    public final void setOnCloseIconListener(Function0<Unit> callback) {
        Intrinsics.j(callback, "callback");
        this.onCloseIconListener = callback;
    }

    public final void setRequestChipFocus(boolean holdState) {
        this.isChipItemHeld = holdState;
        r0();
        q0();
        g0();
        h0();
    }

    public final void setRippleColorOnBlur(ColorStateList colorStateList) {
        this.rippleColorOnBlur = colorStateList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence text, TextView.BufferType type) {
        super/*android.widget.TextView*/.setText(text, type);
        i0();
    }

    public final void setTextColorOnBlur(ColorStateList colorStateList) {
        this.textColorOnBlur = colorStateList;
    }

    public final void setTransparentBackground(boolean isTransparentBackground) {
        this.isTransparentBackground = isTransparentBackground;
        g0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t0(boolean r15) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.t0(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0() {
        /*
            r2 = this;
            android.content.res.ColorStateList r0 = r2.textColorOnBlur
            if (r0 != 0) goto L2e
            android.content.res.ColorStateList r0 = r2.customTextColorStateList
            if (r0 != 0) goto L2e
            qr.c r0 = r2.getCustomThemeDelegate()
            boolean r0 = r0.getIsCustomThemeAllowed()
            if (r0 == 0) goto L2a
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            IZ.a2 r1 = r2.getThemeManager()
            boolean r0 = r2.R(r0, r1)
            if (r0 == 0) goto L2a
            android.content.res.ColorStateList r0 = r2.getThemeTextColorStateList()
            goto L2e
        L2a:
            android.content.res.ColorStateList r0 = r2.getTextColorStateList()
        L2e:
            r2.setTextColor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdChip.u0():void");
    }

    public /* synthetic */ TdChip(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TdChip(final Context context, AttributeSet attributeSet, int i, int i2) throws NoWhenBranchMatchedException {
        super(new z.d(context, i2), attributeSet, i);
        Intrinsics.j(context, "context");
        this.colorModeDelegate = new e();
        this.customThemeDelegate = new g();
        this.tdDebugOverlayDelegator = new C3035a(null, 1, null);
        this.clickAction = Companion.c.Click;
        this.isCustomThemeEnabled = true;
        this.themeManager = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.q
            public final Object invoke() {
                return TdChip.f0();
            }
        });
        Companion.f fVar = Companion.f.Tab;
        this.type = fVar;
        this.shape = Companion.d.Ellipse;
        this.originPaddingStart = getPaddingStart();
        this.chipOptionType = Companion.EnumC0282b.None;
        this.chipIconShape = Companion.a.Square;
        this.chipDrawablePadding = -1;
        this.isAllowChipIconTint = true;
        this.iconCloseButtonLarge = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.r
            public final Object invoke() {
                return TdChip.K(context);
            }
        });
        this.iconCloseButtonMedium = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.s
            public final Object invoke() {
                return TdChip.L(context);
            }
        });
        this.iconCloseButtonSmall = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.t
            public final Object invoke() {
                return TdChip.M(context);
            }
        });
        this.iconFoldLarge = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.u
            public final Object invoke() {
                return TdChip.N(context);
            }
        });
        this.iconFoldMedium = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.v
            public final Object invoke() {
                return TdChip.O(context);
            }
        });
        this.maxNumber = 999;
        this.badgeText = "";
        this.badgeMaxCount = -1;
        this.badgePaddingStart = 4 * Resources.getSystem().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{S2.i.b});
        ColorMode.Companion companion = ColorMode.INSTANCE;
        ColorMode colorModeA = companion.a(typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal()));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, q.v, i, i2);
        c0(colorModeA, companion.a(typedArrayObtainStyledAttributes2.getInt(q.w, colorModeA.ordinal())), false);
        getCustomThemeDelegate().setCustomThemeAllow(typedArrayObtainStyledAttributes2.getBoolean(q.x, true), false);
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, q.F, i, i2);
        this.type = Companion.f.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.e0, 0));
        Companion.e eVarA = Companion.e.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.I, 0));
        this.size = eVarA;
        if (this.type == fVar && eVarA == Companion.e.XLarge) {
            boolean z = typedArrayObtainStyledAttributes3.getBoolean(q.d0, false);
            TypedValue typedValue = new TypedValue();
            typedArrayObtainStyledAttributes3.getValue(q.M, typedValue);
            float fComplexToFloat = TypedValue.complexToFloat(typedValue.data);
            if (z) {
                this.badgeMaxCount = typedArrayObtainStyledAttributes3.getInt(q.L, -1);
                this.badgeDrawable = new AbstractC3063b.d(context, fComplexToFloat);
            } else {
                int i3 = typedArrayObtainStyledAttributes3.getInt(q.V, Integer.MIN_VALUE);
                this.numberText = i3 == Integer.MIN_VALUE ? null : Integer.valueOf(i3);
                setMaxNumber(kotlin.ranges.b.m(typedArrayObtainStyledAttributes3.getInt(q.U, 999), 999));
            }
            this.chipIconSizeForIconOnlyStyle = typedArrayObtainStyledAttributes3.getDimensionPixelSize(q.a0, 0);
        }
        this.shape = Companion.d.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.H, 0));
        setAllowChipIconTint(typedArrayObtainStyledAttributes3.getBoolean(q.J, true));
        this.isTransparentBackground = typedArrayObtainStyledAttributes3.getBoolean(q.c0, false);
        Drawable drawable = typedArrayObtainStyledAttributes3.getDrawable(q.Q);
        this.chipIcon = drawable != null ? drawable.mutate() : null;
        Drawable drawable2 = typedArrayObtainStyledAttributes3.getDrawable(q.S);
        this.chipIconPlaceHolder = drawable2 != null ? drawable2.mutate() : null;
        setChipIconShape(Companion.a.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.T, 0)));
        this.chipOptionType = Companion.EnumC0282b.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.W, 0));
        setCustomThemeEnabled(typedArrayObtainStyledAttributes3.getBoolean(q.G, true));
        this.clickAction = Companion.c.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.O, 0));
        Intrinsics.g(typedArrayObtainStyledAttributes3);
        setCustomBackgroundColorStateList(J(typedArrayObtainStyledAttributes3, q.K));
        setCustomBorderColorStateList(J(typedArrayObtainStyledAttributes3, q.N));
        setCustomTextColorStateList(J(typedArrayObtainStyledAttributes3, q.b0));
        setCustomChipIconColorStateList(J(typedArrayObtainStyledAttributes3, q.R));
        setCustomCloseIconColorStateList(J(typedArrayObtainStyledAttributes3, q.Y));
        setCustomFoldIconColorStateList(J(typedArrayObtainStyledAttributes3, q.Z));
        this.chipDrawablePadding = typedArrayObtainStyledAttributes3.getDimensionPixelSize(q.P, -1);
        setChipPaddingStart(typedArrayObtainStyledAttributes3.getDimensionPixelSize(q.X, -1));
        typedArrayObtainStyledAttributes3.recycle();
        this.isChipIconVisible = (this.chipIcon == null && this.chipIconPlaceHolder == null) ? false : true;
        if (P()) {
            Drawable drawable3 = this.chipIcon;
            X(drawable3 == null ? this.chipIconPlaceHolder : drawable3, this.isAllowChipIconTint);
        } else {
            b0(this, false, 1, null);
        }
        a0();
        setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: qr.k
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) throws NoWhenBranchMatchedException {
                TdChip.u(this.a, compoundButton, z2);
            }
        });
        if (this.numberText != null) {
            d0(getText().toString(), this.numberText);
        }
        setGravity(17);
    }
}
