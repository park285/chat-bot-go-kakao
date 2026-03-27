package ry0;

import S2.L0;
import S2.O;
import S2.i0;
import S2.m;
import S2.p;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C;
import androidx.lifecycle.U;
import androidx.lifecycle.l0;
import androidx.lifecycle.s;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n.B;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;
import ry0.C3174n;
import ty0.r;
import uy0.h;
import uy0.i;
import z.d;

/* JADX INFO: renamed from: rr.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0019\b\u0017\u0018\u0000 ï\u00012\u00020\u00012\u00020\u0002:\u0002ð\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0010\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020$2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0005¢\u0006\u0004\b.\u0010\u0004J\u0019\u00100\u001a\u00020\u00052\b\b\u0001\u0010/\u001a\u00020\nH\u0004¢\u0006\u0004\b0\u0010\rJ\u0015\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00020\n¢\u0006\u0004\b6\u0010\rJ\u0015\u00107\u001a\u00020\u00052\u0006\u00105\u001a\u000201¢\u0006\u0004\b7\u00104J\u0015\u00109\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\b9\u0010\u001bJ\u0015\u0010:\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\b:\u0010\u001bJ\u0015\u0010;\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\b;\u0010\u001bJ\u0015\u0010<\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b<\u0010\u001bJ\u0015\u0010=\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b=\u0010\u001bJ:\u0010C\u001a\u00020\u00052\b\b\u0001\u0010>\u001a\u00020\n2!\u0010B\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00050?¢\u0006\u0004\bC\u0010DJ:\u0010E\u001a\u00020\u00052\b\b\u0001\u0010>\u001a\u00020\n2!\u0010B\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00050?¢\u0006\u0004\bE\u0010DJ\u0015\u0010G\u001a\u00020\u00052\u0006\u0010F\u001a\u000201¢\u0006\u0004\bG\u00104J8\u0010H\u001a\u00020\u00052\u0006\u00102\u001a\u0002012!\u0010B\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00050?¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020\u00052\u0006\u0010J\u001a\u00020$¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u0005¢\u0006\u0004\bM\u0010\u0004J\r\u0010O\u001a\u00020N¢\u0006\u0004\bO\u0010PJ\r\u0010R\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\bT\u0010\u001bJA\u0010^\u001a\u00020]2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020V0U2\u0006\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u00020Q2\b\b\u0002\u0010Z\u001a\u00020\u00182\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010[¢\u0006\u0004\b^\u0010_J\u001d\u0010a\u001a\u00020\u00052\u0006\u0010`\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\bc\u0010\u001bJ\u0015\u0010d\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\bd\u0010\u001bJ\u001b\u0010g\u001a\u00020\u00052\f\u0010f\u001a\b\u0012\u0004\u0012\u00020$0e¢\u0006\u0004\bg\u0010hJ\u0015\u0010i\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\bi\u0010\u001bJ\u0015\u0010j\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\bj\u0010\u001bJ\u0015\u0010k\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\bk\u0010\u001bJ8\u0010l\u001a\u00020\u00052\u0006\u0010F\u001a\u0002012!\u0010B\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00050?¢\u0006\u0004\bl\u0010IJ\u0015\u0010m\u001a\u00020\u00052\u0006\u00102\u001a\u000201¢\u0006\u0004\bm\u00104J\u0015\u0010n\u001a\u00020\u00052\u0006\u00102\u001a\u000201¢\u0006\u0004\bn\u00104J\r\u0010o\u001a\u00020\u0005¢\u0006\u0004\bo\u0010\u0004J\u0015\u0010q\u001a\u00020\u00052\u0006\u0010p\u001a\u00020\n¢\u0006\u0004\bq\u0010\rJ\u001f\u0010r\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00182\b\b\u0002\u0010Z\u001a\u00020\u0018¢\u0006\u0004\br\u0010sJ\u0015\u0010t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bt\u0010\rJ\u001b\u0010u\u001a\u00020\u00052\f\u0010f\u001a\b\u0012\u0004\u0012\u00020$0e¢\u0006\u0004\bu\u0010hJ\u0015\u0010v\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\bv\u0010\u001bJ\u0015\u0010w\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bw\u0010\rJ\r\u0010x\u001a\u00020\u0005¢\u0006\u0004\bx\u0010\u0004J\u000f\u0010y\u001a\u00020\nH\u0004¢\u0006\u0004\by\u0010\u0012J\u000f\u0010z\u001a\u00020\nH\u0004¢\u0006\u0004\bz\u0010\u0012J\u0017\u0010{\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b{\u0010\rJ\u0017\u0010|\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b|\u0010\rJ\u0018\u0010\u007f\u001a\u00020\u00052\u0006\u0010~\u001a\u00020}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R0\u0010\u008c\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R0\u0010\u0092\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0005\b\u0091\u0001\u0010hR0\u0010\u0096\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u008e\u0001\u001a\u0006\b\u0094\u0001\u0010\u0090\u0001\"\u0005\b\u0095\u0001\u0010hR0\u0010\u009a\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010e8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0097\u0001\u0010\u008e\u0001\u001a\u0006\b\u0098\u0001\u0010\u0090\u0001\"\u0005\b\u0099\u0001\u0010hR0\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010e8\u0014@\u0014X\u0094\u000e¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u008e\u0001\u001a\u0006\b\u009c\u0001\u0010\u0090\u0001\"\u0005\b\u009d\u0001\u0010hR,\u0010¦\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0014@\u0014X\u0094\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R+\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\n8\u0014@\u0014X\u0094\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R+\u0010±\u0001\u001a\u0004\u0018\u00010\n8\u0014@\u0014X\u0094\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¨\u0001\u001a\u0006\b¯\u0001\u0010ª\u0001\"\u0006\b°\u0001\u0010¬\u0001R!\u0010·\u0001\u001a\u00030²\u00018TX\u0094\u0084\u0002¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R \u0010½\u0001\u001a\u00030¸\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R \u0010Ã\u0001\u001a\u00030¾\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u001f\u0010Æ\u0001\u001a\u00020\n8TX\u0094\u0084\u0002¢\u0006\u000f\n\u0006\bÄ\u0001\u0010´\u0001\u001a\u0005\bÅ\u0001\u0010\u0012R\u001e\u0010É\u0001\u001a\u00020\n8\u0014X\u0094D¢\u0006\u000f\n\u0006\bÇ\u0001\u0010 \u0001\u001a\u0005\bÈ\u0001\u0010\u0012R\u001f\u0010Ì\u0001\u001a\u00020\n8TX\u0094\u0084\u0002¢\u0006\u000f\n\u0006\bÊ\u0001\u0010´\u0001\u001a\u0005\bË\u0001\u0010\u0012R!\u0010Ñ\u0001\u001a\u00030Í\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0001\u0010´\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u0019\u0010+\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÒ\u0001\u0010¡\u0001R\u001f\u0010×\u0001\u001a\u00020\u00188\u0014X\u0094D¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001R0\u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020$0Ø\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R(\u0010á\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bà\u0001\u0010Ô\u0001\u001a\u0006\bá\u0001\u0010Ö\u0001\"\u0005\bâ\u0001\u0010\u001bR'\u0010Z\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bã\u0001\u0010Ô\u0001\u001a\u0006\bä\u0001\u0010Ö\u0001\"\u0005\bå\u0001\u0010\u001bR(\u0010ç\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bæ\u0001\u0010Ô\u0001\u001a\u0006\bç\u0001\u0010Ö\u0001\"\u0005\bè\u0001\u0010\u001bR\u0019\u0010ê\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010Ô\u0001R\u0016\u0010ì\u0001\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bë\u0001\u0010\u0012R\u0016\u0010î\u0001\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bí\u0001\u0010\u0012¨\u0006ñ\u0001"}, d2 = {"Lrr/n;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/kakao/talk/core/ui/widget/a;", "<init>", "()V", "", "a4", "attachDebugOverlay", "q5", "t5", "", "height", "u5", "(I)V", "r5", "color", "y5", "getTheme", "()I", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "isEnabled", "S4", "(Z)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/Fragment;", "fragment", "x4", "(Landroidx/fragment/app/Fragment;)V", "P3", "navigationBarColor", "b5", "", "text", "d5", "(Ljava/lang/String;)V", "count", "e5", "f5", "isVisible", "g5", "i5", "n5", "m5", "o5", "resId", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onClickListener", "h5", "(ILkotlin/jvm/functions/Function1;)V", "j5", "description", "l5", "k5", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "root", "S3", "(Landroid/view/View;)V", "Z3", "Landroidx/recyclerview/widget/RecyclerView;", "T3", "()Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/viewpager2/widget/ViewPager2;", "V3", "()Landroidx/viewpager2/widget/ViewPager2;", "c5", "", "Lrr/a;", "tabList", "tabGravity", "pager", "isTranslucentMode", "Lcom/google/android/material/tabs/TabLayout$d;", "onTabSelectedListener", "Lcom/google/android/material/tabs/TabLayout;", "s4", "(Ljava/util/List;ILandroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/TabLayout$d;)Lcom/google/android/material/tabs/TabLayout;", "position", "z5", "(IZ)V", "U4", "L4", "Lkotlin/Function0;", "viewSupplier", "U3", "(Lkotlin/jvm/functions/Function0;)V", "M4", "R4", "O4", "P4", "Q4", "N4", "b4", "rule", "X3", "Z4", "(ZZ)V", "Y4", "Q3", "H4", "K4", "J4", "r4", "m4", "x5", "w5", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lnr/g;", "C", "Lnr/g;", "binding", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "D", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "e4", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "I4", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "bottomSheetBehavior", "E", "Lkotlin/jvm/functions/Function0;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "setOnDismissListener", "onDismissListener", "F", "p4", "V4", "onBottomButtonClickListener", "G", "getOnSlideAnimationEnd", "X4", "onSlideAnimationEnd", "H", "q4", "W4", "onFragmentItemCreated", "Lrr/E;", "I", "Lrr/E;", "l4", "()Lrr/E;", "setInitialItemFragment", "(Lrr/E;)V", "initialItemFragment", "J", "Ljava/lang/Integer;", "d4", "()Ljava/lang/Integer;", "G4", "(Ljava/lang/Integer;)V", "bgColor", "K", "h4", "T4", "handleColor", "Ln/B;", "L", "Lkotlin/Lazy;", "o4", "()Ln/B;", "onBackPressedCallback", "Lqr/b;", "M", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "N", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "O", "g4", "bottomSheetPeekHeight", "P", "f4", "bottomSheetMaxHeight", "Q", "n4", "minBottomSheetPeekHeight", "Lrr/H;", "R", "c4", "()Lrr/H;", "baseViewModel", "S", "T", "Z", "u4", "()Z", "isContentWrap", "", "U", "[Landroid/view/View;", "getBlurTargetViews", "()[Landroid/view/View;", "setBlurTargetViews", "([Landroid/view/View;)V", "blurTargetViews", "V", "isBlurMode", "setBlurMode", "W", "v4", "p5", "X", "isAdjustResize", "F4", "Y", "isHandleA11yEnabled", "i4", "handleHeight", "k4", "headerHeight", "Companion", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class C3174n extends com.google.android.material.bottomsheet.b implements a {
    public static final int Z = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public nr.g binding;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public BottomSheetBehavior<?> bottomSheetBehavior;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Function0<Unit> onDismissListener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Function0<Unit> onBottomButtonClickListener;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Function0<Unit> onSlideAnimationEnd;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public Function0<Unit> onFragmentItemCreated;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public C3152E initialItemFragment;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public Integer bgColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public Integer handleColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public C3152E fragment;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final boolean isContentWrap;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public boolean isBlurMode;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public boolean isTranslucentMode;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public boolean isAdjustResize;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Lazy onBackPressedCallback = LazyKt__LazyJVMKt.b(new Function0() { // from class: rr.i
        public final Object invoke() {
            return C3174n.z4(this.C);
        }
    });

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate = new c();

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate = new e();

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Lazy bottomSheetPeekHeight = LazyKt__LazyJVMKt.b(new Function0() { // from class: rr.j
        public final Object invoke() {
            return Integer.valueOf(C3174n.Y3(this.C));
        }
    });

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final int bottomSheetMaxHeight = -1;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Lazy minBottomSheetPeekHeight = LazyKt__LazyJVMKt.b(new Function0() { // from class: rr.k
        public final Object invoke() {
            return Integer.valueOf(C3174n.w4(this.C));
        }
    });

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Lazy baseViewModel = LazyKt__LazyJVMKt.b(new Function0() { // from class: rr.l
        public final Object invoke() {
            return C3174n.W3(this.C);
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public View[] blurTargetViews = new View[0];

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public boolean isHandleA11yEnabled = true;

    /* JADX INFO: renamed from: rr.n$b */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ColorMode.values().length];
            try {
                iArr[ColorMode.DayOnly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorMode.NightOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorMode.DayNight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: rr.n$c */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"rr/n$c", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC3096b {
        public c() {
        }

        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) {
            int iB;
            int iB2;
            Intrinsics.j(colorMode, "colorMode");
            if (C3174n.this.getIsTranslucentMode() || C3174n.this.binding == null) {
                return;
            }
            C3174n c3174n = C3174n.this;
            Integer bgColor = c3174n.getBgColor();
            if (bgColor != null) {
                iB = bgColor.intValue();
            } else {
                Context contextRequireContext = C3174n.this.requireContext();
                Intrinsics.i(contextRequireContext, "requireContext(...)");
                iB = S2.b.b(contextRequireContext, S2.j.v0, colorMode);
            }
            c3174n.y5(iB);
            nr.g gVar = C3174n.this.binding;
            if (gVar == null) {
                Intrinsics.B("binding");
                gVar = null;
            }
            Drawable background = gVar.c.getBackground();
            Integer handleColor = C3174n.this.getHandleColor();
            if (handleColor != null) {
                iB2 = handleColor.intValue();
            } else {
                Context contextRequireContext2 = C3174n.this.requireContext();
                Intrinsics.i(contextRequireContext2, "requireContext(...)");
                iB2 = S2.b.b(contextRequireContext2, S2.j.e0, colorMode);
            }
            H2.a.n(background, iB2);
            if (C3174n.this.fragment != null) {
                C3152E c3152e = C3174n.this.fragment;
                if (c3152e == null) {
                    Intrinsics.B("fragment");
                    c3152e = null;
                }
                AbstractC3096b.updateColorMode$default(c3152e.getColorModeDelegate(), colorMode, false, 2, null);
            }
        }
    }

    /* JADX INFO: renamed from: rr.n$d, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$contentDescriptionSetting$2", f = "TdBottomSheetDialogFragment.kt", l = {260}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.n$d$a */
        /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"rr/n$d$a", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", "", "newState", "", "c", "(Landroid/view/View;I)V", "", "slideOffset", "b", "(Landroid/view/View;F)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends BottomSheetBehavior.g {
            public final /* synthetic */ C3174n a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            public a(C3174n c3174n, String str, String str2) {
                this.a = c3174n;
                this.b = str;
                this.c = str2;
            }

            public void b(View bottomSheet, float slideOffset) {
                Intrinsics.j(bottomSheet, "bottomSheet");
            }

            public void c(View bottomSheet, int newState) {
                Intrinsics.j(bottomSheet, "bottomSheet");
                nr.g gVar = null;
                if (newState == 3) {
                    nr.g gVar2 = this.a.binding;
                    if (gVar2 == null) {
                        Intrinsics.B("binding");
                    } else {
                        gVar = gVar2;
                    }
                    gVar.d.setContentDescription(this.c);
                    return;
                }
                if (newState != 4) {
                    return;
                }
                nr.g gVar3 = this.a.binding;
                if (gVar3 == null) {
                    Intrinsics.B("binding");
                } else {
                    gVar = gVar3;
                }
                gVar.d.setContentDescription(this.b);
            }
        }

        /* JADX INFO: renamed from: rr.n$d$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lty0/t;", "", "", "<anonymous>", "(Lty0/t;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$contentDescriptionSetting$2$2", f = "TdBottomSheetDialogFragment.kt", l = {257}, m = "invokeSuspend")
        public static final class t extends SuspendLambda implements Function2<ty0.t<? super Boolean>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ C3174n E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(C3174n c3174n, Continuation<? super t> continuation) {
                super(2, continuation);
                this.E = c3174n;
            }

            public static final void j(ty0.t tVar, boolean z) {
                tVar.c(Boolean.valueOf(z));
            }

            public static final Unit l(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener) {
                if (accessibilityManager != null) {
                    accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
                }
                return Unit.a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                t tVar = new t(this.E, continuation);
                tVar.D = obj;
                return tVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    final ty0.t tVar = (ty0.t) this.D;
                    Object systemService = this.E.requireContext().getSystemService("accessibility");
                    final AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
                    final AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: rr.o
                        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                        public final void onAccessibilityStateChanged(boolean z) {
                            C3174n.M.t.j(tVar, z);
                        }
                    };
                    if (accessibilityManager != null) {
                        Boxing.a(accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener));
                    }
                    boolean z = false;
                    if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
                        z = true;
                    }
                    tVar.c(Boxing.a(z));
                    Function0 function0 = new Function0() { // from class: rr.p
                        public final Object invoke() {
                            return C3174n.M.t.l(accessibilityManager, accessibilityStateChangeListener);
                        }
                    };
                    this.C = 1;
                    if (r.b(tVar, function0, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ty0.t<? super Boolean> tVar, Continuation<? super Unit> continuation) {
                return create(tVar, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: rr.n$d$c */
        /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isEnabled", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$contentDescriptionSetting$2$3", f = "TdBottomSheetDialogFragment.kt", l = {}, m = "invokeSuspend")
        public static final class c extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ boolean D;
            public final /* synthetic */ C3174n E;
            public final /* synthetic */ String F;
            public final /* synthetic */ String G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3174n c3174n, String str, String str2, Continuation<? super c> continuation) {
                super(2, continuation);
                this.E = c3174n;
                this.F = str;
                this.G = str2;
            }

            public static final void b(C3174n c3174n, String str, String str2, View view) {
                BottomSheetBehavior<?> bottomSheetBehaviorE4 = c3174n.e4();
                nr.g gVar = null;
                if (bottomSheetBehaviorE4 == null || bottomSheetBehaviorE4.V() != 4) {
                    BottomSheetBehavior<?> bottomSheetBehaviorE42 = c3174n.e4();
                    if (bottomSheetBehaviorE42 != null) {
                        bottomSheetBehaviorE42.x0(4);
                    }
                    nr.g gVar2 = c3174n.binding;
                    if (gVar2 == null) {
                        Intrinsics.B("binding");
                    } else {
                        gVar = gVar2;
                    }
                    gVar.d.announceForAccessibility(str2);
                    return;
                }
                BottomSheetBehavior<?> bottomSheetBehaviorE43 = c3174n.e4();
                if (bottomSheetBehaviorE43 != null) {
                    bottomSheetBehaviorE43.x0(3);
                }
                nr.g gVar3 = c3174n.binding;
                if (gVar3 == null) {
                    Intrinsics.B("binding");
                } else {
                    gVar = gVar3;
                }
                gVar.d.announceForAccessibility(str);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.E, this.F, this.G, continuation);
                cVar.D = ((Boolean) obj).booleanValue();
                return cVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                nr.g gVar = null;
                if (this.D) {
                    nr.g gVar2 = this.E.binding;
                    if (gVar2 == null) {
                        Intrinsics.B("binding");
                    } else {
                        gVar = gVar2;
                    }
                    FrameLayout frameLayout = gVar.d;
                    final C3174n c3174n = this.E;
                    final String str = this.F;
                    final String str2 = this.G;
                    frameLayout.setOnClickListener(new View.OnClickListener() { // from class: rr.q
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C3174n.M.c.b(c3174n, str, str2, view);
                        }
                    });
                } else {
                    nr.g gVar3 = this.E.binding;
                    if (gVar3 == null) {
                        Intrinsics.B("binding");
                        gVar3 = null;
                    }
                    gVar3.d.setOnClickListener(null);
                    nr.g gVar4 = this.E.binding;
                    if (gVar4 == null) {
                        Intrinsics.B("binding");
                    } else {
                        gVar = gVar4;
                    }
                    gVar.d.setClickable(false);
                }
                return Unit.a;
            }

            public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.a);
            }
        }

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3174n.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                String string = C3174n.this.getString(O40.b.a);
                Intrinsics.i(string, "getString(...)");
                String string2 = C3174n.this.getString(O40.b.b);
                Intrinsics.i(string2, "getString(...)");
                BottomSheetBehavior<?> bottomSheetBehaviorE4 = C3174n.this.e4();
                if (bottomSheetBehaviorE4 != null) {
                    bottomSheetBehaviorE4.z(new a(C3174n.this, string, string2));
                }
                uy0.g gVarG = i.g(new t(C3174n.this, null));
                c cVar = new c(C3174n.this, string2, string, null);
                this.C = 1;
                if (i.l(gVarG, cVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: rr.n$f */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"rr/n$f", "Ln/B;", "", "handleOnBackPressed", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends B {
        public f() {
            super(true);
        }

        public void handleOnBackPressed() {
            if (C3174n.this.getChildFragmentManager().y0() > 0) {
                C3174n.this.getChildFragmentManager().i1();
            } else {
                C3174n.this.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: rr.n$g */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"rr/n$g", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "", "b", "(Landroid/view/View;F)V", "", "newState", "c", "(Landroid/view/View;I)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends BottomSheetBehavior.g {
        public g() {
        }

        public void b(View bottomSheet, float slideOffset) {
            Intrinsics.j(bottomSheet, "bottomSheet");
            C3152E c3152e = C3174n.this.fragment;
            C3152E c3152e2 = null;
            if (c3152e == null) {
                Intrinsics.B("fragment");
                c3152e = null;
            }
            if (c3152e.y4()) {
                C3152E c3152e3 = C3174n.this.fragment;
                if (c3152e3 == null) {
                    Intrinsics.B("fragment");
                    c3152e3 = null;
                }
                c3152e3.H4(bottomSheet, slideOffset);
            }
            C3152E c3152e4 = C3174n.this.fragment;
            if (c3152e4 == null) {
                Intrinsics.B("fragment");
                c3152e4 = null;
            }
            if (c3152e4.A4()) {
                C3152E c3152e5 = C3174n.this.fragment;
                if (c3152e5 == null) {
                    Intrinsics.B("fragment");
                } else {
                    c3152e2 = c3152e5;
                }
                c3152e2.w5(bottomSheet, C3174n.this.r4());
            }
        }

        public void c(View bottomSheet, int newState) {
            Intrinsics.j(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: renamed from: rr.n$h, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$setupBottomSheetBehavior$1", f = "TdBottomSheetDialogFragment.kt", l = {347}, m = "invokeSuspend")
    public static final class C3175h extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.n$h$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$setupBottomSheetBehavior$1$1", f = "TdBottomSheetDialogFragment.kt", l = {348}, m = "invokeSuspend")
        public static final class C0483a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C3174n D;

            /* JADX INFO: renamed from: rr.n$h$a$a */
            /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class a<T> implements h {
                public final /* synthetic */ C3174n C;

                public a(C3174n c3174n) {
                    this.C = c3174n;
                }

                public final Object a(int i, Continuation<? super Unit> continuation) {
                    this.C.u5(i);
                    return Unit.a;
                }

                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return a(((Number) obj).intValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0483a(C3174n c3174n, Continuation<? super C0483a> continuation) {
                super(2, continuation);
                this.D = c3174n;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0483a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.g gVarF = i.F(this.D.c4().e2());
                    a aVar = new a(this.D);
                    this.C = 1;
                    if (gVarF.collect(aVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public C3175h(Continuation<? super C3175h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3174n.this.new C3175h(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C3174n c3174n = C3174n.this;
                s.b bVar = s.b.STARTED;
                C0483a c0483a = new C0483a(c3174n, null);
                this.C = 1;
                if (U.b(c3174n, bVar, c0483a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: rr.n$i, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$setupBottomSheetBehavior$2", f = "TdBottomSheetDialogFragment.kt", l = {352}, m = "invokeSuspend")
    public static final class C3176i extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.n$i$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$setupBottomSheetBehavior$2$1", f = "TdBottomSheetDialogFragment.kt", l = {353}, m = "invokeSuspend")
        public static final class C0484a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C3174n D;

            /* JADX INFO: renamed from: rr.n$i$a$a */
            /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class a<T> implements h {
                public final /* synthetic */ C3174n C;

                public a(C3174n c3174n) {
                    this.C = c3174n;
                }

                public final Object a(int i, Continuation<? super Unit> continuation) {
                    BottomSheetBehavior<?> bottomSheetBehaviorE4 = this.C.e4();
                    if (bottomSheetBehaviorE4 == null || bottomSheetBehaviorE4.T() != i) {
                        BottomSheetBehavior<?> bottomSheetBehaviorE42 = this.C.e4();
                        if (bottomSheetBehaviorE42 != null) {
                            bottomSheetBehaviorE42.q0(i);
                        }
                        nr.g gVar = this.C.binding;
                        if (gVar == null) {
                            Intrinsics.B("binding");
                            gVar = null;
                        }
                        gVar.getRoot().requestLayout();
                    }
                    return Unit.a;
                }

                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return a(((Number) obj).intValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0484a(C3174n c3174n, Continuation<? super C0484a> continuation) {
                super(2, continuation);
                this.D = c3174n;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0484a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.g gVarF = i.F(this.D.c4().c2());
                    a aVar = new a(this.D);
                    this.C = 1;
                    if (gVarF.collect(aVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public C3176i(Continuation<? super C3176i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3174n.this.new C3176i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C3174n c3174n = C3174n.this;
                s.b bVar = s.b.STARTED;
                C0484a c0484a = new C0484a(c3174n, null);
                this.C = 1;
                if (U.b(c3174n, bVar, c0484a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: rr.n$k */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class k implements O {
        public k() {
        }

        public final L0 a(View view, L0 l0) {
            Intrinsics.j(view, "v");
            Intrinsics.j(l0, "windowInsets");
            G2.b bVarF = l0.f(L0.m.h() | L0.m.b());
            Intrinsics.i(bVarF, "getInsets(...)");
            view.setPadding(bVarF.a, bVarF.b, bVarF.c, view.getPaddingBottom());
            C3174n.this.c4().i2(bVarF);
            return l0;
        }
    }

    /* JADX INFO: renamed from: rr.n$l, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$setupFragmentContainer$1", f = "TdBottomSheetDialogFragment.kt", l = {365}, m = "invokeSuspend")
    public static final class C3177l extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.n$l$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetDialogFragment$setupFragmentContainer$1$1", f = "TdBottomSheetDialogFragment.kt", l = {366}, m = "invokeSuspend")
        public static final class C0485a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C3174n D;

            /* JADX INFO: renamed from: rr.n$l$a$a */
            /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements h {
                public final /* synthetic */ C3174n C;

                public a(C3174n c3174n) {
                    this.C = c3174n;
                }

                public final Object a(int i, Continuation<? super Unit> continuation) {
                    nr.g gVar = this.C.binding;
                    if (gVar == null) {
                        Intrinsics.B("binding");
                        gVar = null;
                    }
                    FragmentContainerView fragmentContainerView = gVar.b;
                    Intrinsics.i(fragmentContainerView, "fragmentContainer");
                    ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = i;
                    fragmentContainerView.setLayoutParams(layoutParams);
                    return Unit.a;
                }

                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return a(((Number) obj).intValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0485a(C3174n c3174n, Continuation<? super C0485a> continuation) {
                super(2, continuation);
                this.D = c3174n;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0485a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.g gVarF = i.F(this.D.c4().a2());
                    a aVar = new a(this.D);
                    this.C = 1;
                    if (gVarF.collect(aVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public C3177l(Continuation<? super C3177l> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3174n.this.new C3177l(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C3174n c3174n = C3174n.this;
                s.b bVar = s.b.STARTED;
                C0485a c0485a = new C0485a(c3174n, null);
                this.C = 1;
                if (U.b(c3174n, bVar, c0485a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final void A4(C3174n c3174n) {
        c3174n.b4();
    }

    public static final int B4(C3174n c3174n) {
        return c3174n.r4();
    }

    public static final float C4(C3174n c3174n) {
        BottomSheetBehavior<?> bottomSheetBehavior = c3174n.bottomSheetBehavior;
        return r50.j.b(bottomSheetBehavior != null ? Float.valueOf(bottomSheetBehavior.F()) : null, 0.0f);
    }

    public static final Unit D4(C3174n c3174n, int i) {
        c3174n.c4().f2(i);
        return Unit.a;
    }

    public static final Unit E4(C3152E c3152e, C3174n c3174n) {
        if (c3152e.getIsTranslucentMode() || c3152e.getIsBlurMode()) {
            c3174n.P3();
        } else {
            AbstractC3096b.updateColorMode$default(c3174n.getColorModeDelegate(), c3174n.getColorModeDelegate().getColorMode(), false, 2, null);
            AbstractC3096b.updateColorMode$default(c3152e.getColorModeDelegate(), c3152e.getColorModeDelegate().getColorMode(), false, 2, null);
        }
        Function0<Unit> function0Q4 = c3174n.q4();
        if (function0Q4 != null) {
            function0Q4.invoke();
        }
        return Unit.a;
    }

    public static final C3160H W3(C3174n c3174n) {
        return (C3160H) new l0(c3174n).a(C3160H.class);
    }

    public static final int Y3(C3174n c3174n) {
        return c3174n.getResources().getDimensionPixelSize(S2.k.e);
    }

    public static /* synthetic */ void a5(C3174n c3174n, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setProgressContainerVisibility");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        c3174n.Z4(z, z2);
    }

    private final void q5() {
        c4().g2(getBottomSheetMaxHeight());
        c4().h2(n4());
        androidx.lifecycle.B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new C3175h(null), 3, (Object) null);
        androidx.lifecycle.B viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        i.d(C.a(viewLifecycleOwner2), (CoroutineContext) null, (O) null, new C3176i(null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void r5() throws kotlin.NoWhenBranchMatchedException {
        /*
            r4 = this;
            qr.b r0 = r4.getColorModeDelegate()
            com.kakao.talk.core.ui.widget.ColorMode r0 = r0.getColorMode()
            int[] r1 = ry0.C3174n.b.a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L2c
            r3 = 2
            if (r0 == r3) goto L2a
            r3 = 3
            if (r0 != r3) goto L2e
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.uiMode
            r0 = r0 & 48
            r3 = 32
            if (r0 != r3) goto L2c
        L2a:
            r0 = r1
            goto L34
        L2c:
            r0 = r2
            goto L34
        L2e:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L34:
            r3 = 0
            S2.c.d(r4, r2, r0, r1, r3)
            nr.g r0 = r4.binding
            java.lang.String r1 = "binding"
            if (r0 != 0) goto L42
            kotlin.jvm.internal.Intrinsics.B(r1)
            r0 = r3
        L42:
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.getRoot()
            android.view.ViewParent r0 = r0.getParent()
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L51
            android.view.View r0 = (android.view.View) r0
            goto L52
        L51:
            r0 = r3
        L52:
            if (r0 == 0) goto L5c
            rr.m r2 = new rr.m
            r2.<init>()
            S2.i0.H0(r0, r2)
        L5c:
            nr.g r0 = r4.binding
            if (r0 != 0) goto L64
            kotlin.jvm.internal.Intrinsics.B(r1)
            goto L65
        L64:
            r3 = r0
        L65:
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r3.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.i(r0, r1)
            boolean r1 = r0.isAttachedToWindow()
            if (r1 == 0) goto L81
            android.view.View r0 = r0.getRootView()
            rr.n$k r1 = new rr.n$k
            r1.<init>()
            S2.i0.H0(r0, r1)
            return
        L81:
            rr.n$j r1 = new rr.n$j
            r1.<init>(r0, r4)
            r0.addOnAttachStateChangeListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3174n.r5():void");
    }

    public static final L0 s5(View view, L0 l0) {
        Intrinsics.j(view, "<unused var>");
        Intrinsics.j(l0, "windowInsets");
        return l0;
    }

    public static /* synthetic */ TabLayout t4(C3174n c3174n, List list, int i, ViewPager2 viewPager2, boolean z, TabLayout.d dVar, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initTab");
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            dVar = null;
        }
        return c3174n.s4(list, i, viewPager2, z2, dVar);
    }

    public static final void v5(C3174n c3174n, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        BottomSheetBehavior<?> bottomSheetBehavior = c3174n.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            bottomSheetBehavior.s0(((Integer) animatedValue).intValue());
        }
    }

    public static final int w4(C3174n c3174n) {
        return c3174n.g4();
    }

    public static final int y4(C3174n c3174n) {
        return c3174n.r4();
    }

    public static final f z4(C3174n c3174n) {
        return c3174n.new f();
    }

    public final void F4(boolean z) {
        this.isAdjustResize = z;
    }

    public void G4(Integer num) {
        this.bgColor = num;
    }

    public final void H4(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.G4(isVisible);
    }

    public final void I4(BottomSheetBehavior<?> bottomSheetBehavior) {
        this.bottomSheetBehavior = bottomSheetBehavior;
    }

    public final void J4() {
        C3152E c3152e = this.fragment;
        C3152E c3152e2 = null;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.J4(0);
        C3152E c3152e3 = this.fragment;
        if (c3152e3 == null) {
            Intrinsics.B("fragment");
        } else {
            c3152e2 = c3152e3;
        }
        c3152e2.K4(0);
    }

    public final void K4(int height) {
        c4().f2(height);
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.J4(height);
    }

    public final void L4(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.L4(isVisible);
    }

    public final void M4(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.O4(isVisible);
    }

    public final void N4(String text) {
        Intrinsics.j(text, "text");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.P4(text);
    }

    public final void O4(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.Q4(isVisible);
    }

    public final void P3() {
        this.isTranslucentMode = true;
        nr.g gVar = this.binding;
        C3152E c3152e = null;
        if (gVar == null) {
            Intrinsics.B("binding");
            gVar = null;
        }
        H2.a.n(gVar.c.getBackground(), c50.b.b(D2.b.getColor(requireContext(), S2.j.h1), 40));
        y5(D2.b.getColor(requireContext(), S2.j.r0));
        C3152E c3152e2 = this.fragment;
        if (c3152e2 != null) {
            if (c3152e2 == null) {
                Intrinsics.B("fragment");
            } else {
                c3152e = c3152e2;
            }
            c3152e.r5();
        }
    }

    public final void P4(String description, Function1<? super View, Unit> onClickListener) {
        Intrinsics.j(description, "description");
        Intrinsics.j(onClickListener, "onClickListener");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.R4(description, onClickListener);
    }

    public final void Q3(Function0<? extends View> viewSupplier) {
        Intrinsics.j(viewSupplier, "viewSupplier");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.T3(viewSupplier);
    }

    public final void Q4(String text) {
        Intrinsics.j(text, "text");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.S4(text);
    }

    public final void R4(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.T4(isVisible);
    }

    public final void S3(View root) {
        Intrinsics.j(root, "root");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.M4(root);
    }

    public final void S4(boolean isEnabled) {
        this.isHandleA11yEnabled = isEnabled;
    }

    public final RecyclerView T3() {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        return c3152e.W3();
    }

    public void T4(Integer num) {
        this.handleColor = num;
    }

    public final void U3(Function0<? extends View> viewSupplier) {
        Intrinsics.j(viewSupplier, "viewSupplier");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.X3(viewSupplier);
    }

    public final void U4(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.U4(isVisible);
    }

    public final ViewPager2 V3() {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        return c3152e.Y3();
    }

    public final void V4(Function0<Unit> function0) {
        this.onBottomButtonClickListener = function0;
    }

    public void W4(Function0<Unit> function0) {
        this.onFragmentItemCreated = function0;
    }

    public final void X3(int rule) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.a4(rule);
    }

    public final void X4(Function0<Unit> function0) {
        this.onSlideAnimationEnd = function0;
    }

    public final void Y4(int height) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.Y4(height);
    }

    public final void Z3() {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.d4();
    }

    public final void Z4(boolean isVisible, boolean isTranslucentMode) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.Z4(isVisible, isTranslucentMode);
    }

    public final void a4() {
        nr.g gVar = null;
        if (!this.isHandleA11yEnabled) {
            nr.g gVar2 = this.binding;
            if (gVar2 == null) {
                Intrinsics.B("binding");
            } else {
                gVar = gVar2;
            }
            FrameLayout frameLayout = gVar.d;
            frameLayout.setContentDescription("");
            frameLayout.setFocusable(false);
            return;
        }
        nr.g gVar3 = this.binding;
        if (gVar3 == null) {
            Intrinsics.B("binding");
            gVar3 = null;
        }
        FrameLayout frameLayout2 = gVar3.d;
        frameLayout2.setContentDescription(getString(O40.b.a));
        frameLayout2.setFocusable(true);
        androidx.lifecycle.B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    public final void b4() {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.e4();
    }

    public final void b5(int navigationBarColor) {
        nr.g gVar = this.binding;
        if (gVar == null) {
            Intrinsics.B("binding");
            gVar = null;
        }
        ProtectionLayout protectionLayout = gVar.e;
        Intrinsics.i(protectionLayout, "protectionLayout");
        S2.h.d(protectionLayout, 0, navigationBarColor, 1, null);
    }

    public final C3160H c4() {
        return (C3160H) this.baseViewModel.getValue();
    }

    public final void c5(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.b5(isVisible);
    }

    /* JADX INFO: renamed from: d4, reason: from getter */
    public Integer getBgColor() {
        return this.bgColor;
    }

    public final void d5(String text) {
        Intrinsics.j(text, "text");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.c5(text);
    }

    public final BottomSheetBehavior<?> e4() {
        return this.bottomSheetBehavior;
    }

    public final void e5(int count) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.d5(count);
    }

    /* JADX INFO: renamed from: f4, reason: from getter */
    public int getBottomSheetMaxHeight() {
        return this.bottomSheetMaxHeight;
    }

    public final void f5(String count) {
        Intrinsics.j(count, "count");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.e5(count);
    }

    public int g4() {
        return ((Number) this.bottomSheetPeekHeight.getValue()).intValue();
    }

    public final void g5(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.f5(isVisible);
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return this.colorModeDelegate;
    }

    public final Function0<Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    public int getTheme() {
        return (this.isTranslucentMode || this.isBlurMode) ? this.isAdjustResize ? p.x0 : p.w0 : this.isAdjustResize ? p.u0 : p.t0;
    }

    /* JADX INFO: renamed from: h4, reason: from getter */
    public Integer getHandleColor() {
        return this.handleColor;
    }

    public final void h5(int resId, Function1<? super View, Unit> onClickListener) {
        Intrinsics.j(onClickListener, "onClickListener");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.g5(resId, onClickListener);
    }

    public final int i4() {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        return c3152e.i4();
    }

    public final void i5(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.i5(isVisible);
    }

    public final void j5(int resId, Function1<? super View, Unit> onClickListener) {
        Intrinsics.j(onClickListener, "onClickListener");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.j5(resId, onClickListener);
    }

    public final int k4() {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        return c3152e.k4();
    }

    public final void k5(String text, Function1<? super View, Unit> onClickListener) {
        Intrinsics.j(text, "text");
        Intrinsics.j(onClickListener, "onClickListener");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.k5(text, onClickListener);
    }

    /* JADX INFO: renamed from: l4, reason: from getter */
    public C3152E getInitialItemFragment() {
        return this.initialItemFragment;
    }

    public final void l5(String description) {
        Intrinsics.j(description, "description");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.n5(description);
    }

    public final int m4() {
        return ((Number) c4().b2().getValue()).intValue();
    }

    public final void m5(boolean isEnabled) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.o5(isEnabled);
    }

    public int n4() {
        return ((Number) this.minBottomSheetPeekHeight.getValue()).intValue();
    }

    public final void n5(boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.p5(isVisible);
    }

    public B o4() {
        return (B) this.onBackPressedCallback.getValue();
    }

    public final void o5(boolean isEnabled) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.q5(isEnabled);
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(newConfig);
        nr.g gVar = this.binding;
        if (gVar == null) {
            Intrinsics.B("binding");
            gVar = null;
        }
        gVar.b.postDelayed(new Runnable() { // from class: rr.h
            @Override // java.lang.Runnable
            public final void run() {
                C3174n.A4(this.C);
            }
        }, 150L);
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(new d(requireContext(), p.v0), getTheme());
        this.bottomSheetBehavior = aVar.g();
        aVar.g().x0(4);
        aVar.g().z(new g());
        aVar.getOnBackPressedDispatcher().h(this, o4());
        return aVar;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        nr.g gVarC = nr.g.c(getLayoutInflater());
        this.binding = gVarC;
        if (gVarC == null) {
            Intrinsics.B("binding");
            gVarC = null;
        }
        CoordinatorLayout root = gVarC.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        return root;
    }

    public void onDismiss(DialogInterface dialog) {
        Intrinsics.j(dialog, "dialog");
        super/*androidx.fragment.app.l*/.onDismiss(dialog);
        Function0<Unit> function0 = this.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.j(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        TypedArray typedArrayObtainStyledAttributes = requireContext().getTheme().obtainStyledAttributes(new int[]{S2.i.b});
        int i = typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal());
        typedArrayObtainStyledAttributes.recycle();
        getColorModeDelegate().updateColorMode(ColorMode.INSTANCE.a(i), false);
        final C3152E initialItemFragment = getInitialItemFragment();
        if (initialItemFragment == null) {
            initialItemFragment = new C3152E();
            Bundle bundle = new Bundle();
            bundle.putParcelable("colorMode", getColorModeDelegate().getColorMode());
            bundle.putBoolean("isBlurMode", this.isBlurMode);
            bundle.putBoolean("isTranslucentMode", this.isTranslucentMode);
            bundle.putBoolean("isContentWrap", getIsContentWrap());
            initialItemFragment.setArguments(bundle);
            initialItemFragment.W4(new Function0() { // from class: rr.b
                public final Object invoke() {
                    return C3174n.E4(initialItemFragment, this);
                }
            });
            initialItemFragment.X4(new Function0() { // from class: rr.e
                public final Object invoke() {
                    return Integer.valueOf(C3174n.B4(this.C));
                }
            });
            initialItemFragment.a5(new Function0() { // from class: rr.f
                public final Object invoke() {
                    return Float.valueOf(C3174n.C4(this.C));
                }
            });
            initialItemFragment.V4(new Function1() { // from class: rr.g
                public final Object invoke(Object obj) {
                    return C3174n.D4(this.C, ((Integer) obj).intValue());
                }
            });
        }
        this.fragment = initialItemFragment;
        androidx.fragment.app.O oS = getChildFragmentManager().s();
        int i2 = m.Q;
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        oS.b(i2, c3152e);
        oS.k();
        a4();
        attachDebugOverlay();
        q5();
        t5();
        r5();
    }

    public final Function0<Unit> p4() {
        return this.onBottomButtonClickListener;
    }

    public final void p5(boolean z) {
        this.isTranslucentMode = z;
    }

    public Function0<Unit> q4() {
        return this.onFragmentItemCreated;
    }

    public final int r4() {
        return ((Number) c4().d2().getValue()).intValue();
    }

    public final TabLayout s4(List<TabItem> tabList, int tabGravity, ViewPager2 pager, boolean isTranslucentMode, TabLayout.d onTabSelectedListener) {
        Intrinsics.j(tabList, "tabList");
        Intrinsics.j(pager, "pager");
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        return c3152e.u4(tabList, tabGravity, pager, isTranslucentMode, onTabSelectedListener);
    }

    public final void setOnDismissListener(Function0<Unit> function0) {
        this.onDismissListener = function0;
    }

    public final void t5() {
        androidx.lifecycle.B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new C3177l(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: u4, reason: from getter */
    public boolean getIsContentWrap() {
        return this.isContentWrap;
    }

    public final void u5(int height) {
        BottomSheetBehavior<?> bottomSheetBehavior = this.bottomSheetBehavior;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(r50.j.c(bottomSheetBehavior != null ? Integer.valueOf(bottomSheetBehavior.U()) : null, 0), height);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rr.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C3174n.v5(this.C, valueAnimator);
            }
        });
        Function0<Unit> function0 = this.onSlideAnimationEnd;
        if (function0 != null) {
            Intrinsics.g(valueAnimatorOfInt);
            valueAnimatorOfInt.addListener(new C3178m(function0));
        }
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: v4, reason: from getter */
    public final boolean getIsTranslucentMode() {
        return this.isTranslucentMode;
    }

    public final void w5(int height) {
        c4().g2(height);
    }

    public final void x4(Fragment fragment) {
        Intrinsics.j(fragment, "fragment");
        C3152E c3152e = fragment instanceof C3152E ? (C3152E) fragment : null;
        if (c3152e != null) {
            c3152e.X4(new Function0() { // from class: rr.d
                public final Object invoke() {
                    return Integer.valueOf(C3174n.y4(this.C));
                }
            });
        }
        androidx.fragment.app.O oS = getChildFragmentManager().s();
        oS.B(O40.a.b, O40.a.c, O40.a.a, O40.a.d);
        oS.u(m.Q, fragment);
        oS.F(4097);
        oS.h((String) null);
        oS.j();
    }

    public final void x5(int height) {
        c4().h2(height);
    }

    public final void y5(int color) {
        nr.g gVar = this.binding;
        if (gVar == null) {
            Intrinsics.B("binding");
            gVar = null;
        }
        H2.a.n(gVar.getRoot().getBackground(), color);
        nr.g gVar2 = this.binding;
        if (gVar2 == null) {
            Intrinsics.B("binding");
            gVar2 = null;
        }
        ProtectionLayout protectionLayout = gVar2.e;
        Intrinsics.i(protectionLayout, "protectionLayout");
        S2.h.d(protectionLayout, 0, color, 1, null);
    }

    public final void z5(int position, boolean isVisible) {
        C3152E c3152e = this.fragment;
        if (c3152e == null) {
            Intrinsics.B("fragment");
            c3152e = null;
        }
        c3152e.x5(position, isVisible);
    }

    public final void attachDebugOverlay() {
    }

    /* JADX INFO: renamed from: rr.n$e */
    /* JADX INFO: compiled from: TdBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"rr/n$e", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends AbstractC3097c {
        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
        }
    }

    /* JADX INFO: renamed from: rr.n$j */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"rr/n$j", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class j implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View C;
        public final /* synthetic */ C3174n D;

        public j(View view, C3174n c3174n) {
            this.C = view;
            this.D = c3174n;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.C.removeOnAttachStateChangeListener(this);
            i0.H0(view.getRootView(), this.D.new k());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: rr.n$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C3178m implements Animator.AnimatorListener {
        public final /* synthetic */ Function0 C;

        public C3178m(Function0 function0) {
            this.C = function0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.C.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
