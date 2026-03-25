package ry0;

import S2.L0;
import S2.i0;
import S2.j;
import S2.k;
import S2.o0;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.U;
import androidx.lifecycle.l0;
import androidx.lifecycle.s;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.b;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.theme.widget.ThemeTextView;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.h;
import nr.l;
import nr.o;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;
import ry0.O;
import ry0.i;
import uy0.g;

/* JADX INFO: renamed from: rr.E, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J'\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u001c\u001a\u00020\u00062'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0017¢\u0006\u0002\b\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J+\u0010&\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020+H\u0016¢\u0006\u0004\b4\u0010.J\u0017\u00105\u001a\u00020\u00062\u0006\u00103\u001a\u00020/H\u0016¢\u0006\u0004\b5\u00102J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b:\u00109J\u0017\u0010;\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b;\u00109J\u0015\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u000206¢\u0006\u0004\b=\u00109J<\u0010C\u001a\u00020\u00062\b\b\u0001\u0010>\u001a\u00020+2!\u0010B\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00060?H\u0016¢\u0006\u0004\bC\u0010DJ<\u0010E\u001a\u00020\u00062\b\b\u0001\u0010>\u001a\u00020+2!\u0010B\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00060?H\u0016¢\u0006\u0004\bE\u0010DJ\u0017\u0010G\u001a\u00020\u00062\u0006\u0010F\u001a\u00020/H\u0016¢\u0006\u0004\bG\u00102J:\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020/2!\u0010B\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00060?H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00062\u0006\u0010<\u001a\u000206H\u0016¢\u0006\u0004\bK\u00109J\u001d\u0010N\u001a\u00020\u00062\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\r0LH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bP\u00109J:\u0010Q\u001a\u00020\u00062\u0006\u0010F\u001a\u00020/2!\u0010B\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00060?H\u0016¢\u0006\u0004\bQ\u0010JJ\u0017\u0010R\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bR\u00109J\u000f\u0010S\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010\u0005J\u0017\u0010U\u001a\u00020\u00062\u0006\u0010T\u001a\u00020+H\u0016¢\u0006\u0004\bU\u0010.J\u0017\u0010V\u001a\u00020\u00062\u0006\u0010T\u001a\u00020+H\u0016¢\u0006\u0004\bV\u0010.J\u0017\u0010W\u001a\u00020\u00062\u0006\u0010T\u001a\u00020+H\u0016¢\u0006\u0004\bW\u0010.J\u0017\u0010X\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bX\u00109J\u0017\u0010Y\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bY\u00109J\u0017\u0010Z\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bZ\u00109J\u0017\u0010[\u001a\u00020\u00062\u0006\u0010H\u001a\u00020/H\u0016¢\u0006\u0004\b[\u00102J\u0017\u0010\\\u001a\u00020\u00062\u0006\u0010H\u001a\u00020/H\u0016¢\u0006\u0004\b\\\u00102J\u001f\u0010^\u001a\u00020\u00062\u0006\u00107\u001a\u0002062\u0006\u0010]\u001a\u000206H\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b`\u00109J\u0017\u0010a\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\ba\u00109J\r\u0010c\u001a\u00020b¢\u0006\u0004\bc\u0010dJ\r\u0010f\u001a\u00020e¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\rH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bk\u0010\u0005J?\u0010t\u001a\u00020s2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020m0l2\u0006\u0010o\u001a\u00020+2\u0006\u0010p\u001a\u00020e2\u0006\u0010]\u001a\u0002062\b\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\bt\u0010uJ\u001f\u0010w\u001a\u00020\u00062\u0006\u0010v\u001a\u00020+2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bw\u0010xJ\r\u0010y\u001a\u000206¢\u0006\u0004\by\u0010zJ\r\u0010{\u001a\u000206¢\u0006\u0004\b{\u0010zJ\u001f\u0010}\u001a\u00020\u00062\b\u0010|\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b}\u0010~J\u001b\u0010\u007f\u001a\u00020\u00062\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\r0L¢\u0006\u0004\b\u007f\u0010OJ!\u0010\u0081\u0001\u001a\u00020\u00062\u0006\u0010|\u001a\u00020\r2\u0007\u0010\u0080\u0001\u001a\u00020+¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J)\u0010\u0087\u0001\u001a\u00030\u0083\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J(\u0010\u008a\u0001\u001a\u00030\u0083\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00012\t\b\u0001\u0010\u0089\u0001\u001a\u00020+¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u008c\u0001\u0010\u0005R\u0019\u0010\u008f\u0001\u001a\u0002068\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R!\u0010\u0095\u0001\u001a\u00030\u0090\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R!\u0010¢\u0001\u001a\u00030\u009e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0092\u0001\u001a\u0006\b \u0001\u0010¡\u0001R \u0010¦\u0001\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010\u0092\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R/\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010L8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0005\b«\u0001\u0010OR7\u0010²\u0001\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0006\u0018\u00010?8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R0\u0010¶\u0001\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010L8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b³\u0001\u0010¨\u0001\u001a\u0006\b´\u0001\u0010ª\u0001\"\u0005\bµ\u0001\u0010OR0\u0010º\u0001\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010L8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b·\u0001\u0010¨\u0001\u001a\u0006\b¸\u0001\u0010ª\u0001\"\u0005\b¹\u0001\u0010OR'\u0010¾\u0001\u001a\u0002068\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b»\u0001\u0010\u008e\u0001\u001a\u0005\b¼\u0001\u0010z\"\u0005\b½\u0001\u00109R'\u0010Â\u0001\u001a\u0002068\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¿\u0001\u0010\u008e\u0001\u001a\u0005\bÀ\u0001\u0010z\"\u0005\bÁ\u0001\u00109R&\u0010]\u001a\u0002068\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bÃ\u0001\u0010\u008e\u0001\u001a\u0005\bÄ\u0001\u0010z\"\u0005\bÅ\u0001\u00109R0\u0010É\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010L8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÆ\u0001\u0010¨\u0001\u001a\u0006\bÇ\u0001\u0010ª\u0001\"\u0005\bÈ\u0001\u0010OR \u0010Ï\u0001\u001a\u00030Ê\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R \u0010Õ\u0001\u001a\u00030Ð\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001R\u0017\u0010×\u0001\u001a\u00020+8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÖ\u0001\u0010¥\u0001R\u0014\u0010Ù\u0001\u001a\u00020+8F¢\u0006\b\u001a\u0006\bØ\u0001\u0010¥\u0001¨\u0006Ú\u0001"}, d2 = {"Lrr/E;", "Landroidx/fragment/app/Fragment;", "", "Lcom/kakao/talk/core/ui/widget/a;", "<init>", "()V", "", "t5", "v5", "u5", "f4", "t4", "P3", "Landroid/view/View;", "anchorView", "", "slideOffset", "b4", "(Landroid/view/View;Ljava/lang/Float;)F", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "I4", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "Lkotlin/Function2;", "Lry0/M;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "E4", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "rule", "a4", "(I)V", "", "title", "c5", "(Ljava/lang/String;)V", "count", "d5", "e5", "", "isVisible", "f5", "(Z)V", "i5", "p5", "isEnabled", "o5", "iconRes", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onClickListener", "g5", "(ILkotlin/jvm/functions/Function1;)V", "j5", "description", "n5", "text", "k5", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "q5", "Lkotlin/Function0;", "viewSupplier", "T3", "(Lkotlin/jvm/functions/Function0;)V", "Q4", "R4", "G4", "e4", "height", "J4", "K4", "Y4", "U4", "L4", "T4", "S4", "P4", "isTranslucentMode", "Z4", "(ZZ)V", "O4", "b5", "Landroidx/recyclerview/widget/RecyclerView;", "W3", "()Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/viewpager2/widget/ViewPager2;", "Y3", "()Landroidx/viewpager2/widget/ViewPager2;", "contentView", "M4", "(Landroid/view/View;)V", "d4", "", "Lrr/a;", "tabList", "tabGravity", "pager", "Lcom/google/android/material/tabs/TabLayout$d;", "onTabSelectedListener", "Lcom/google/android/material/tabs/TabLayout;", "u4", "(Ljava/util/List;ILandroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/TabLayout$d;)Lcom/google/android/material/tabs/TabLayout;", "position", "x5", "(IZ)V", "y4", "()Z", "A4", "bottomSheet", "H4", "(Landroid/view/View;F)V", "X3", "bottomSheetPeekHeight", "w5", "(Landroid/view/View;I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/content/res/ColorStateList;", "colorStateList", "S3", "(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;", "tintColor", "Q3", "(Landroid/graphics/drawable/Drawable;I)Landroid/graphics/drawable/Drawable;", "r5", "C", "Z", "isTest", "Lnr/o;", "D", "Lkotlin/Lazy;", "h4", "()Lnr/o;", "binding", "Lnr/h;", "E", "Lnr/h;", "recyclerViewBinding", "Lnr/l;", "F", "Lnr/l;", "pagerBinding", "Lrr/G;", "G", "r4", "()Lrr/G;", "viewModel", "H", "i4", "()I", "handleContainerHeight", "I", "Lkotlin/jvm/functions/Function0;", "o4", "()Lkotlin/jvm/functions/Function0;", "W4", "J", "Lkotlin/jvm/functions/Function1;", "n4", "()Lkotlin/jvm/functions/Function1;", "V4", "(Lkotlin/jvm/functions/Function1;)V", "onEmptyViewVisible", "K", "q4", "a5", "slideOffsetSupplier", "L", "p4", "X4", "peekHeightSupplier", "M", "z4", "N4", "isContentWrap", "N", "x4", "F4", "isBlurMode", "O", "B4", "s5", "P", "m4", "setOnClickLeftButton", "onClickLeftButton", "Lqr/b;", "Q", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "R", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "l4", "headerHeight", "k4", "headerContainerHeight", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class C3152E extends Fragment implements com.kakao.talk.core.ui.widget.a {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean isTest;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public h recyclerViewBinding;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public l pagerBinding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public Function0<Unit> onViewCreated;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public Function1<? super Integer, Unit> onEmptyViewVisible;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public Function0<Float> slideOffsetSupplier;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public Function0<Integer> peekHeightSupplier;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public boolean isContentWrap;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public boolean isBlurMode;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public boolean isTranslucentMode;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public Function0<Unit> onClickLeftButton;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Lazy binding = LazyKt__LazyJVMKt.b(new Function0() { // from class: rr.w
        public final Object invoke() {
            return C3152E.Z3(this.C);
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Lazy viewModel = LazyKt__LazyJVMKt.b(new Function0() { // from class: rr.x
        public final Object invoke() {
            return C3152E.y5(this.C);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Lazy handleContainerHeight = LazyKt__LazyJVMKt.b(new Function0() { // from class: rr.y
        public final Object invoke() {
            return Integer.valueOf(C3152E.s4(this.C));
        }
    });

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate = new b();

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate = new c();

    /* JADX INFO: renamed from: rr.E$a */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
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

    /* JADX INFO: renamed from: rr.E$b */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"rr/E$b", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC3096b {

        /* JADX INFO: renamed from: rr.E$b$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$colorModeDelegate$1$onColorModeUpdated$1", f = "TdBottomSheetItemFragment.kt", l = {969}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C3152E D;
            public final /* synthetic */ ColorMode E;

            /* JADX INFO: renamed from: rr.E$b$a$a */
            /* JADX INFO: compiled from: WithLifecycleState.kt */
            @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"R", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @SourceDebugExtension
            public static final class a extends Lambda implements Function0<Unit> {
                public final /* synthetic */ C3152E C;
                public final /* synthetic */ ColorMode D;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C3152E c3152e, ColorMode colorMode) {
                    super(0);
                    this.C = c3152e;
                    this.D = colorMode;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Unit invoke() throws NoWhenBranchMatchedException {
                    this.C.I4(this.D);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(C3152E c3152e, ColorMode colorMode, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = c3152e;
                this.E = colorMode;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.lifecycle.LifecycleDestroyedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) throws androidx.lifecycle.LifecycleDestroyedException, kotlin.NoWhenBranchMatchedException {
                /*
                    r10 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r10.C
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.b(r11)
                    goto L6e
                Lf:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L17:
                    kotlin.ResultKt.b(r11)
                    rr.E r11 = r10.D
                    androidx.lifecycle.B r11 = r11.getViewLifecycleOwner()
                    java.lang.String r1 = "getViewLifecycleOwner(...)"
                    kotlin.jvm.internal.Intrinsics.i(r11, r1)
                    rr.E r1 = r10.D
                    com.kakao.talk.core.ui.widget.ColorMode r3 = r10.E
                    androidx.lifecycle.s r4 = r11.getLifecycle()
                    androidx.lifecycle.s$b r5 = androidx.lifecycle.s.b.CREATED
                    ry0.J0 r11 = ry0.d0.c()
                    ry0.J0 r7 = r11.m0()
                    kotlin.coroutines.CoroutineContext r11 = r10.getContext()
                    boolean r6 = r7.O(r11)
                    if (r6 != 0) goto L5f
                    androidx.lifecycle.s$b r11 = r4.d()
                    androidx.lifecycle.s$b r8 = androidx.lifecycle.s.b.DESTROYED
                    if (r11 == r8) goto L59
                    androidx.lifecycle.s$b r11 = r4.d()
                    int r11 = r11.compareTo(r5)
                    if (r11 < 0) goto L5f
                    ry0.C3152E.O3(r1, r3)
                    kotlin.Unit r10 = kotlin.Unit.a
                    goto L6e
                L59:
                    androidx.lifecycle.LifecycleDestroyedException r10 = new androidx.lifecycle.LifecycleDestroyedException
                    r10.<init>()
                    throw r10
                L5f:
                    rr.E$b$a$a r8 = new rr.E$b$a$a
                    r8.<init>(r1, r3)
                    r10.C = r2
                    r9 = r10
                    java.lang.Object r10 = androidx.lifecycle.q0.a(r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L6e
                    return r0
                L6e:
                    kotlin.Unit r10 = kotlin.Unit.a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C3152E.b.M.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public b() {
        }

        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) {
            Intrinsics.j(colorMode, "colorMode");
            if (C3152E.this.getIsTranslucentMode() || C3152E.this.getView() == null) {
                return;
            }
            B viewLifecycleOwner = C3152E.this.getViewLifecycleOwner();
            Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new M(C3152E.this, colorMode, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: rr.E$f, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$repeatOnStarted$1", f = "TdBottomSheetItemFragment.kt", l = {955}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Function2<ry0.M, Continuation<? super Unit>, Object> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Function2<? super ry0.M, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3152E.this.new M(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C3152E c3152e = C3152E.this;
                s.b bVar = s.b.STARTED;
                Function2<ry0.M, Continuation<? super Unit>, Object> function2 = this.E;
                this.C = 1;
                if (U.b(c3152e, bVar, function2, this) == objF) {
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

    /* JADX INFO: renamed from: rr.E$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupContentContainer$1", f = "TdBottomSheetItemFragment.kt", l = {193}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3153g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.E$g$a */
        /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ C3152E C;

            public a(C3152E c3152e) {
                this.C = c3152e;
            }

            public final Object a(int i, Continuation<? super Unit> continuation) {
                FrameLayout frameLayout = this.C.h4().c;
                Intrinsics.i(frameLayout, "contentContainer");
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = i;
                frameLayout.setLayoutParams(layoutParams);
                return Unit.a;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX INFO: renamed from: rr.E$g$b */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements g<Integer> {
            public final /* synthetic */ g C;

            /* JADX INFO: renamed from: rr.E$g$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: rr.E$g$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupContentContainer$1$invokeSuspend$$inlined$map$1$2", f = "TdBottomSheetItemFragment.kt", l = {50}, m = "emit")
                public static final class C0478a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0478a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ry0.C3152E.C3153g.b.a.C0478a
                        if (r0 == 0) goto L13
                        r0 = r6
                        rr.E$g$b$a$a r0 = (ry0.C3152E.C3153g.b.a.C0478a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        rr.E$g$b$a$a r0 = new rr.E$g$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        rr.F r5 = (ry0.TdBottomSheetItemUiState) r5
                        int r5 = r5.c()
                        java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r5)
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.C3152E.C3153g.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public C3153g(Continuation<? super C3153g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3152E.this.new C3153g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarV = uy0.i.v(new b(C3152E.this.r4().getUiState()));
                a aVar = new a(C3152E.this);
                this.C = 1;
                if (gVarV.collect(aVar, this) == objF) {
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

    /* JADX INFO: renamed from: rr.E$h, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupContentContainer$2", f = "TdBottomSheetItemFragment.kt", l = {198}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3154h extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.E$h$a */
        /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ C3152E C;

            public a(C3152E c3152e) {
                this.C = c3152e;
            }

            public final Object a(boolean z, Continuation<? super Unit> continuation) {
                FrameLayout frameLayout = this.C.h4().c;
                Intrinsics.i(frameLayout, "contentContainer");
                frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), z ? this.C.h4().b.getHeight() - this.C.h4().b.getPaddingBottom() : 0);
                return Unit.a;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX INFO: renamed from: rr.E$h$b */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements g<Boolean> {
            public final /* synthetic */ g C;

            /* JADX INFO: renamed from: rr.E$h$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: rr.E$h$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupContentContainer$2$invokeSuspend$$inlined$map$1$2", f = "TdBottomSheetItemFragment.kt", l = {50}, m = "emit")
                public static final class C0479a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0479a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ry0.C3152E.C3154h.b.a.C0479a
                        if (r0 == 0) goto L13
                        r0 = r6
                        rr.E$h$b$a$a r0 = (ry0.C3152E.C3154h.b.a.C0479a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        rr.E$h$b$a$a r0 = new rr.E$h$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        rr.F r5 = (ry0.TdBottomSheetItemUiState) r5
                        boolean r5 = r5.getIsBottomContainerVisible()
                        java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.C3152E.C3154h.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public C3154h(Continuation<? super C3154h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3152E.this.new C3154h(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarV = uy0.i.v(new b(C3152E.this.r4().getUiState()));
                a aVar = new a(C3152E.this);
                this.C = 1;
                if (gVarV.collect(aVar, this) == objF) {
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

    /* JADX INFO: renamed from: rr.E$i, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupEmptyContainer$1", f = "TdBottomSheetItemFragment.kt", l = {222}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3155i extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.E$i$a */
        /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ C3152E C;

            public a(C3152E c3152e) {
                this.C = c3152e;
            }

            public final Object a(int i, Continuation<? super Unit> continuation) {
                ConstraintLayout constraintLayout = this.C.h4().d;
                Intrinsics.i(constraintLayout, "emptyContainer");
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = i;
                constraintLayout.setLayoutParams(layoutParams);
                return Unit.a;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX INFO: renamed from: rr.E$i$b */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements g<Integer> {
            public final /* synthetic */ g C;

            /* JADX INFO: renamed from: rr.E$i$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: rr.E$i$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupEmptyContainer$1$invokeSuspend$$inlined$map$1$2", f = "TdBottomSheetItemFragment.kt", l = {50}, m = "emit")
                public static final class C0480a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0480a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ry0.C3152E.C3155i.b.a.C0480a
                        if (r0 == 0) goto L13
                        r0 = r6
                        rr.E$i$b$a$a r0 = (ry0.C3152E.C3155i.b.a.C0480a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        rr.E$i$b$a$a r0 = new rr.E$i$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        rr.F r5 = (ry0.TdBottomSheetItemUiState) r5
                        int r5 = r5.d()
                        java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r5)
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.C3152E.C3155i.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public C3155i(Continuation<? super C3155i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3152E.this.new C3155i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarV = uy0.i.v(new b(C3152E.this.r4().getUiState()));
                a aVar = new a(C3152E.this);
                this.C = 1;
                if (gVarV.collect(aVar, this) == objF) {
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

    /* JADX INFO: renamed from: rr.E$j, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupEmptyContainer$2", f = "TdBottomSheetItemFragment.kt", l = {227}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3156j extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.E$j$a */
        /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ C3152E C;

            public a(C3152E c3152e) {
                this.C = c3152e;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<Integer, Boolean> pair, Continuation<? super Unit> continuation) {
                int iIntValue = ((Number) pair.c()).intValue();
                boolean zBooleanValue = ((Boolean) pair.d()).booleanValue();
                ConstraintLayout constraintLayout = this.C.h4().d;
                Intrinsics.i(constraintLayout, "emptyContainer");
                constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), iIntValue + (zBooleanValue ? this.C.h4().b.getHeight() - this.C.h4().b.getPaddingBottom() : 0));
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: rr.E$j$b */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements g<Pair<? extends Integer, ? extends Boolean>> {
            public final /* synthetic */ g C;

            /* JADX INFO: renamed from: rr.E$j$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: rr.E$j$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupEmptyContainer$2$invokeSuspend$$inlined$map$1$2", f = "TdBottomSheetItemFragment.kt", l = {50}, m = "emit")
                public static final class C0481a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0481a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ry0.C3152E.C3156j.b.a.C0481a
                        if (r0 == 0) goto L13
                        r0 = r6
                        rr.E$j$b$a$a r0 = (ry0.C3152E.C3156j.b.a.C0481a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        rr.E$j$b$a$a r0 = new rr.E$j$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L57
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        rr.F r5 = (ry0.TdBottomSheetItemUiState) r5
                        G2.b r6 = r5.getWindowInsets()
                        int r6 = r6.d
                        java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r6)
                        boolean r5 = r5.getIsBottomContainerVisible()
                        java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
                        kotlin.Pair r5 = kotlin.TuplesKt.a(r6, r5)
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L57
                        return r1
                    L57:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.C3152E.C3156j.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public C3156j(Continuation<? super C3156j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3152E.this.new C3156j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarV = uy0.i.v(new b(C3152E.this.r4().getUiState()));
                a aVar = new a(C3152E.this);
                this.C = 1;
                if (gVarV.collect(aVar, this) == objF) {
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

    /* JADX INFO: renamed from: rr.E$k, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupProgressContainer$1", f = "TdBottomSheetItemFragment.kt", l = {214}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3157k extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: rr.E$k$a */
        /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ C3152E C;

            public a(C3152E c3152e) {
                this.C = c3152e;
            }

            public final Object a(int i, Continuation<? super Unit> continuation) {
                ConstraintLayout constraintLayout = this.C.h4().k;
                Intrinsics.i(constraintLayout, "progressContainer");
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = i;
                constraintLayout.setLayoutParams(layoutParams);
                return Unit.a;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX INFO: renamed from: rr.E$k$b */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements g<Integer> {
            public final /* synthetic */ g C;

            /* JADX INFO: renamed from: rr.E$k$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: rr.E$k$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.ui.widget.bottomsheet.TdBottomSheetItemFragment$setupProgressContainer$1$invokeSuspend$$inlined$map$1$2", f = "TdBottomSheetItemFragment.kt", l = {50}, m = "emit")
                public static final class C0482a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0482a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ry0.C3152E.C3157k.b.a.C0482a
                        if (r0 == 0) goto L13
                        r0 = r6
                        rr.E$k$b$a$a r0 = (ry0.C3152E.C3157k.b.a.C0482a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        rr.E$k$b$a$a r0 = new rr.E$k$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        rr.F r5 = (ry0.TdBottomSheetItemUiState) r5
                        int r5 = r5.e()
                        java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r5)
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.C3152E.C3157k.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public C3157k(Continuation<? super C3157k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3152E.this.new C3157k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarV = uy0.i.v(new b(C3152E.this.r4().getUiState()));
                a aVar = new a(C3152E.this);
                this.C = 1;
                if (gVarV.collect(aVar, this) == objF) {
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

    public static final Unit C4(C3152E c3152e, View view) {
        Intrinsics.j(view, "it");
        c3152e.getParentFragmentManager().i1();
        Function0<Unit> function0M4 = c3152e.m4();
        if (function0M4 != null) {
            function0M4.invoke();
        }
        return Unit.a;
    }

    public static final L0 D4(C3152E c3152e, View view, L0 l0) {
        RecyclerView recyclerView;
        Intrinsics.j(view, "<unused var>");
        Intrinsics.j(l0, "insets");
        G2.b bVarF = l0.f(L0.m.h());
        Intrinsics.i(bVarF, "getInsets(...)");
        h hVar = c3152e.recyclerViewBinding;
        if (hVar != null && (recyclerView = hVar.b) != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), bVarF.d);
        }
        ConstraintLayout constraintLayout = c3152e.h4().k;
        Intrinsics.i(constraintLayout, "progressContainer");
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), bVarF.d);
        FrameLayout frameLayout = c3152e.h4().b;
        Intrinsics.i(frameLayout, "bottomContainer");
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), bVarF.d);
        c3152e.r4().e2(bVarF);
        return l0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void I4(ColorMode colorMode) throws NoWhenBranchMatchedException {
        int i;
        o oVarH4 = h4();
        ConstraintLayout root = oVarH4.getRoot();
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        int i2 = j.v0;
        root.setBackgroundColor(S2.b.b(contextRequireContext, i2, colorMode));
        FrameLayout frameLayout = oVarH4.c;
        Context contextRequireContext2 = requireContext();
        Intrinsics.i(contextRequireContext2, "requireContext(...)");
        frameLayout.setBackgroundColor(S2.b.b(contextRequireContext2, i2, colorMode));
        FrameLayout frameLayout2 = oVarH4.b;
        Context contextRequireContext3 = requireContext();
        Intrinsics.i(contextRequireContext3, "requireContext(...)");
        frameLayout2.setBackgroundColor(S2.b.b(contextRequireContext3, i2, colorMode));
        ConstraintLayout constraintLayout = oVarH4.d;
        Context contextRequireContext4 = requireContext();
        Intrinsics.i(contextRequireContext4, "requireContext(...)");
        constraintLayout.setBackgroundColor(S2.b.b(contextRequireContext4, i2, colorMode));
        ConstraintLayout constraintLayout2 = oVarH4.e;
        Context contextRequireContext5 = requireContext();
        Intrinsics.i(contextRequireContext5, "requireContext(...)");
        constraintLayout2.setBackgroundColor(S2.b.b(contextRequireContext5, i2, colorMode));
        ConstraintLayout constraintLayout3 = oVarH4.k;
        Context contextRequireContext6 = requireContext();
        Intrinsics.i(contextRequireContext6, "requireContext(...)");
        constraintLayout3.setBackgroundColor(S2.b.b(contextRequireContext6, i2, colorMode));
        ThemeTextView themeTextView = oVarH4.t;
        Context contextRequireContext7 = requireContext();
        Intrinsics.i(contextRequireContext7, "requireContext(...)");
        int i3 = j.l0;
        themeTextView.setTextColor(S2.b.b(contextRequireContext7, i3, colorMode));
        TextView textView = oVarH4.u;
        Context contextRequireContext8 = requireContext();
        Intrinsics.i(contextRequireContext8, "requireContext(...)");
        textView.setTextColor(S2.b.b(contextRequireContext8, i3, colorMode));
        int i4 = a.a[getColorModeDelegate().getColorMode().ordinal()];
        if (i4 == 1) {
            i = j.n2;
        } else if (i4 == 2) {
            i = j.o2;
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = j.m2;
        }
        oVarH4.v.setTextColor(D2.b.getColorStateList(requireContext(), i));
        Drawable drawable = oVarH4.g.getDrawable();
        Context contextRequireContext9 = requireContext();
        Intrinsics.i(contextRequireContext9, "requireContext(...)");
        Q3(drawable, S2.b.b(contextRequireContext9, i3, colorMode));
        S3(oVarH4.h.getDrawable(), D2.b.getColorStateList(requireContext(), i));
        Drawable drawable2 = oVarH4.i.getDrawable();
        Context contextRequireContext10 = requireContext();
        Intrinsics.i(contextRequireContext10, "requireContext(...)");
        Q3(drawable2, S2.b.b(contextRequireContext10, i3, colorMode));
    }

    public static final void U3(final C3152E c3152e) {
        c3152e.a4(0);
        c3152e.h4().b.postDelayed(new Runnable() { // from class: rr.u
            @Override // java.lang.Runnable
            public final void run() {
                C3152E.V3(this.C);
            }
        }, 150L);
    }

    public static final void V3(C3152E c3152e) {
        c3152e.h4().b.setVisibility(0);
        c3152e.h4().b.setTranslationY(c4(c3152e, null, null, 3, null));
    }

    public static final o Z3(C3152E c3152e) {
        o oVarC = o.c(c3152e.getLayoutInflater(), null, false);
        Intrinsics.i(oVarC, "inflate(...)");
        return oVarC;
    }

    public static /* synthetic */ float c4(C3152E c3152e, View view, Float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateBottomContainerPosition");
        }
        if ((i & 1) != 0) {
            view = null;
        }
        if ((i & 2) != 0) {
            f = null;
        }
        return c3152e.b4(view, f);
    }

    public static final void g4(C3152E c3152e) {
        int id;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        int[] iArr3 = new int[2];
        int[] iArr4 = new int[2];
        c3152e.h4().j.getLocationOnScreen(iArr4);
        c3152e.h4().q.getLocationOnScreen(iArr);
        c3152e.h4().n.getLocationOnScreen(iArr2);
        c3152e.h4().i.getLocationOnScreen(iArr3);
        int i = iArr2[0];
        int i2 = iArr3[0];
        if (i > i2) {
            AppCompatImageButton appCompatImageButton = c3152e.h4().i;
            Intrinsics.i(appCompatImageButton, "imgTitleRight2");
            if (appCompatImageButton.getVisibility() == 0) {
                i2 = iArr3[0];
                id = c3152e.h4().i.getId();
            } else {
                i2 = iArr2[0];
                id = c3152e.h4().n.getId();
            }
        } else {
            id = c3152e.h4().i.getId();
        }
        int i3 = id;
        int width = iArr4[0] + c3152e.h4().j.getWidth();
        FrameLayout frameLayout = c3152e.h4().j;
        Intrinsics.i(frameLayout, "leftButtonContainer");
        boolean z = true;
        boolean z2 = frameLayout.getVisibility() == 0;
        ConstraintLayout constraintLayout = c3152e.h4().n;
        Intrinsics.i(constraintLayout, "rightButtonContainer1");
        if (constraintLayout.getVisibility() != 0) {
            AppCompatImageButton appCompatImageButton2 = c3152e.h4().i;
            Intrinsics.i(appCompatImageButton2, "imgTitleRight2");
            if (appCompatImageButton2.getVisibility() != 0) {
                z = false;
            }
        }
        if ((!z || iArr[0] + c3152e.h4().q.getWidth() < i2) && (!z2 || iArr[0] > width)) {
            androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
            dVar.p(c3152e.h4().f);
            dVar.t(c3152e.h4().q.getId(), 6, 0, 6, 0);
            dVar.t(c3152e.h4().q.getId(), 7, 0, 7, 0);
            dVar.i(c3152e.h4().f);
            return;
        }
        androidx.constraintlayout.widget.d dVar2 = new androidx.constraintlayout.widget.d();
        dVar2.p(c3152e.h4().f);
        dVar2.t(c3152e.h4().q.getId(), 6, c3152e.h4().j.getId(), 7, 0);
        if (z) {
            dVar2.t(c3152e.h4().q.getId(), 7, i3, 6, 0);
        } else {
            dVar2.t(c3152e.h4().q.getId(), 7, 0, 7, 0);
        }
        dVar2.i(c3152e.h4().f);
    }

    public static final void h5(Function1 function1, View view) {
        Intrinsics.g(view);
        function1.invoke(view);
    }

    private final int l4() {
        ConstraintLayout constraintLayout = h4().f;
        Intrinsics.i(constraintLayout, "headerContainer");
        if (constraintLayout.getVisibility() == 0) {
            return k4();
        }
        return 0;
    }

    public static final void l5(Function1 function1, View view) {
        Intrinsics.g(view);
        function1.invoke(view);
    }

    public static final void m5(Function1 function1, View view) {
        Intrinsics.g(view);
        function1.invoke(view);
    }

    public static final int s4(C3152E c3152e) {
        return c3152e.getResources().getDimensionPixelSize(k.c);
    }

    public static final void v4(C3152E c3152e, List list, boolean z, TabLayout.g gVar, int i) {
        Intrinsics.j(gVar, "tab");
        nr.i iVarD = nr.i.d(LayoutInflater.from(c3152e.getContext()), null, false);
        gVar.q(iVarD.getRoot());
        iVarD.c.setText(((TabItem) list.get(i)).getTitle());
        AppCompatImageView appCompatImageView = iVarD.b;
        Intrinsics.i(appCompatImageView, "imgRedDot");
        appCompatImageView.setVisibility(((TabItem) list.get(i)).getIsBadgeVisible() ? 0 : 8);
        if (z) {
            iVarD.c.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{D2.b.getColor(c3152e.requireContext(), j.h1), D2.b.getColor(c3152e.requireContext(), j.J0)}));
        } else {
            TextView textView = iVarD.c;
            int[][] iArr = {new int[]{R.attr.state_selected}, new int[0]};
            Context contextRequireContext = c3152e.requireContext();
            Intrinsics.i(contextRequireContext, "requireContext(...)");
            int iB = S2.b.b(contextRequireContext, j.l0, c3152e.getColorModeDelegate().getColorMode());
            Context contextRequireContext2 = c3152e.requireContext();
            Intrinsics.i(contextRequireContext2, "requireContext(...)");
            textView.setTextColor(new ColorStateList(iArr, new int[]{iB, S2.b.b(contextRequireContext2, j.i0, c3152e.getColorModeDelegate().getColorMode())}));
        }
        if (i == 0) {
            TextView textView2 = iVarD.c;
            Intrinsics.i(textView2, "txtTitle");
            s50.c.d(textView2, 1);
        }
    }

    public static final void w4(TabLayout tabLayout, int i) {
        View childAt = tabLayout.getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = viewGroup.getChildAt(i2);
                if (i2 == 0) {
                    ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMarginStart((int) (16 * Resources.getSystem().getDisplayMetrics().density));
                    if (i == 2) {
                        marginLayoutParams.setMarginEnd((int) (12 * Resources.getSystem().getDisplayMetrics().density));
                    }
                    childAt2.setLayoutParams(marginLayoutParams);
                } else if (i2 >= viewGroup.getChildCount() - 1) {
                    ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.setMarginEnd((int) (16 * Resources.getSystem().getDisplayMetrics().density));
                    childAt2.setLayoutParams(marginLayoutParams2);
                } else if (i != 2) {
                    continue;
                } else {
                    ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.setMarginEnd((int) (12 * Resources.getSystem().getDisplayMetrics().density));
                    childAt2.setLayoutParams(marginLayoutParams3);
                }
            }
        }
    }

    public static final C3159G y5(C3152E c3152e) {
        return (C3159G) new l0(c3152e).a(C3159G.class);
    }

    public final boolean A4() {
        ConstraintLayout constraintLayout = h4().d;
        Intrinsics.i(constraintLayout, "emptyContainer");
        return constraintLayout.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: B4, reason: from getter */
    public boolean getIsTranslucentMode() {
        return this.isTranslucentMode;
    }

    public final void E4(Function2<? super ry0.M, ? super Continuation<? super Unit>, ? extends Object> block) {
        B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new M(block, null), 3, (Object) null);
    }

    public void F4(boolean z) {
        this.isBlurMode = z;
    }

    public void G4(boolean isVisible) {
        FrameLayout frameLayout = h4().b;
        Intrinsics.i(frameLayout, "bottomContainer");
        frameLayout.setVisibility(isVisible ? 0 : 8);
    }

    public final void H4(View bottomSheet, float slideOffset) {
        FrameLayout frameLayout = h4().b;
        Intrinsics.i(frameLayout, "bottomContainer");
        if (frameLayout.getVisibility() == 0) {
            h4().b.setTranslationY(b4(bottomSheet, Float.valueOf(slideOffset)));
        }
    }

    public void J4(int height) {
        r4().b2(height);
    }

    public void K4(int height) {
        FrameLayout frameLayout = h4().c;
        Intrinsics.i(frameLayout, "contentContainer");
        ConstraintLayout.b layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar = layoutParams;
        bVar.Q = height;
        frameLayout.setLayoutParams(bVar);
    }

    public void L4(boolean isVisible) {
        FrameLayout frameLayout = h4().c;
        Intrinsics.i(frameLayout, "contentContainer");
        frameLayout.setVisibility(isVisible ? 0 : 8);
    }

    public void M4(View contentView) {
        Intrinsics.j(contentView, "contentView");
        h4().c.addView(contentView);
        r4().b2(getIsContentWrap() ? -2 : 0);
    }

    public void N4(boolean z) {
        this.isContentWrap = z;
    }

    public void O4(boolean isVisible) {
        Function1<Integer, Unit> function1N4;
        if (isVisible) {
            Function0<Integer> function0P4 = p4();
            int iIntValue = function0P4 != null ? ((Number) function0P4.invoke()).intValue() : 0;
            r50.i iVar = r50.i.a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
            if (iIntValue > iVar.i(fragmentActivityRequireActivity)) {
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.i(fragmentActivityRequireActivity2, "requireActivity(...)");
                iIntValue = r50.i.g(iVar, fragmentActivityRequireActivity2, false, 2, (Object) null);
            }
            int iI4 = (iIntValue - i4()) - l4();
            r4().c2(iI4);
            Function1<Integer, Unit> function1N42 = n4();
            if (function1N42 != null) {
                function1N42.invoke(Integer.valueOf(iI4 + l4()));
            }
        } else {
            ConstraintLayout constraintLayout = h4().d;
            Intrinsics.i(constraintLayout, "emptyContainer");
            if (constraintLayout.getVisibility() == 0 && (function1N4 = n4()) != null) {
                function1N4.invoke(-1);
            }
        }
        ConstraintLayout constraintLayout2 = h4().d;
        Intrinsics.i(constraintLayout2, "emptyContainer");
        constraintLayout2.setVisibility(isVisible ? 0 : 8);
    }

    public final void P3() {
        ConstraintLayout constraintLayout = h4().f;
        CharSequence text = h4().t.getText();
        CharSequence text2 = h4().s.getText();
        StringBuilder sb = new StringBuilder();
        sb.append((Object) text);
        sb.append((Object) text2);
        constraintLayout.setContentDescription(sb.toString());
        h4().f.setAccessibilityHeading(true);
    }

    public void P4(String text) {
        Intrinsics.j(text, "text");
        h4().e.setDescriptionText(text);
    }

    public final Drawable Q3(Drawable drawable, int tintColor) {
        if (drawable == null) {
            return new ShapeDrawable();
        }
        Drawable drawableR = H2.a.r(drawable);
        Intrinsics.i(drawableR, "wrap(...)");
        H2.a.n(drawableR.mutate(), tintColor);
        return drawableR;
    }

    public void Q4(boolean isVisible) {
        TdEmptyView.L(h4().e, isVisible, null, 2, null);
    }

    public void R4(String description, Function1<? super View, Unit> onClickListener) {
        Intrinsics.j(description, "description");
        Intrinsics.j(onClickListener, "onClickListener");
        h4().e.setDescriptionText(description);
        h4().e.J(true, onClickListener);
    }

    public final Drawable S3(Drawable drawable, ColorStateList colorStateList) {
        if (drawable == null) {
            return new ShapeDrawable();
        }
        Drawable drawableR = H2.a.r(drawable);
        Intrinsics.i(drawableR, "wrap(...)");
        H2.a.o(drawableR.mutate(), colorStateList);
        return drawableR;
    }

    public void S4(String text) {
        Intrinsics.j(text, "text");
        Function0<Integer> function0P4 = p4();
        if ((function0P4 != null ? ((Number) function0P4.invoke()).intValue() : 0) <= getResources().getDimensionPixelSize(k.f)) {
            h4().e.setTitleText(text);
        }
    }

    public void T3(Function0<? extends View> viewSupplier) {
        Intrinsics.j(viewSupplier, "viewSupplier");
        h4().b.removeAllViews();
        h4().b.setVisibility(4);
        h4().b.addView((View) viewSupplier.invoke());
        h4().b.post(new Runnable() { // from class: rr.s
            @Override // java.lang.Runnable
            public final void run() {
                C3152E.U3(this.C);
            }
        });
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void T4(boolean isVisible) {
        ConstraintLayout constraintLayout = h4().e;
        Intrinsics.i(constraintLayout, "emptyView");
        constraintLayout.setVisibility(isVisible ? 0 : 8);
    }

    public void U4(boolean isVisible) {
        ConstraintLayout constraintLayout = h4().f;
        Intrinsics.i(constraintLayout, "headerContainer");
        constraintLayout.setVisibility(isVisible ? 0 : 8);
        f4();
    }

    public void V4(Function1<? super Integer, Unit> function1) {
        this.onEmptyViewVisible = function1;
    }

    public final RecyclerView W3() {
        h hVarC = h.c(LayoutInflater.from(getContext()), h4().c, true);
        this.recyclerViewBinding = hVarC;
        RecyclerView recyclerView = hVarC.b;
        Intrinsics.i(recyclerView, "rcv");
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), ((TdBottomSheetItemUiState) r4().getUiState().getValue()).getWindowInsets().d);
        RecyclerView recyclerView2 = hVarC.b;
        Intrinsics.i(recyclerView2, "rcv");
        return recyclerView2;
    }

    public void W4(Function0<Unit> function0) {
        this.onViewCreated = function0;
    }

    public final void X3(Function0<? extends View> viewSupplier) {
        Intrinsics.j(viewSupplier, "viewSupplier");
        View view = (View) viewSupplier.invoke();
        h4().r.removeAllViews();
        h4().r.addView(view);
        if (getIsBlurMode() || getIsTranslucentMode()) {
            view.setBackgroundColor(-16777216);
            Q3(view.getBackground(), c50.b.b(D2.b.getColor(requireContext(), j.h1), 16));
        }
    }

    public void X4(Function0<Integer> function0) {
        this.peekHeightSupplier = function0;
    }

    public final ViewPager2 Y3() {
        l lVarC = l.c(LayoutInflater.from(getContext()), h4().c, true);
        this.pagerBinding = lVarC;
        ViewPager2 viewPager2 = lVarC.b;
        Intrinsics.i(viewPager2, "pager");
        return viewPager2;
    }

    public void Y4(int height) {
        r4().d2(height);
    }

    public void Z4(boolean isVisible, boolean isTranslucentMode) {
        Function1<Integer, Unit> function1N4;
        if (isVisible) {
            Function0<Integer> function0P4 = p4();
            int iIntValue = ((function0P4 != null ? ((Number) function0P4.invoke()).intValue() : 0) - i4()) - l4();
            r4().d2(iIntValue);
            Function1<Integer, Unit> function1N42 = n4();
            if (function1N42 != null) {
                function1N42.invoke(Integer.valueOf(iIntValue + l4()));
            }
        } else {
            ConstraintLayout constraintLayout = h4().k;
            Intrinsics.i(constraintLayout, "progressContainer");
            if (constraintLayout.getVisibility() == 0 && (function1N4 = n4()) != null) {
                function1N4.invoke(-1);
            }
        }
        ConstraintLayout constraintLayout2 = h4().k;
        Intrinsics.i(constraintLayout2, "progressContainer");
        constraintLayout2.setVisibility(isVisible ? 0 : 8);
    }

    public final void a4(int rule) {
        r4().a2(rule == 0);
    }

    public void a5(Function0<Float> function0) {
        this.slideOffsetSupplier = function0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[PHI: r10
      0x0034: PHI (r10v8 'slideOffset' java.lang.Float) = (r10v0 'slideOffset' java.lang.Float), (r10v3 'slideOffset' java.lang.Float) binds: [B:10:0x0032, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float b4(android.view.View r9, java.lang.Float r10) {
        /*
            r8 = this;
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            rr.G r2 = r8.r4()
            uy0.Q r2 = r2.getUiState()
            java.lang.Object r2 = r2.getValue()
            rr.F r2 = (ry0.TdBottomSheetItemUiState) r2
            G2.b r2 = r2.getWindowInsets()
            int r2 = r2.d
            kotlin.jvm.functions.Function0 r3 = r8.p4()
            r4 = 0
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            goto L2f
        L2e:
            r3 = r4
        L2f:
            int r5 = r3 + r2
            r6 = 0
            if (r10 == 0) goto L39
        L34:
            float r10 = r10.floatValue()
            goto L4b
        L39:
            kotlin.jvm.functions.Function0 r10 = r8.q4()
            if (r10 == 0) goto L46
            java.lang.Object r10 = r10.invoke()
            java.lang.Float r10 = (java.lang.Float) r10
            goto L47
        L46:
            r10 = r6
        L47:
            if (r10 == 0) goto L4a
            goto L34
        L4a:
            r10 = r1
        L4b:
            r50.i r7 = r50.i.a
            int r0 = r7.i(r0)
            if (r5 <= r0) goto L63
            androidx.fragment.app.FragmentActivity r0 = r8.requireActivity()
            java.lang.String r3 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.i(r0, r3)
            r3 = 2
            int r0 = r50.i.g(r7, r0, r4, r3, r6)
        L61:
            int r0 = r0 + r2
            goto La2
        L63:
            if (r3 >= 0) goto L76
            nr.o r0 = r8.h4()
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            int r0 = r0.getMeasuredHeight()
            int r2 = r8.i4()
            goto L61
        L76:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 != 0) goto L8d
            nr.o r0 = r8.h4()
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            int r0 = r0.getMeasuredHeight()
            int r2 = r8.i4()
            goto L61
        L8d:
            nr.o r0 = r8.h4()
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            int r0 = r0.getMeasuredHeight()
            int r2 = r8.i4()
            int r0 = r0 + r2
            int r0 = java.lang.Math.min(r5, r0)
        La2:
            nr.o r2 = r8.h4()
            android.widget.FrameLayout r2 = r2.b
            int r2 = r2.getHeight()
            int r2 = r0 - r2
            int r8 = r8.i4()
            int r2 = r2 - r8
            if (r9 == 0) goto Lc4
            int r8 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r8 > 0) goto Lba
            goto Lc4
        Lba:
            float r8 = (float) r2
            int r9 = r9.getHeight()
            int r9 = r9 - r0
            float r9 = (float) r9
            float r9 = r9 * r10
            float r8 = r8 + r9
            return r8
        Lc4:
            float r8 = (float) r2
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3152E.b4(android.view.View, java.lang.Float):float");
    }

    public void b5(boolean isVisible) {
        FrameLayout frameLayout = h4().p;
        Intrinsics.i(frameLayout, "tabContainer");
        frameLayout.setVisibility(isVisible ? 0 : 8);
    }

    public void c5(String title) {
        int color;
        Intrinsics.j(title, "title");
        h4().t.setText(title);
        ThemeTextView themeTextView = h4().t;
        if (getIsBlurMode() || getIsTranslucentMode()) {
            color = D2.b.getColor(requireContext(), j.h1);
        } else {
            Context contextRequireContext = requireContext();
            Intrinsics.i(contextRequireContext, "requireContext(...)");
            color = S2.b.b(contextRequireContext, j.l0, getColorModeDelegate().getColorMode());
        }
        themeTextView.setTextColor(color);
        P3();
        f4();
    }

    public void d4() {
        h4().c.removeAllViews();
    }

    public void d5(int count) {
        e5(String.valueOf(count));
    }

    public void e4() {
        h4().b.setTranslationY(c4(this, null, null, 3, null));
    }

    public void e5(String count) {
        Intrinsics.j(count, "count");
        h4().s.setText(count);
        ThemeTextView themeTextView = h4().s;
        int i = a.a[getColorModeDelegate().getColorMode().ordinal()];
        themeTextView.setTextColorResource(i != 1 ? i != 2 ? j.P : j.o1 : j.B0);
        f5(true);
        P3();
        f4();
    }

    public final void f4() {
        h4().f.post(new Runnable() { // from class: rr.z
            @Override // java.lang.Runnable
            public final void run() {
                C3152E.g4(this.C);
            }
        });
    }

    public void f5(boolean isVisible) {
        ThemeTextView themeTextView = h4().s;
        Intrinsics.i(themeTextView, "txtCount");
        themeTextView.setVisibility(isVisible ? 0 : 8);
        f4();
    }

    public void g5(int iconRes, final Function1<? super View, Unit> onClickListener) {
        int color;
        Intrinsics.j(onClickListener, "onClickListener");
        FrameLayout frameLayout = h4().j;
        Intrinsics.i(frameLayout, "leftButtonContainer");
        frameLayout.setVisibility(0);
        AppCompatImageButton appCompatImageButton = h4().g;
        appCompatImageButton.setImageResource(iconRes);
        Drawable drawable = appCompatImageButton.getDrawable();
        if (getIsBlurMode() || getIsTranslucentMode()) {
            color = D2.b.getColor(requireContext(), j.h1);
        } else {
            Context contextRequireContext = requireContext();
            Intrinsics.i(contextRequireContext, "requireContext(...)");
            color = S2.b.b(contextRequireContext, j.l0, getColorModeDelegate().getColorMode());
        }
        Q3(drawable, color);
        h4().j.setOnClickListener(new View.OnClickListener() { // from class: rr.A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3152E.h5(onClickListener, view);
            }
        });
        f4();
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return this.colorModeDelegate;
    }

    public final o h4() {
        return (o) this.binding.getValue();
    }

    public final int i4() {
        return ((Number) this.handleContainerHeight.getValue()).intValue();
    }

    public void i5(boolean isVisible) {
        FrameLayout frameLayout = h4().j;
        Intrinsics.i(frameLayout, "leftButtonContainer");
        frameLayout.setVisibility(isVisible ? 0 : 8);
        f4();
    }

    public void j5(int iconRes, final Function1<? super View, Unit> onClickListener) {
        int i;
        Intrinsics.j(onClickListener, "onClickListener");
        ConstraintLayout constraintLayout = h4().n;
        Intrinsics.i(constraintLayout, "rightButtonContainer1");
        constraintLayout.setVisibility(0);
        ConstraintLayout constraintLayout2 = h4().o;
        Intrinsics.i(constraintLayout2, "rightButtonTextContainer");
        constraintLayout2.setVisibility(8);
        AppCompatImageButton appCompatImageButton = h4().h;
        Intrinsics.i(appCompatImageButton, "imgTitleRight");
        appCompatImageButton.setVisibility(0);
        h4().h.setImportantForAccessibility(2);
        h4().h.setImageResource(iconRes);
        AppCompatImageButton appCompatImageButton2 = h4().h;
        if (getIsBlurMode() || getIsTranslucentMode()) {
            Q3(appCompatImageButton2.getDrawable(), D2.b.getColor(requireContext(), j.h1));
        } else {
            int i2 = a.a[getColorModeDelegate().getColorMode().ordinal()];
            if (i2 == 1) {
                i = j.n2;
            } else if (i2 == 2) {
                i = j.o2;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = j.m2;
            }
            S3(appCompatImageButton2.getDrawable(), D2.b.getColorStateList(requireContext(), i));
        }
        h4().n.setOnClickListener(new View.OnClickListener() { // from class: rr.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3152E.l5(onClickListener, view);
            }
        });
        f4();
    }

    public final int k4() {
        return h4().f.getHeight() != 0 ? h4().f.getHeight() : getResources().getDimensionPixelSize(k.d);
    }

    public void k5(String text, final Function1<? super View, Unit> onClickListener) {
        int i;
        Intrinsics.j(text, "text");
        Intrinsics.j(onClickListener, "onClickListener");
        ConstraintLayout constraintLayout = h4().n;
        Intrinsics.i(constraintLayout, "rightButtonContainer1");
        constraintLayout.setVisibility(0);
        ConstraintLayout constraintLayout2 = h4().o;
        Intrinsics.i(constraintLayout2, "rightButtonTextContainer");
        constraintLayout2.setVisibility(0);
        AppCompatImageButton appCompatImageButton = h4().h;
        Intrinsics.i(appCompatImageButton, "imgTitleRight");
        appCompatImageButton.setVisibility(8);
        h4().v.setText(text);
        if (getIsBlurMode() || getIsTranslucentMode()) {
            h4().v.setTextColor(D2.b.getColor(requireContext(), j.h1));
        } else {
            int i2 = a.a[getColorModeDelegate().getColorMode().ordinal()];
            if (i2 == 1) {
                i = j.n2;
            } else if (i2 == 2) {
                i = j.o2;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = j.m2;
            }
            h4().v.setTextColor(D2.b.getColorStateList(requireContext(), i));
        }
        h4().n.setOnClickListener(new View.OnClickListener() { // from class: rr.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3152E.m5(onClickListener, view);
            }
        });
        f4();
    }

    public Function0<Unit> m4() {
        return this.onClickLeftButton;
    }

    public Function1<Integer, Unit> n4() {
        return this.onEmptyViewVisible;
    }

    public void n5(String description) {
        Intrinsics.j(description, "description");
        h4().n.setContentDescription(description);
        P40.a aVar = P40.a.a;
        ConstraintLayout constraintLayout = h4().n;
        Intrinsics.i(constraintLayout, "rightButtonContainer1");
        P40.a.p(aVar, constraintLayout, (String) null, 2, (Object) null);
    }

    public Function0<Unit> o4() {
        return this.onViewCreated;
    }

    public final void o5(boolean isEnabled) {
        h4().n.setEnabled(isEnabled);
        f4();
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            AbstractC3096b colorModeDelegate = getColorModeDelegate();
            ColorMode colorMode = (ColorMode) arguments.getParcelable("colorMode");
            if (colorMode == null) {
                colorMode = ColorMode.DayNight;
            }
            colorModeDelegate.updateColorMode(colorMode, false);
            s5(arguments.getBoolean("isTranslucentMode", false));
            F4(arguments.getBoolean("isBlurMode", false));
            N4(arguments.getBoolean("isContentWrap", false));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.j(inflater, "inflater");
        if (getIsTranslucentMode() || getIsBlurMode()) {
            r5();
        } else {
            I4(getColorModeDelegate().getColorMode());
        }
        ConstraintLayout root = h4().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        return root;
    }

    @SuppressLint({"RestrictedApi"})
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Function0<Unit> function0O4 = o4();
        if (function0O4 != null) {
            function0O4.invoke();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("title");
            if (string != null) {
                c5(string);
            }
            Integer numValueOf = Integer.valueOf(arguments.getInt("leftButton", 0));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                g5(numValueOf.intValue(), new Function1() { // from class: rr.r
                    public final Object invoke(Object obj) {
                        return C3152E.C4(this.C, (View) obj);
                    }
                });
            }
            Integer numValueOf2 = Integer.valueOf(arguments.getInt("leftButtonDescription", 0));
            Integer num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
            if (num != null) {
                int iIntValue = num.intValue();
                h4().g.setImportantForAccessibility(4);
                h4().j.setContentDescription(getString(iIntValue));
            }
            this.isTest = arguments.getBoolean("isTest");
        }
        P3();
        if (this.isTest) {
            t4();
        }
        i0.H0(view, new S2.O() { // from class: rr.v
            public final L0 a(View view2, L0 l0) {
                return C3152E.D4(this.C, view2, l0);
            }
        });
        t5();
        v5();
        u5();
    }

    public Function0<Integer> p4() {
        return this.peekHeightSupplier;
    }

    public void p5(boolean isVisible) {
        ConstraintLayout constraintLayout = h4().n;
        Intrinsics.i(constraintLayout, "rightButtonContainer1");
        constraintLayout.setVisibility(isVisible ? 0 : 8);
        f4();
    }

    public Function0<Float> q4() {
        return this.slideOffsetSupplier;
    }

    public void q5(boolean isEnabled) {
        h4().n.setEnabled(isEnabled);
        h4().v.setEnabled(isEnabled);
        h4().h.setEnabled(isEnabled);
        f4();
    }

    public final C3159G r4() {
        return (C3159G) this.viewModel.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r5() {
        s5(true);
        o oVarH4 = h4();
        ConstraintLayout root = oVarH4.getRoot();
        int i = j.B2;
        root.setBackgroundResource(i);
        oVarH4.c.setBackgroundResource(i);
        oVarH4.d.setBackgroundResource(i);
        oVarH4.e.setBackgroundResource(i);
        ThemeTextView themeTextView = oVarH4.t;
        int i2 = j.h1;
        themeTextView.setTextColorResource(i2);
        oVarH4.u.setTextColor(D2.b.getColor(requireContext(), i2));
        oVarH4.v.setTextColor(D2.b.getColor(requireContext(), i2));
        Q3(oVarH4.g.getDrawable(), D2.b.getColor(requireContext(), i2));
        Q3(oVarH4.h.getDrawable(), D2.b.getColor(requireContext(), i2));
        Q3(oVarH4.i.getDrawable(), D2.b.getColor(requireContext(), i2));
    }

    public void s5(boolean z) {
        this.isTranslucentMode = z;
    }

    public final void t4() {
        U4(true);
        c5("테스트");
        O4(true);
        T4(true);
    }

    public final void t5() {
        E4(new C3153g(null));
        E4(new C3154h(null));
    }

    public TabLayout u4(final List<TabItem> tabList, final int tabGravity, ViewPager2 pager, final boolean isTranslucentMode, TabLayout.d onTabSelectedListener) {
        final TabLayout root;
        Intrinsics.j(tabList, "tabList");
        Intrinsics.j(pager, "pager");
        b5(true);
        h4().p.removeAllViews();
        if (tabGravity == 2) {
            root = nr.k.c(LayoutInflater.from(getContext()), null, false).getRoot();
            h4().p.addView((View) root, 0);
            root.setTabMode(0);
            root.setTabGravity(2);
        } else {
            TabLayout root2 = nr.j.c(LayoutInflater.from(getContext()), null, false).getRoot();
            h4().p.addView((View) root2, 0);
            root2.setTabMode(1);
            root2.setTabGravity(0);
            root = root2;
        }
        if (isTranslucentMode) {
            int[][] iArr = {new int[]{R.attr.state_focused}, new int[]{R.attr.state_selected}, new int[0]};
            Context contextRequireContext = requireContext();
            int i = j.h1;
            root.setTabTextColors(new ColorStateList(iArr, new int[]{D2.b.getColor(contextRequireContext, i), D2.b.getColor(requireContext(), i), D2.b.getColor(requireContext(), j.J0)}));
            root.setBackgroundResource(j.B2);
        } else {
            int[][] iArr2 = {new int[]{R.attr.state_focused}, new int[]{R.attr.state_selected}, new int[0]};
            Context contextRequireContext2 = requireContext();
            Intrinsics.i(contextRequireContext2, "requireContext(...)");
            int i2 = j.l0;
            int iB = S2.b.b(contextRequireContext2, i2, getColorModeDelegate().getColorMode());
            Context contextRequireContext3 = requireContext();
            Intrinsics.i(contextRequireContext3, "requireContext(...)");
            int iB2 = S2.b.b(contextRequireContext3, i2, getColorModeDelegate().getColorMode());
            Context contextRequireContext4 = requireContext();
            Intrinsics.i(contextRequireContext4, "requireContext(...)");
            root.setTabTextColors(new ColorStateList(iArr2, new int[]{iB, iB2, S2.b.b(contextRequireContext4, j.i0, getColorModeDelegate().getColorMode())}));
            Context contextRequireContext5 = requireContext();
            Intrinsics.i(contextRequireContext5, "requireContext(...)");
            root.setBackgroundColor(S2.b.b(contextRequireContext5, j.v0, getColorModeDelegate().getColorMode()));
        }
        new com.google.android.material.tabs.b(root, pager, new b.b() { // from class: rr.C
            public final void a(TabLayout.g gVar, int i3) {
                C3152E.v4(this.a, tabList, isTranslucentMode, gVar, i3);
            }
        }).a();
        if (root.isAttachedToWindow()) {
            Intrinsics.h(root, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
            for (View view : o0.b(root)) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = 0;
                view.setLayoutParams(layoutParams);
            }
        } else {
            root.addOnAttachStateChangeListener(new d(root));
        }
        if (isTranslucentMode) {
            root.setSelectedTabIndicatorColor(D2.b.getColor(requireContext(), j.h1));
        } else {
            Context contextRequireContext6 = requireContext();
            Intrinsics.i(contextRequireContext6, "requireContext(...)");
            root.setSelectedTabIndicatorColor(S2.b.b(contextRequireContext6, j.l0, getColorModeDelegate().getColorMode()));
        }
        if (onTabSelectedListener != null) {
            root.h(onTabSelectedListener);
        }
        root.h(new e());
        root.post(new Runnable() { // from class: rr.D
            @Override // java.lang.Runnable
            public final void run() {
                C3152E.w4(root, tabGravity);
            }
        });
        return root;
    }

    public final void u5() {
        E4(new C3155i(null));
        E4(new C3156j(null));
    }

    public final void v5() {
        E4(new C3157k(null));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void w5(View bottomSheet, int bottomSheetPeekHeight) {
        Intrinsics.j(bottomSheet, "bottomSheet");
        r50.i iVar = r50.i.a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
        if (r50.i.g(iVar, fragmentActivityRequireActivity, false, 2, (Object) null) - bottomSheet.getTop() > getResources().getDimensionPixelSize(k.g)) {
            h4().e.setTranslationY(-((bottomSheetPeekHeight - r0) / 2.0f));
        }
    }

    /* JADX INFO: renamed from: x4, reason: from getter */
    public boolean getIsBlurMode() {
        return this.isBlurMode;
    }

    public void x5(int position, boolean isVisible) {
        Object next;
        TabLayout.g gVarC;
        View viewF;
        FrameLayout frameLayout = h4().p;
        Intrinsics.i(frameLayout, "tabContainer");
        Iterator it = o0.b(frameLayout).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((View) next) instanceof TabLayout) {
                    break;
                }
            }
        }
        TabLayout tabLayout = (View) next;
        if (tabLayout == null || (gVarC = tabLayout.C(position)) == null || (viewF = gVarC.f()) == null) {
            return;
        }
        AppCompatImageView appCompatImageView = nr.i.a(viewF).b;
        Intrinsics.i(appCompatImageView, "imgRedDot");
        appCompatImageView.setVisibility(isVisible ? 0 : 8);
    }

    public final boolean y4() {
        FrameLayout frameLayout = h4().b;
        Intrinsics.i(frameLayout, "bottomContainer");
        return frameLayout.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: z4, reason: from getter */
    public boolean getIsContentWrap() {
        return this.isContentWrap;
    }

    /* JADX INFO: renamed from: rr.E$c */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"rr/E$c", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC3097c {
        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
        }
    }

    /* JADX INFO: renamed from: rr.E$d */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"rr/E$d", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View C;

        public d(View view) {
            this.C = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.C.removeOnAttachStateChangeListener(this);
            Intrinsics.h(view, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
            for (View view2 : o0.b((TabLayout) view)) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = 0;
                view2.setLayoutParams(layoutParams);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: rr.E$e */
    /* JADX INFO: compiled from: TdBottomSheetItemFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"rr/E$e", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "", "G", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "w2", "Q2", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements TabLayout.d {
        public void G(TabLayout.g tab) {
            View viewF;
            if (tab == null || (viewF = tab.f()) == null) {
                return;
            }
            TextView textView = nr.i.a(viewF).c;
            Intrinsics.i(textView, "txtTitle");
            s50.c.d(textView, 1);
        }

        public void w2(TabLayout.g tab) {
            View viewF;
            if (tab == null || (viewF = tab.f()) == null) {
                return;
            }
            TextView textView = nr.i.a(viewF).c;
            Intrinsics.i(textView, "txtTitle");
            s50.c.d(textView, 0);
        }

        public void Q2(TabLayout.g tab) {
        }
    }
}
