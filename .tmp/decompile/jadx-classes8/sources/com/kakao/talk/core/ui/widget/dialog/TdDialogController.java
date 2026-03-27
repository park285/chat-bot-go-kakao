package com.kakao.talk.core.ui.widget.dialog;

import Br.C0544j;
import S2.i0;
import S2.m;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.TdTextField;
import com.kakao.talk.core.ui.widget.dialog.TdDialogController;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.C3004b;
import nr.C3005c;
import nr.C3007e;
import nr.p;
import nr.q;
import nr.r;
import nr.t;
import ry0.AbstractC3096b;
import ry0.C3227E;
import ry0.InterfaceC3098d;
import ry0.InterfaceC3250n;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.X;
import ry0.d0;

/* JADX INFO: compiled from: TdDialogController.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0006\u007f\u008b\u0002}\u0081\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ'\u0010%\u001a\u00020\u00142\u0016\u0010$\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010#0\"\"\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010*JA\u00101\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010#2\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013H\u0002¢\u0006\u0004\b1\u00102J9\u00104\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010#2\u001e\b\u0002\u00100\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\n\u0018\u000103H\u0002¢\u0006\u0004\b4\u00105J9\u00106\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010#2\u001e\b\u0002\u00100\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\n\u0018\u000103H\u0002¢\u0006\u0004\b6\u00105J9\u00107\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010#2\u001e\b\u0002\u00100\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\n\u0018\u000103H\u0002¢\u0006\u0004\b7\u00105J\u001d\u0010:\u001a\u00020\n2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\n08H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\n2\u0006\u00109\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010\fJ\r\u0010D\u001a\u00020\n¢\u0006\u0004\bD\u0010\fJ\r\u0010E\u001a\u00020\n¢\u0006\u0004\bE\u0010\fJ\u0017\u0010G\u001a\u0004\u0018\u00010,2\u0006\u0010F\u001a\u00020\u0014¢\u0006\u0004\bG\u0010HJ\u0015\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\n2\b\u0010M\u001a\u0004\u0018\u00010#¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\n¢\u0006\u0004\bP\u0010\fJ\u0017\u0010R\u001a\u00020\n2\b\u0010Q\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\n2\b\u0010T\u001a\u0004\u0018\u00010#¢\u0006\u0004\bU\u0010OJ\u0017\u0010W\u001a\u00020\n2\b\u0010V\u001a\u0004\u0018\u00010#¢\u0006\u0004\bW\u0010OJ\u0017\u0010Y\u001a\u00020\n2\b\u0010X\u001a\u0004\u0018\u00010#¢\u0006\u0004\bY\u0010OJ\u0017\u0010\\\u001a\u00020\n2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J!\u0010_\u001a\u00020\n2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020I0^¢\u0006\u0004\b_\u0010`J\u001d\u0010c\u001a\u00020\n2\u0006\u0010a\u001a\u00020\u00142\u0006\u0010b\u001a\u00020I¢\u0006\u0004\bc\u0010dJ\u001d\u0010f\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u001e¢\u0006\u0004\bh\u0010SJ\u0015\u0010i\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u001e¢\u0006\u0004\bi\u0010SJ\u0015\u0010j\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u001e¢\u0006\u0004\bj\u0010SJ\u0015\u0010l\u001a\u00020\n2\u0006\u0010k\u001a\u00020\u0014¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\n¢\u0006\u0004\bn\u0010\fJ\u0017\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020\u0014H\u0007¢\u0006\u0004\bp\u0010mJ\u001f\u0010s\u001a\u00020\n2\u0006\u0010q\u001a\u00020\u00142\b\b\u0002\u0010r\u001a\u00020I¢\u0006\u0004\bs\u0010dJ\u0015\u0010u\u001a\u00020\n2\u0006\u0010/\u001a\u00020t¢\u0006\u0004\bu\u0010vJ\u0015\u0010x\u001a\u00020\n2\u0006\u0010w\u001a\u00020I¢\u0006\u0004\bx\u0010LJ\u0015\u0010z\u001a\u00020\n2\u0006\u0010y\u001a\u00020I¢\u0006\u0004\bz\u0010LJ\r\u0010{\u001a\u00020\n¢\u0006\u0004\b{\u0010\fJ\r\u0010|\u001a\u00020\n¢\u0006\u0004\b|\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R \u0010\u0092\u0001\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u0012\u0005\b\u0091\u0001\u0010\fR\u001a\u0010M\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010T\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0094\u0001R\u001a\u0010V\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0094\u0001R\u001a\u0010X\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0094\u0001R\u001b\u0010\u0099\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0094\u0001R'\u0010\u009c\u0001\u001a\u0010\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009f\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010¡\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u009e\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u0094\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u0094\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0094\u0001R'\u0010©\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u009b\u0001R'\u0010«\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010\u009b\u0001R'\u0010\u00ad\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u009b\u0001R\u001c\u0010±\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001c\u0010µ\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001b\u0010¸\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001c\u0010¼\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\"\u0010À\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u000f\n\u0006\b½\u0001\u0010¾\u0001\u0012\u0005\b¿\u0001\u0010\fR\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010»\u0001R\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ä\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Ä\u0001R\u0019\u0010Ë\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010\u009e\u0001R#\u0010Ð\u0001\u001a\u0005\u0018\u00010Ì\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u000f\n\u0006\bÍ\u0001\u0010Î\u0001\u0012\u0005\bÏ\u0001\u0010\fR\u0019\u0010Ò\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010\u009e\u0001R\u0019\u0010Ô\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010\u009e\u0001R5\u0010Ø\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030Ö\u0001\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010×\u0001R'\u0010Ú\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010\u009b\u0001R\u0019\u0010Ü\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010\u009e\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010\u0090\u0001R\u0019\u0010à\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010\u0090\u0001R\u001b\u0010ã\u0001\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001a\u0010å\u0001\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000f\u0010ä\u0001R\u0019\u0010ç\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010\u009e\u0001R\u0018\u0010è\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010\u009e\u0001R&\u0010ê\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020I\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b:\u0010é\u0001R\u0018\u0010ë\u0001\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b%\u0010\u009e\u0001R0\u0010ì\u0001\u001a\u00020I2\u0007\u0010ì\u0001\u001a\u00020I8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010\u009e\u0001\u001a\u0006\bí\u0001\u0010î\u0001\"\u0005\bï\u0001\u0010LR\u001a\u0010ð\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bG\u0010¾\u0001R\u001b\u0010ñ\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010¾\u0001R\u001b\u0010ó\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010¾\u0001R\u001a\u0010õ\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b!\u0010ô\u0001R&\u0010ö\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u009b\u0001R,\u0010ü\u0001\u001a\u0005\u0018\u00010÷\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010ø\u0001\u001a\u0006\bò\u0001\u0010ù\u0001\"\u0006\bú\u0001\u0010û\u0001R(\u0010\u0080\u0002\u001a\u00020I8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bý\u0001\u0010\u009e\u0001\u001a\u0006\bþ\u0001\u0010î\u0001\"\u0005\bÿ\u0001\u0010LR\u0018\u0010\u0081\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010\u0090\u0001R\u001a\u0010\u0083\u0002\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010\u0082\u0002R\u0017\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0019\u0010\u009e\u0001R\u001f\u0010\u0087\u0002\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u001c\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0019\u0010\u008a\u0002\u001a\u00030\u0088\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\r\u0010\u0089\u0002¨\u0006\u008c\u0002"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController;", "", "Landroid/content/Context;", "context", "Landroid/app/Dialog;", "dialog", "Landroid/view/Window;", "window", "<init>", "(Landroid/content/Context;Landroid/app/Dialog;Landroid/view/Window;)V", "", "c0", "()V", "f0", "X0", "O", "Z0", "Lsr/E;", "listAdapter", "Lkotlin/Function1;", "", "onClickListener", "l0", "(Lsr/E;Lkotlin/jvm/functions/Function1;)V", "h0", "d0", "g0", "b0", "e0", "Y", "Landroid/view/View;", "T", "()Landroid/view/View;", "X", "", "", "strings", "S", "([Ljava/lang/CharSequence;)I", "Landroid/widget/LinearLayout;", "parent", "v0", "(Landroid/widget/LinearLayout;)V", "w0", "Landroid/widget/Button;", "button", "id", "text", "listener", "q0", "(Landroid/widget/Button;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "K0", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function2;)V", "E0", "G0", "Lkotlin/Function0;", "callback", "R", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$b;", "Q", "(Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$b;)V", "Landroid/content/DialogInterface$OnKeyListener;", "onKeyListener", "I0", "(Landroid/content/DialogInterface$OnKeyListener;)V", "k0", "W0", "V0", "whichButton", "U", "(I)Landroid/widget/Button;", "", "titleA11yFocusOnInit", "R0", "(Z)V", "title", "Q0", "(Ljava/lang/CharSequence;)V", "T0", "view", "S0", "(Landroid/view/View;)V", "subtitle", "P0", "message", "D0", "subMessage", "O0", "Landroid/graphics/drawable/Drawable;", "drawable", "p0", "(Landroid/graphics/drawable/Drawable;)V", "Lkotlin/Pair;", "t0", "(Lkotlin/Pair;)V", "witch", "isEnabled", "s0", "(IZ)V", "visibility", "u0", "(II)V", "U0", "z0", "A0", "viewResId", "y0", "(I)V", "o0", "width", "C0", "progress", "isAnimate", "a1", "", "c1", "(Ljava/lang/String;)V", "isVisible", "N0", "isIndeterminate", "M0", "j0", "Y0", "a", "Landroid/content/Context;", "b", "Landroid/app/Dialog;", "c", "Landroid/view/Window;", "Lnr/p;", "d", "Lnr/p;", "binding", "Lnr/e;", "e", "Lnr/e;", "progressBinding", "Landroid/view/LayoutInflater;", "f", "Landroid/view/LayoutInflater;", "inflater", "g", "I", "getMaxWidth$annotations", "maxWidth", "h", "Ljava/lang/CharSequence;", "i", "j", "k", "l", "checkBoxMessage", "m", "Lkotlin/jvm/functions/Function1;", "onCheckChanged", "n", "Z", "isCheckBoxChecked", "o", "isCheckBoxForAgree", "p", "buttonPositiveText", "q", "buttonNegativeText", "r", "buttonNeutralText", "s", "positiveButtonClickListener", "t", "negativeButtonClickListener", "u", "neutralButtonClickListener", "Landroid/content/res/ColorStateList;", "v", "Landroid/content/res/ColorStateList;", "buttonTextColor", "Landroidx/recyclerview/widget/RecyclerView;", "w", "Landroidx/recyclerview/widget/RecyclerView;", "listView", "x", "Lsr/E;", "adapter", "Landroid/widget/TextView;", "y", "Landroid/widget/TextView;", "tvTitle", "z", "Landroid/view/View;", "getTitleImageView$annotations", "titleImageView", "A", "tvMessage", "B", "Landroid/widget/Button;", "buttonPositive", "C", "buttonNegative", "D", "buttonNeutral", "E", "isButtonsVertical", "Lqr/d;", "F", "Lqr/d;", "getMessageCustomizer$annotations", "messageCustomizer", "G", "isProgressVisible", "H", "isTextFieldVisible", "Lkotlin/Function3;", "Lcom/kakao/talk/core/ui/widget/TdTextField;", "Lkotlin/jvm/functions/Function3;", "onTextFieldInflated", "J", "onViewInflated", "K", "isScrollOnVertical", "L", "initalProgress", "M", "maxProgress", "N", "Ljava/lang/String;", "progressText", "Ljava/lang/Boolean;", "progressIndeterminate", "P", "dismissOnListItemClicked", "isDismissOnButtonClicked", "Lkotlin/Pair;", "buttonEnabledSet", "isScrollbarFadingEnabled", "cancelable", "V", "()Z", "x0", "customView", "customTitleView", "W", "contentView", "Ljava/lang/Integer;", "contentViewResId", "mListener", "Lsr/n;", "Lsr/n;", "()Lsr/n;", "J0", "(Lsr/n;)V", "onShowListener", "a0", "i0", "B0", "isForceCancelable", "focusOnButtonId", "Landroid/graphics/drawable/Drawable;", "background", "Lkotlin/Lazy;", "getButtonMarginVertical", "()I", "buttonMarginVertical", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Params", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class TdDialogController {
    public static final int h0 = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public TextView tvMessage;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Button buttonPositive;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Button buttonNegative;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Button buttonNeutral;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public boolean isButtonsVertical;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public InterfaceC3098d messageCustomizer;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean isProgressVisible;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isTextFieldVisible;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public Function3<? super Dialog, ? super TdTextField, ? super TdDialogController, Unit> onTextFieldInflated;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public Function1<? super View, Unit> onViewInflated;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public boolean isScrollOnVertical;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public int initalProgress;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public int maxProgress;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public String progressText;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public Boolean progressIndeterminate;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public boolean dismissOnListItemClicked;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public boolean isDismissOnButtonClicked;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public Pair<Integer, Boolean> buttonEnabledSet;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public boolean isScrollbarFadingEnabled;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public boolean cancelable;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public View customView;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public View customTitleView;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public View contentView;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public Integer contentViewResId;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public Function1<? super Integer, Unit> mListener;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public InterfaceC3250n onShowListener;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public boolean isForceCancelable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Dialog dialog;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public int focusOnButtonId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Window window;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public Drawable background;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public p binding;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public boolean titleA11yFocusOnInit;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public C3007e progressBinding;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public final Lazy buttonMarginVertical;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final LayoutInflater inflater;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public ColorMode colorMode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int maxWidth;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CharSequence title;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public CharSequence subtitle;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public CharSequence message;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public CharSequence subMessage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public CharSequence checkBoxMessage;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Function1<? super Boolean, Unit> onCheckChanged;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isCheckBoxChecked;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean isCheckBoxForAgree;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public CharSequence buttonPositiveText;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public CharSequence buttonNegativeText;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public CharSequence buttonNeutralText;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Function1<? super Dialog, Unit> positiveButtonClickListener;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Function1<? super Dialog, Unit> negativeButtonClickListener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Function1<? super Dialog, Unit> neutralButtonClickListener;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ColorStateList buttonTextColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public RecyclerView listView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public C3227E adapter;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public TextView tvTitle;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public View titleImageView;

    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R<\u0010.\u001a\u001c\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00102\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010\u0010\"\u0004\b1\u0010\u001cR$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010@\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010D\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010 \u001a\u0004\bB\u0010\"\"\u0004\bC\u0010$R$\u0010G\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00105\u001a\u0004\bE\u00107\"\u0004\bF\u00109R\"\u0010K\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010\u0019\u001a\u0004\bI\u0010\u0010\"\u0004\bJ\u0010\u001cR$\u0010R\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010Z\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010^\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010M\u001a\u0004\b\\\u0010O\"\u0004\b]\u0010QR$\u0010b\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010M\u001a\u0004\b`\u0010O\"\u0004\ba\u0010QR$\u0010f\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010M\u001a\u0004\bd\u0010O\"\u0004\be\u0010QR0\u0010n\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0006\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010p\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010 \u001a\u0004\bp\u0010\"\"\u0004\bq\u0010$R\"\u0010s\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010 \u001a\u0004\bs\u0010\"\"\u0004\bt\u0010$R$\u0010x\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010M\u001a\u0004\bv\u0010O\"\u0004\bw\u0010QR$\u0010{\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010M\u001a\u0004\by\u0010O\"\u0004\bz\u0010QR$\u0010~\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010M\u001a\u0004\b|\u0010O\"\u0004\b}\u0010QR?\u0010\u0086\u0001\u001a\u0019\u0012\u0004\u0012\u00020&\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\ba\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R@\u0010\u008a\u0001\u001a\u0019\u0012\u0004\u0012\u00020&\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0081\u0001\u001a\u0006\b\u0088\u0001\u0010\u0083\u0001\"\u0006\b\u0089\u0001\u0010\u0085\u0001R?\u0010\u008d\u0001\u001a\u0019\u0012\u0004\u0012\u00020&\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b \u0010\u0081\u0001\u001a\u0006\b\u008b\u0001\u0010\u0083\u0001\"\u0006\b\u008c\u0001\u0010\u0085\u0001R&\u0010\u0091\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010 \u001a\u0005\b\u008f\u0001\u0010\"\"\u0005\b\u0090\u0001\u0010$R,\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R,\u0010¡\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R,\u0010©\u0001\u001a\u0005\u0018\u00010¢\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R5\u0010®\u0001\u001a\u0011\u0012\u0005\u0012\u00030ª\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010i\u001a\u0005\b¬\u0001\u0010k\"\u0005\b\u00ad\u0001\u0010mR(\u0010²\u0001\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¯\u0001\u0010U\u001a\u0005\b°\u0001\u0010W\"\u0005\b±\u0001\u0010YR&\u0010´\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b³\u0001\u0010 \u001a\u0005\b´\u0001\u0010\"\"\u0005\bµ\u0001\u0010$R'\u0010¸\u0001\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b¶\u0001\u0010U\u001a\u0005\b·\u0001\u0010W\"\u0004\b/\u0010YR'\u0010»\u0001\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b¹\u0001\u0010U\u001a\u0005\bº\u0001\u0010W\"\u0004\b4\u0010YR+\u0010Â\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R4\u0010Æ\u0001\u001a\u0010\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u0006\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÃ\u0001\u0010i\u001a\u0005\bÄ\u0001\u0010k\"\u0005\bÅ\u0001\u0010mR+\u0010Í\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0005\b_\u0010Ì\u0001R3\u0010Ð\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÎ\u0001\u0010i\u001a\u0005\bÏ\u0001\u0010k\"\u0004\bo\u0010mR+\u0010×\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0005\br\u0010Ö\u0001R,\u0010ß\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R&\u0010ã\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bà\u0001\u0010 \u001a\u0005\bá\u0001\u0010\"\"\u0005\bâ\u0001\u0010$R&\u0010ç\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bä\u0001\u0010 \u001a\u0005\bå\u0001\u0010\"\"\u0005\bæ\u0001\u0010$R8\u0010ï\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010è\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R&\u0010ñ\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bð\u0001\u0010 \u001a\u0005\bñ\u0001\u0010\"\"\u0005\bò\u0001\u0010$R&\u0010ö\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bó\u0001\u0010 \u001a\u0005\bô\u0001\u0010\"\"\u0005\bõ\u0001\u0010$R+\u0010ý\u0001\u001a\u0005\u0018\u00010÷\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001\"\u0005\b \u0010ü\u0001R%\u0010\u0080\u0002\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bþ\u0001\u0010 \u001a\u0005\bÿ\u0001\u0010\"\"\u0004\bA\u0010$R%\u0010\u0082\u0002\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0081\u0002\u0010 \u001a\u0005\b\u0082\u0002\u0010\"\"\u0004\bH\u0010$R&\u0010\u0084\u0002\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0002\u0010 \u001a\u0005\b\u0084\u0002\u0010\"\"\u0005\b\u0085\u0002\u0010$¨\u0006\u0086\u0002"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;", "Landroid/os/Parcelable;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController;", "controller", "", "a", "(Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController;)V", "Landroid/os/Parcel;", "dest", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "C", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "c", "()Lcom/kakao/talk/core/ui/widget/ColorMode;", "D", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "colorMode", "I", "getInitalProgress", "M", "(I)V", "initalProgress", "", "E", "Z", "isTextFieldVisible", "()Z", "x0", "(Z)V", "Lkotlin/Function3;", "Landroid/app/Dialog;", "Lcom/kakao/talk/core/ui/widget/TdTextField;", "F", "Lkotlin/jvm/functions/Function3;", "getOnTextFieldInflated", "()Lkotlin/jvm/functions/Function3;", "i0", "(Lkotlin/jvm/functions/Function3;)V", "onTextFieldInflated", "G", "getMaxProgress", "V", "maxProgress", "", "H", "Ljava/lang/String;", "getProgressText", "()Ljava/lang/String;", "o0", "(Ljava/lang/String;)V", "progressText", "Ljava/lang/Boolean;", "getProgressIndeterminate", "()Ljava/lang/Boolean;", "l0", "(Ljava/lang/Boolean;)V", "progressIndeterminate", "J", "getDismissOnListItemClicked", "K", "dismissOnListItemClicked", "getSubMessage", "v0", "subMessage", "L", "getMaxWidth", "W", "maxWidth", "", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "z0", "(Ljava/lang/CharSequence;)V", "title", "Landroid/view/View;", "N", "Landroid/view/View;", "getTitleImageView", "()Landroid/view/View;", "B0", "(Landroid/view/View;)V", "titleImageView", "O", "getSubtitle", "w0", "subtitle", "P", "getMessage", "X", "message", "Q", "getCheckBoxMessage", "A", "checkBoxMessage", "Lkotlin/Function1;", "R", "Lkotlin/jvm/functions/Function1;", "getOnCheckChanged", "()Lkotlin/jvm/functions/Function1;", "f0", "(Lkotlin/jvm/functions/Function1;)V", "onCheckChanged", "S", "isCheckBoxChecked", "x", "T", "isCheckBoxForAgree", "z", "U", "getButtonPositiveText", "q", "buttonPositiveText", "getButtonNegativeText", "l", "buttonNegativeText", "getButtonNeutralText", "m", "buttonNeutralText", "Lkotlin/Function2;", "", "Lkotlin/jvm/functions/Function2;", "getPositiveButtonClickListener", "()Lkotlin/jvm/functions/Function2;", "k0", "(Lkotlin/jvm/functions/Function2;)V", "positiveButtonClickListener", "Y", "getNegativeButtonClickListener", "a0", "negativeButtonClickListener", "getNeutralButtonClickListener", "b0", "neutralButtonClickListener", "V0", "getCancelable", "w", "cancelable", "Landroid/content/DialogInterface$OnCancelListener;", "i1", "Landroid/content/DialogInterface$OnCancelListener;", "b", "()Landroid/content/DialogInterface$OnCancelListener;", "v", "(Landroid/content/DialogInterface$OnCancelListener;)V", "cancelListener", "Landroid/content/DialogInterface$OnKeyListener;", "x1", "Landroid/content/DialogInterface$OnKeyListener;", "getKeyListener", "()Landroid/content/DialogInterface$OnKeyListener;", "setKeyListener", "(Landroid/content/DialogInterface$OnKeyListener;)V", "keyListener", "Lsr/n;", "y1", "Lsr/n;", "getShowListener", "()Lsr/n;", "s0", "(Lsr/n;)V", "showListener", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$c;", "A1", "i", "d0", "onCancelListener", "B1", "getTitleView", "D0", "titleView", "C1", "isScrollOnVertical", "p0", "Q1", "getContentView", "contentView", "V1", "getCustomView", "customView", "X1", "Ljava/lang/Integer;", "getContentViewResId", "()Ljava/lang/Integer;", "setContentViewResId", "(Ljava/lang/Integer;)V", "contentViewResId", "i2", "getOnViewInflated", "j0", "onViewInflated", "Lsr/E;", "x2", "Lsr/E;", "getListAdapter", "()Lsr/E;", "(Lsr/E;)V", "listAdapter", "y2", "getListener", "listener", "Landroid/content/DialogInterface$OnDismissListener;", "A2", "Landroid/content/DialogInterface$OnDismissListener;", "h", "()Landroid/content/DialogInterface$OnDismissListener;", "(Landroid/content/DialogInterface$OnDismissListener;)V", "mDismissListener", "Landroid/graphics/drawable/Drawable;", "B2", "Landroid/graphics/drawable/Drawable;", "getBgDrawable", "()Landroid/graphics/drawable/Drawable;", "j", "(Landroid/graphics/drawable/Drawable;)V", "bgDrawable", "C2", "getApplicationOverlayType", "setApplicationOverlayType", "applicationOverlayType", "P2", "getTitleSingleLine", "C0", "titleSingleLine", "Lkotlin/Pair;", "Q2", "Lkotlin/Pair;", "getButtonEnabled", "()Lkotlin/Pair;", "k", "(Lkotlin/Pair;)V", "buttonEnabled", "V2", "isButtonsVertical", "u", "X2", "getTitleA11yFocusOnInit", "A0", "titleA11yFocusOnInit", "Lqr/d;", "P3", "Lqr/d;", "getMessageCustomizer", "()Lqr/d;", "(Lqr/d;)V", "messageCustomizer", "Q3", "getDismissOnButtonClicked", "dismissOnButtonClicked", "V3", "isForceCancelable", "X4", "isScrollbarFadingEnabled", "q0", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new a();

        /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
        public Function1<? super c, Unit> onCancelListener;

        /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
        public DialogInterface.OnDismissListener mDismissListener;

        /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
        public View titleView;

        /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
        public Drawable bgDrawable;

        /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
        public boolean isScrollOnVertical;

        /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
        public boolean applicationOverlayType;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public boolean isTextFieldVisible;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        public Function3<? super Dialog, ? super TdTextField, ? super TdDialogController, Unit> onTextFieldInflated;

        /* JADX INFO: renamed from: H, reason: from kotlin metadata */
        public String progressText;

        /* JADX INFO: renamed from: I, reason: from kotlin metadata */
        public Boolean progressIndeterminate;

        /* JADX INFO: renamed from: K, reason: from kotlin metadata */
        public String subMessage;

        /* JADX INFO: renamed from: L, reason: from kotlin metadata */
        public int maxWidth;

        /* JADX INFO: renamed from: M, reason: from kotlin metadata */
        public CharSequence title;

        /* JADX INFO: renamed from: N, reason: from kotlin metadata */
        public View titleImageView;

        /* JADX INFO: renamed from: O, reason: from kotlin metadata */
        public CharSequence subtitle;

        /* JADX INFO: renamed from: P, reason: from kotlin metadata */
        public CharSequence message;

        /* JADX INFO: renamed from: P2, reason: from kotlin metadata */
        public boolean titleSingleLine;

        /* JADX INFO: renamed from: P3, reason: from kotlin metadata */
        public InterfaceC3098d messageCustomizer;

        /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
        public CharSequence checkBoxMessage;

        /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
        public View contentView;

        /* JADX INFO: renamed from: Q2, reason: from kotlin metadata */
        public Pair<Integer, Boolean> buttonEnabled;

        /* JADX INFO: renamed from: R, reason: from kotlin metadata */
        public Function1<? super Boolean, Unit> onCheckChanged;

        /* JADX INFO: renamed from: S, reason: from kotlin metadata */
        public boolean isCheckBoxChecked;

        /* JADX INFO: renamed from: T, reason: from kotlin metadata */
        public boolean isCheckBoxForAgree;

        /* JADX INFO: renamed from: U, reason: from kotlin metadata */
        public CharSequence buttonPositiveText;

        /* JADX INFO: renamed from: V, reason: from kotlin metadata */
        public CharSequence buttonNegativeText;

        /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
        public View customView;

        /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
        public boolean isButtonsVertical;

        /* JADX INFO: renamed from: W, reason: from kotlin metadata */
        public CharSequence buttonNeutralText;

        /* JADX INFO: renamed from: X, reason: from kotlin metadata */
        public Function2<? super Dialog, Object, Unit> positiveButtonClickListener;

        /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
        public Integer contentViewResId;

        /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
        public Function2<? super Dialog, Object, Unit> negativeButtonClickListener;

        /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
        public Function2<? super Dialog, Object, Unit> neutralButtonClickListener;

        /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
        public DialogInterface.OnCancelListener cancelListener;

        /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
        public Function1<? super View, Unit> onViewInflated;

        /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
        public DialogInterface.OnKeyListener keyListener;

        /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
        public C3227E listAdapter;

        /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
        public InterfaceC3250n showListener;

        /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
        public Function1<? super Integer, Unit> listener;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public ColorMode colorMode = ColorMode.DayNight;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public int initalProgress = -1;

        /* JADX INFO: renamed from: G, reason: from kotlin metadata */
        public int maxProgress = 100;

        /* JADX INFO: renamed from: J, reason: from kotlin metadata */
        public boolean dismissOnListItemClicked = true;

        /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
        public boolean cancelable = true;

        /* JADX INFO: renamed from: X2, reason: from kotlin metadata */
        public boolean titleA11yFocusOnInit = true;

        /* JADX INFO: renamed from: Q3, reason: from kotlin metadata */
        public boolean dismissOnButtonClicked = true;

        /* JADX INFO: renamed from: V3, reason: from kotlin metadata */
        public boolean isForceCancelable = true;

        /* JADX INFO: renamed from: X4, reason: from kotlin metadata */
        public boolean isScrollbarFadingEnabled = true;

        /* JADX INFO: compiled from: TdDialogController.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Params createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return new Params();
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Params[] newArray(int i) {
                return new Params[i];
            }
        }

        public final void A(CharSequence charSequence) {
            this.checkBoxMessage = charSequence;
        }

        public final void A0(boolean z) {
            this.titleA11yFocusOnInit = z;
        }

        public final void B0(View view) {
            this.titleImageView = view;
        }

        public final void C0(boolean z) {
            this.titleSingleLine = z;
        }

        public final void D(ColorMode colorMode) {
            Intrinsics.j(colorMode, "<set-?>");
            this.colorMode = colorMode;
        }

        public final void D0(View view) {
            this.titleView = view;
        }

        public final void G(View view) {
            this.contentView = view;
        }

        public final void H(View view) {
            this.customView = view;
        }

        public final void J(boolean z) {
            this.dismissOnButtonClicked = z;
        }

        public final void K(boolean z) {
            this.dismissOnListItemClicked = z;
        }

        public final void L(boolean z) {
            this.isForceCancelable = z;
        }

        public final void M(int i) {
            this.initalProgress = i;
        }

        public final void P(C3227E c3227e) {
            this.listAdapter = c3227e;
        }

        public final void S(Function1<? super Integer, Unit> function1) {
            this.listener = function1;
        }

        public final void T(DialogInterface.OnDismissListener onDismissListener) {
            this.mDismissListener = onDismissListener;
        }

        public final void V(int i) {
            this.maxProgress = i;
        }

        public final void W(int i) {
            this.maxWidth = i;
        }

        public final void X(CharSequence charSequence) {
            this.message = charSequence;
        }

        public final void Z(InterfaceC3098d interfaceC3098d) {
            this.messageCustomizer = interfaceC3098d;
        }

        public final void a(TdDialogController controller) {
            Intrinsics.j(controller, "controller");
            CharSequence charSequence = this.title;
            if (charSequence != null) {
                controller.Q0(charSequence);
                controller.R0(this.titleA11yFocusOnInit);
            }
            View view = this.titleImageView;
            if (view != null) {
                controller.S0(view);
            }
            CharSequence charSequence2 = this.subtitle;
            if (charSequence2 != null) {
                controller.P0(charSequence2);
            }
            CharSequence charSequence3 = this.message;
            if (charSequence3 != null) {
                controller.D0(charSequence3);
            }
            String str = this.subMessage;
            if (str != null) {
                controller.O0(str);
            }
            CharSequence charSequence4 = this.checkBoxMessage;
            if (charSequence4 != null) {
                controller.checkBoxMessage = charSequence4;
            }
            Function1<? super Boolean, Unit> function1 = this.onCheckChanged;
            if (function1 != null) {
                controller.onCheckChanged = function1;
            }
            controller.isCheckBoxChecked = this.isCheckBoxChecked;
            controller.isCheckBoxForAgree = this.isCheckBoxForAgree;
            Drawable drawable = this.bgDrawable;
            if (drawable != null) {
                controller.p0(drawable);
            }
            CharSequence charSequence5 = this.buttonPositiveText;
            if (charSequence5 != null) {
                controller.K0(charSequence5, this.positiveButtonClickListener);
            }
            CharSequence charSequence6 = this.buttonNegativeText;
            if (charSequence6 != null) {
                controller.E0(charSequence6, this.negativeButtonClickListener);
            }
            CharSequence charSequence7 = this.buttonNeutralText;
            if (charSequence7 != null) {
                controller.G0(charSequence7, this.neutralButtonClickListener);
            }
            controller.isButtonsVertical = this.isButtonsVertical;
            View view2 = this.titleView;
            if (view2 != null) {
                controller.U0(view2);
            }
            View view3 = this.contentView;
            if (view3 != null) {
                controller.z0(view3);
            }
            View view4 = this.customView;
            if (view4 != null) {
                controller.A0(view4);
            }
            Integer num = this.contentViewResId;
            if (num != null) {
                controller.y0(num.intValue());
            }
            C3227E c3227e = this.listAdapter;
            if (c3227e != null) {
                controller.l0(c3227e, this.listener);
            }
            controller.onViewInflated = this.onViewInflated;
            DialogInterface.OnKeyListener onKeyListener = this.keyListener;
            if (onKeyListener != null) {
                controller.I0(onKeyListener);
            }
            InterfaceC3250n interfaceC3250n = this.showListener;
            if (interfaceC3250n != null) {
                controller.J0(interfaceC3250n);
            }
            if (this.titleSingleLine) {
                controller.T0();
            }
            Pair<Integer, Boolean> pair = this.buttonEnabled;
            if (pair != null) {
                controller.t0(pair);
            }
            controller.B0(this.isForceCancelable);
            controller.x0(this.cancelable);
            if (this.applicationOverlayType) {
                controller.o0();
            }
            controller.C0(this.maxWidth);
            controller.messageCustomizer = this.messageCustomizer;
            controller.isTextFieldVisible = this.isTextFieldVisible;
            controller.onTextFieldInflated = this.onTextFieldInflated;
            controller.isScrollOnVertical = this.isScrollOnVertical;
            controller.initalProgress = this.initalProgress;
            controller.maxProgress = this.maxProgress;
            controller.progressText = this.progressText;
            controller.progressIndeterminate = this.progressIndeterminate;
            controller.isProgressVisible = this.initalProgress >= 0 || this.progressIndeterminate != null;
            controller.dismissOnListItemClicked = this.dismissOnListItemClicked;
            controller.isDismissOnButtonClicked = this.dismissOnButtonClicked;
            controller.buttonEnabledSet = this.buttonEnabled;
            controller.colorMode = this.colorMode;
            controller.isScrollbarFadingEnabled = this.isScrollbarFadingEnabled;
        }

        public final void a0(Function2<? super Dialog, Object, Unit> function2) {
            this.negativeButtonClickListener = function2;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final DialogInterface.OnCancelListener getCancelListener() {
            return this.cancelListener;
        }

        public final void b0(Function2<? super Dialog, Object, Unit> function2) {
            this.neutralButtonClickListener = function2;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorMode getColorMode() {
            return this.colorMode;
        }

        public final void d0(Function1<? super c, Unit> function1) {
            this.onCancelListener = function1;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final void f0(Function1<? super Boolean, Unit> function1) {
            this.onCheckChanged = function1;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final DialogInterface.OnDismissListener getMDismissListener() {
            return this.mDismissListener;
        }

        public final Function1<c, Unit> i() {
            return this.onCancelListener;
        }

        public final void i0(Function3<? super Dialog, ? super TdTextField, ? super TdDialogController, Unit> function3) {
            this.onTextFieldInflated = function3;
        }

        public final void j(Drawable drawable) {
            this.bgDrawable = drawable;
        }

        public final void j0(Function1<? super View, Unit> function1) {
            this.onViewInflated = function1;
        }

        public final void k(Pair<Integer, Boolean> pair) {
            this.buttonEnabled = pair;
        }

        public final void k0(Function2<? super Dialog, Object, Unit> function2) {
            this.positiveButtonClickListener = function2;
        }

        public final void l(CharSequence charSequence) {
            this.buttonNegativeText = charSequence;
        }

        public final void l0(Boolean bool) {
            this.progressIndeterminate = bool;
        }

        public final void m(CharSequence charSequence) {
            this.buttonNeutralText = charSequence;
        }

        public final void o0(String str) {
            this.progressText = str;
        }

        public final void p0(boolean z) {
            this.isScrollOnVertical = z;
        }

        public final void q(CharSequence charSequence) {
            this.buttonPositiveText = charSequence;
        }

        public final void q0(boolean z) {
            this.isScrollbarFadingEnabled = z;
        }

        public final void s0(InterfaceC3250n interfaceC3250n) {
            this.showListener = interfaceC3250n;
        }

        public final void u(boolean z) {
            this.isButtonsVertical = z;
        }

        public final void v(DialogInterface.OnCancelListener onCancelListener) {
            this.cancelListener = onCancelListener;
        }

        public final void v0(String str) {
            this.subMessage = str;
        }

        public final void w(boolean z) {
            this.cancelable = z;
        }

        public final void w0(CharSequence charSequence) {
            this.subtitle = charSequence;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(1);
        }

        public final void x(boolean z) {
            this.isCheckBoxChecked = z;
        }

        public final void x0(boolean z) {
            this.isTextFieldVisible = z;
        }

        public final void z(boolean z) {
            this.isCheckBoxForAgree = z;
        }

        public final void z0(CharSequence charSequence) {
            this.title = charSequence;
        }
    }

    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$b;", "", "", "onDismiss", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        void onDismiss();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$c;", "", "<init>", "(Ljava/lang/String;I)V", "Keypad", "OutsideTouched", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c Keypad = new c("Keypad", 0);
        public static final c OutsideTouched = new c("OutsideTouched", 1);

        private static final /* synthetic */ c[] $values() {
            return new c[]{Keypad, OutsideTouched};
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

    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ColorMode.values().length];
            try {
                iArr[ColorMode.DayNight.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorMode.DayOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorMode.NightOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.TdDialogController$checkDismissOnButtonClicked$1", f = "TdDialogController.kt", l = {694}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ b E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(b bVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.E = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TdDialogController.this.new e(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                this.C = 1;
                if (X.b(123L, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            Context context = TdDialogController.this.dialog.getContext();
            Intrinsics.i(context, "getContext(...)");
            Activity activityD = W40.d.d(context);
            if (activityD == null || activityD.isDestroyed()) {
                return Unit.a;
            }
            if (TdDialogController.this.dialog.isShowing()) {
                TdDialogController.this.dialog.dismiss();
            }
            this.E.onDismiss();
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.TdDialogController$checkDismissOnListItemClicked$1", f = "TdDialogController.kt", l = {680}, m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Function0<Unit> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.E = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TdDialogController.this.new f(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                this.C = 1;
                if (X.b(123L, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            Context context = TdDialogController.this.dialog.getContext();
            Intrinsics.i(context, "getContext(...)");
            Activity activityD = W40.d.d(context);
            if (activityD == null || activityD.isDestroyed()) {
                return Unit.a;
            }
            if (TdDialogController.this.dialog.isShowing()) {
                TdDialogController.this.dialog.dismiss();
            }
            this.E.invoke();
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/kakao/talk/core/ui/widget/dialog/TdDialogController$g", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g implements View.OnLayoutChangeListener {
        public final /* synthetic */ C0544j D;

        public g(C0544j c0544j) {
            this.D = c0544j;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            p pVar = TdDialogController.this.binding;
            p pVar2 = null;
            if (pVar == null) {
                Intrinsics.B("binding");
                pVar = null;
            }
            int height = pVar.l.getHeight();
            p pVar3 = TdDialogController.this.binding;
            if (pVar3 == null) {
                Intrinsics.B("binding");
                pVar3 = null;
            }
            if (height < pVar3.l.getChildAt(0).getHeight()) {
                this.D.m(true);
            }
            if (TdDialogController.this.isScrollOnVertical) {
                p pVar4 = TdDialogController.this.binding;
                if (pVar4 == null) {
                    Intrinsics.B("binding");
                    pVar4 = null;
                }
                int height2 = pVar4.l.getChildAt(0).getHeight();
                p pVar5 = TdDialogController.this.binding;
                if (pVar5 == null) {
                    Intrinsics.B("binding");
                    pVar5 = null;
                }
                int height3 = (height2 - pVar5.l.getHeight()) / 2;
                p pVar6 = TdDialogController.this.binding;
                if (pVar6 == null) {
                    Intrinsics.B("binding");
                } else {
                    pVar2 = pVar6;
                }
                pVar2.l.scrollTo(0, height3);
            }
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class h implements View.OnLayoutChangeListener {
        public h() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            if (TdDialogController.this.titleA11yFocusOnInit) {
                P40.a.a.l(view);
            }
        }
    }

    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/core/ui/widget/dialog/TdDialogController$i", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$b;", "", "onDismiss", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements b {
        public final /* synthetic */ Function2<Dialog, Object, Unit> a;
        public final /* synthetic */ TdDialogController b;

        /* JADX WARN: Multi-variable type inference failed */
        public i(Function2<? super Dialog, Object, Unit> function2, TdDialogController tdDialogController) {
            this.a = function2;
            this.b = tdDialogController;
        }

        @Override // com.kakao.talk.core.ui.widget.dialog.TdDialogController.b
        public void onDismiss() {
            Function2<Dialog, Object, Unit> function2 = this.a;
            if (function2 != null) {
                function2.invoke(this.b.dialog, (Object) null);
            }
        }
    }

    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/core/ui/widget/dialog/TdDialogController$j", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$b;", "", "onDismiss", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j implements b {
        public final /* synthetic */ Function2<Dialog, Object, Unit> a;
        public final /* synthetic */ TdDialogController b;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Function2<? super Dialog, Object, Unit> function2, TdDialogController tdDialogController) {
            this.a = function2;
            this.b = tdDialogController;
        }

        @Override // com.kakao.talk.core.ui.widget.dialog.TdDialogController.b
        public void onDismiss() {
            Function2<Dialog, Object, Unit> function2 = this.a;
            if (function2 != null) {
                function2.invoke(this.b.dialog, (Object) null);
            }
        }
    }

    /* JADX INFO: compiled from: TdDialogController.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/core/ui/widget/dialog/TdDialogController$k", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$b;", "", "onDismiss", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class k implements b {
        public final /* synthetic */ Function2<Dialog, Object, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        public k(Function2<? super Dialog, Object, Unit> function2) {
            this.b = function2;
        }

        @Override // com.kakao.talk.core.ui.widget.dialog.TdDialogController.b
        public void onDismiss() {
            TdTextField tdTextField;
            Editable text;
            Object objB = null;
            objB = null;
            objB = null;
            objB = null;
            p pVar = null;
            if (TdDialogController.this.isTextFieldVisible) {
                View view = TdDialogController.this.contentView;
                if (view != null && (tdTextField = (TdTextField) view.findViewById(m.K0)) != null && (text = tdTextField.getText()) != null) {
                    objB = text.toString();
                }
            } else {
                p pVar2 = TdDialogController.this.binding;
                if (pVar2 == null) {
                    Intrinsics.B("binding");
                    pVar2 = null;
                }
                LinearLayout linearLayout = pVar2.e;
                Intrinsics.i(linearLayout, "checkBoxContainer");
                if (linearLayout.getVisibility() == 0) {
                    p pVar3 = TdDialogController.this.binding;
                    if (pVar3 == null) {
                        Intrinsics.B("binding");
                    } else {
                        pVar = pVar3;
                    }
                    objB = N2.c.b(new Pair[]{TuplesKt.a("isChecked", Boolean.valueOf(pVar.d.isChecked()))});
                }
            }
            Function2<Dialog, Object, Unit> function2 = this.b;
            if (function2 != null) {
                function2.invoke(TdDialogController.this.dialog, objB);
            }
        }
    }

    public TdDialogController(Context context, Dialog dialog, Window window) {
        Intrinsics.j(context, "context");
        Intrinsics.j(dialog, "dialog");
        this.context = context;
        this.dialog = dialog;
        this.window = window;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.i(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        this.initalProgress = -1;
        this.maxProgress = -1;
        this.dismissOnListItemClicked = true;
        this.isDismissOnButtonClicked = true;
        this.isScrollbarFadingEnabled = true;
        this.isForceCancelable = true;
        this.titleA11yFocusOnInit = true;
        this.buttonMarginVertical = LazyKt__LazyJVMKt.b(new Function0() { // from class: sr.u
            public final Object invoke() {
                return Integer.valueOf(TdDialogController.P(this.C));
            }
        });
        this.colorMode = ColorMode.DayNight;
    }

    public static final Unit F0(TdDialogController tdDialogController, Function2 function2, Dialog dialog) {
        Intrinsics.j(dialog, "it");
        tdDialogController.Q(new i(function2, tdDialogController));
        return Unit.a;
    }

    public static final Unit H0(TdDialogController tdDialogController, Function2 function2, Dialog dialog) {
        Intrinsics.j(dialog, "it");
        tdDialogController.Q(new j(function2, tdDialogController));
        return Unit.a;
    }

    public static final Unit L0(TdDialogController tdDialogController, Function2 function2, Dialog dialog) {
        Intrinsics.j(dialog, "it");
        tdDialogController.Q(tdDialogController.new k(function2));
        return Unit.a;
    }

    public static final int P(TdDialogController tdDialogController) {
        return tdDialogController.context.getResources().getDimensionPixelSize(S2.k.i);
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
    public static final void Z(TdDialogController tdDialogController, View view) {
        p pVar = tdDialogController.binding;
        if (pVar == null) {
            Intrinsics.B("binding");
            pVar = null;
        }
        pVar.d.setChecked(!r0.isChecked());
    }

    public static final void a0(TdDialogController tdDialogController, CompoundButton compoundButton, boolean z) {
        Pair<Integer, Boolean> pair;
        Intrinsics.j(compoundButton, "<unused var>");
        P40.a aVar = P40.a.a;
        p pVar = tdDialogController.binding;
        if (pVar == null) {
            Intrinsics.B("binding");
            pVar = null;
        }
        LinearLayout linearLayout = pVar.e;
        Intrinsics.i(linearLayout, "checkBoxContainer");
        P40.a.r(aVar, linearLayout, z, false, 4, (Object) null);
        Function1<? super Boolean, Unit> function1 = tdDialogController.onCheckChanged;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        if (!tdDialogController.isCheckBoxForAgree || (pair = tdDialogController.buttonEnabledSet) == null) {
            return;
        }
        tdDialogController.s0(((Number) pair.g()).intValue(), z);
    }

    public static /* synthetic */ void b1(TdDialogController tdDialogController, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        tdDialogController.a1(i2, z);
    }

    public static final Unit m0(TdDialogController tdDialogController, final Function1 function1, final int i2) {
        tdDialogController.R(new Function0() { // from class: sr.C
            public final Object invoke() {
                return TdDialogController.n0(function1, i2);
            }
        });
        return Unit.a;
    }

    public static final Unit n0(Function1 function1, int i2) {
        function1.invoke(Integer.valueOf(i2));
        return Unit.a;
    }

    public static final Unit r0(Function1 function1, TdDialogController tdDialogController, View view) {
        Intrinsics.j(view, "it");
        if (function1 != null) {
            function1.invoke(tdDialogController.dialog);
        }
        return Unit.a;
    }

    public final void A0(View view) {
        Intrinsics.j(view, "view");
        this.customView = view;
    }

    public final void B0(boolean z) {
        this.isForceCancelable = z;
    }

    @Deprecated
    public final void C0(int width) {
        this.maxWidth = width;
    }

    public final void D0(CharSequence message) {
        this.message = message;
        TextView textView = this.tvMessage;
        if (textView != null) {
            textView.setText(message);
        }
    }

    public final void E0(CharSequence text, final Function2<? super Dialog, Object, Unit> listener) {
        if (text == null) {
            return;
        }
        this.buttonNegativeText = text;
        this.negativeButtonClickListener = new Function1() { // from class: sr.A
            public final Object invoke(Object obj) {
                return TdDialogController.F0(this.C, listener, (Dialog) obj);
            }
        };
    }

    public final void G0(CharSequence text, final Function2<? super Dialog, Object, Unit> listener) {
        if (text == null) {
            return;
        }
        this.buttonNeutralText = text;
        this.neutralButtonClickListener = new Function1() { // from class: sr.w
            public final Object invoke(Object obj) {
                return TdDialogController.H0(this.C, listener, (Dialog) obj);
            }
        };
    }

    public final void I0(DialogInterface.OnKeyListener onKeyListener) {
        if (onKeyListener != null) {
            this.dialog.setOnKeyListener(onKeyListener);
        }
    }

    public final void J0(InterfaceC3250n interfaceC3250n) {
        this.onShowListener = interfaceC3250n;
    }

    public final void K0(CharSequence text, final Function2<? super Dialog, Object, Unit> listener) {
        if (text == null) {
            return;
        }
        this.buttonPositiveText = text;
        this.positiveButtonClickListener = new Function1() { // from class: sr.v
            public final Object invoke(Object obj) {
                return TdDialogController.L0(this.C, listener, (Dialog) obj);
            }
        };
    }

    public final void M0(boolean isIndeterminate) {
        LinearProgressIndicator linearProgressIndicator;
        C3007e c3007e = this.progressBinding;
        if (c3007e == null || (linearProgressIndicator = c3007e.b) == null) {
            return;
        }
        linearProgressIndicator.setIndeterminate(isIndeterminate);
    }

    public final void N0(boolean isVisible) {
        LinearProgressIndicator linearProgressIndicator;
        C3007e c3007e = this.progressBinding;
        if (c3007e == null || (linearProgressIndicator = c3007e.b) == null) {
            return;
        }
        linearProgressIndicator.setVisibility(isVisible ? 0 : 8);
    }

    public final void O0(CharSequence subMessage) {
        this.subMessage = subMessage;
    }

    public final void P0(CharSequence subtitle) {
        this.subtitle = subtitle;
    }

    public final void Q(b callback) {
        if (this.isDismissOnButtonClicked) {
            ry0.i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new e(callback, null), 3, (Object) null);
        } else {
            callback.onDismiss();
        }
    }

    public final void Q0(CharSequence title) {
        this.title = title;
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(title);
            textView.setGravity(8388627);
        }
    }

    public final void R(Function0<Unit> callback) {
        if (this.dismissOnListItemClicked) {
            ry0.i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new f(callback, null), 3, (Object) null);
        } else {
            callback.invoke();
        }
    }

    public final void R0(boolean titleA11yFocusOnInit) {
        this.titleA11yFocusOnInit = titleA11yFocusOnInit;
    }

    public final int S(CharSequence... strings) {
        int i2 = 0;
        for (CharSequence charSequence : strings) {
            if (charSequence != null) {
                i2++;
            }
        }
        return i2;
    }

    public final void S0(View view) {
        this.titleImageView = view;
    }

    public final View T() {
        Integer num = this.contentViewResId;
        if (num != null) {
            LayoutInflater layoutInflater = this.inflater;
            Intrinsics.g(num);
            View viewInflate = layoutInflater.inflate(num.intValue(), (ViewGroup) null);
            Function1<? super View, Unit> function1 = this.onViewInflated;
            if (function1 != null) {
                Intrinsics.g(viewInflate);
                function1.invoke(viewInflate);
            }
            return viewInflate;
        }
        if (this.isTextFieldVisible) {
            t tVarC = t.c(this.inflater);
            Function3<? super Dialog, ? super TdTextField, ? super TdDialogController, Unit> function3 = this.onTextFieldInflated;
            if (function3 != null) {
                Dialog dialog = this.dialog;
                TdTextField tdTextField = tVarC.b;
                Intrinsics.i(tdTextField, "textField");
                function3.invoke(dialog, tdTextField, this);
            }
            return tVarC.getRoot();
        }
        if (!this.isProgressVisible) {
            return this.contentView;
        }
        C3007e c3007eC = C3007e.c(this.inflater);
        this.progressBinding = c3007eC;
        Boolean bool = this.progressIndeterminate;
        if (bool != null) {
            c3007eC.b.setIndeterminate(bool.booleanValue());
        }
        c3007eC.b.setMax(this.maxProgress);
        c3007eC.b.setProgress(this.initalProgress);
        c3007eC.c.setText(this.progressText);
        TextView textView = c3007eC.c;
        Intrinsics.i(textView, "txtProgress");
        String str = this.progressText;
        textView.setVisibility(str == null || str.length() == 0 ? 8 : 0);
        c3007eC.c.setTextColor(S2.b.b(this.context, S2.j.g0, this.colorMode));
        return c3007eC.getRoot();
    }

    public final void T0() {
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setSingleLine(true);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public final Button U(int whichButton) {
        if (whichButton == -3) {
            return this.buttonNeutral;
        }
        if (whichButton == -2) {
            return this.buttonNegative;
        }
        if (whichButton != -1) {
            return null;
        }
        return this.buttonPositive;
    }

    public final void U0(View view) {
        Intrinsics.j(view, "view");
        this.customTitleView = view;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final boolean getCancelable() {
        return this.cancelable;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void V0() throws NoWhenBranchMatchedException {
        int i2;
        Z0();
        p pVar = this.binding;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.B("binding");
            pVar = null;
        }
        ConstraintLayout constraintLayout = pVar.g;
        Context context = this.context;
        int i3 = d.a[this.colorMode.ordinal()];
        if (i3 == 1) {
            i2 = S2.j.v0;
        } else if (i3 == 2) {
            i2 = S2.j.i1;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = S2.j.V1;
        }
        constraintLayout.setBackgroundTintList(ColorStateList.valueOf(context.getColor(i2)));
        if (this.maxWidth != 0) {
            p pVar3 = this.binding;
            if (pVar3 == null) {
                Intrinsics.B("binding");
                pVar3 = null;
            }
            ConstraintLayout.b layoutParams = pVar3.g.getLayoutParams();
            Intrinsics.h(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = layoutParams;
            int i4 = this.maxWidth;
            if (i4 != 0) {
                ((ViewGroup.MarginLayoutParams) bVar).width = i4;
            }
            p pVar4 = this.binding;
            if (pVar4 == null) {
                Intrinsics.B("binding");
                pVar4 = null;
            }
            pVar4.g.invalidate();
        } else {
            p pVar5 = this.binding;
            if (pVar5 == null) {
                Intrinsics.B("binding");
                pVar5 = null;
            }
            ConstraintLayout constraintLayout2 = pVar5.g;
            Intrinsics.i(constraintLayout2, "container");
            ConstraintLayout.b layoutParams2 = constraintLayout2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar2 = layoutParams2;
            bVar2.T = this.context.getResources().getDimensionPixelSize(S2.k.j);
            constraintLayout2.setLayoutParams(bVar2);
        }
        if (this.background != null) {
            p pVar6 = this.binding;
            if (pVar6 == null) {
                Intrinsics.B("binding");
            } else {
                pVar2 = pVar6;
            }
            pVar2.g.setBackground(this.background);
        }
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final InterfaceC3250n getOnShowListener() {
        return this.onShowListener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void W0() throws NoWhenBranchMatchedException {
        int i2;
        Context context = this.context;
        int i3 = d.a[this.colorMode.ordinal()];
        if (i3 == 1) {
            i2 = S2.j.s0;
        } else if (i3 == 2) {
            i2 = S2.j.g1;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = S2.j.T1;
        }
        this.buttonTextColor = context.getColorStateList(i2);
        X0();
        O();
        h0();
        if (this.customView != null) {
            c0();
        } else {
            d0();
            g0();
            b0();
            Y();
            f0();
            e0();
        }
        X();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X() {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.dialog.TdDialogController.X():void");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void X0() throws NoWhenBranchMatchedException {
        Window window;
        Window window2 = this.window;
        if (window2 != null) {
            window2.requestFeature(1);
        }
        if (this.contentView == null && (window = this.window) != null) {
            window.setFlags(131072, 131072);
        }
        p pVarC = p.c(this.inflater);
        this.binding = pVarC;
        Window window3 = this.window;
        if (window3 != null) {
            if (pVarC == null) {
                Intrinsics.B("binding");
                pVarC = null;
            }
            window3.setContentView((View) pVarC.getRoot());
            window3.setLayout(-1, -2);
        }
        V0();
    }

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
    public final void Y() throws NoWhenBranchMatchedException {
        int i2;
        p pVar = this.binding;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.B("binding");
            pVar = null;
        }
        LinearLayout linearLayout = pVar.e;
        Intrinsics.i(linearLayout, "checkBoxContainer");
        linearLayout.setVisibility(this.checkBoxMessage != null ? 0 : 8);
        if (this.checkBoxMessage != null) {
            p pVar3 = this.binding;
            if (pVar3 == null) {
                Intrinsics.B("binding");
                pVar3 = null;
            }
            AbstractC3096b.updateColorMode$default(pVar3.d.getColorModeDelegate(), this.colorMode, false, 2, null);
            p pVar4 = this.binding;
            if (pVar4 == null) {
                Intrinsics.B("binding");
                pVar4 = null;
            }
            pVar4.f.setText(this.checkBoxMessage);
            Context context = this.context;
            int i3 = d.a[this.colorMode.ordinal()];
            if (i3 == 1) {
                i2 = S2.j.l0;
            } else if (i3 == 2) {
                i2 = S2.j.Y0;
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = S2.j.L1;
            }
            int color = context.getColor(i2);
            p pVar5 = this.binding;
            if (pVar5 == null) {
                Intrinsics.B("binding");
                pVar5 = null;
            }
            pVar5.f.setTextColor(color);
            p pVar6 = this.binding;
            if (pVar6 == null) {
                Intrinsics.B("binding");
                pVar6 = null;
            }
            pVar6.e.setOnClickListener(new View.OnClickListener() { // from class: sr.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TdDialogController.Z(this.C, view);
                }
            });
            p pVar7 = this.binding;
            if (pVar7 == null) {
                Intrinsics.B("binding");
                pVar7 = null;
            }
            LinearLayout linearLayout2 = pVar7.e;
            p pVar8 = this.binding;
            if (pVar8 == null) {
                Intrinsics.B("binding");
                pVar8 = null;
            }
            linearLayout2.setContentDescription(pVar8.f.getText());
            P40.a aVar = P40.a.a;
            p pVar9 = this.binding;
            if (pVar9 == null) {
                Intrinsics.B("binding");
                pVar9 = null;
            }
            LinearLayout linearLayout3 = pVar9.e;
            Intrinsics.i(linearLayout3, "checkBoxContainer");
            P40.a.r(aVar, linearLayout3, this.isCheckBoxChecked, false, 4, (Object) null);
            p pVar10 = this.binding;
            if (pVar10 == null) {
                Intrinsics.B("binding");
            } else {
                pVar2 = pVar10;
            }
            AppCompatCheckBox appCompatCheckBox = pVar2.d;
            appCompatCheckBox.setChecked(this.isCheckBoxChecked);
            appCompatCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: sr.z
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    TdDialogController.a0(this.a, compoundButton, z);
                }
            });
        }
    }

    public final void Y0() {
        View view;
        TdTextField tdTextField;
        if (!this.isTextFieldVisible || (view = this.contentView) == null || (tdTextField = (TdTextField) view.findViewById(m.K0)) == null) {
            return;
        }
        tdTextField.x0();
        TdTextField.H0(tdTextField, 0, null, 3, null);
    }

    public final void Z0() {
        p pVar = this.binding;
        if (pVar == null) {
            Intrinsics.B("binding");
            pVar = null;
        }
        ConstraintLayout constraintLayout = pVar.g;
        Intrinsics.i(constraintLayout, "container");
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Resources resources = this.context.getResources();
        int i2 = S2.k.h;
        marginLayoutParams.setMarginStart(resources.getDimensionPixelSize(i2));
        marginLayoutParams.setMarginEnd(this.context.getResources().getDimensionPixelSize(i2));
        Resources resources2 = this.context.getResources();
        int i3 = S2.k.i;
        marginLayoutParams.topMargin = resources2.getDimensionPixelSize(i3);
        marginLayoutParams.bottomMargin = this.context.getResources().getDimensionPixelSize(i3);
        constraintLayout.setLayoutParams(marginLayoutParams);
    }

    public final void a1(int progress, boolean isAnimate) {
        LinearProgressIndicator linearProgressIndicator;
        C3007e c3007e = this.progressBinding;
        if (c3007e == null || (linearProgressIndicator = c3007e.b) == null) {
            return;
        }
        linearProgressIndicator.setProgress(progress, isAnimate);
    }

    public final void b0() {
        View viewT = T();
        p pVar = null;
        if (viewT != null) {
            LayoutInflater layoutInflater = this.inflater;
            p pVar2 = this.binding;
            if (pVar2 == null) {
                Intrinsics.B("binding");
                pVar2 = null;
            }
            C3004b c3004bC = C3004b.c(layoutInflater, pVar2.j, false);
            Intrinsics.i(c3004bC, "inflate(...)");
            if (viewT.getParent() != null) {
                ViewParent parent = viewT.getParent();
                Intrinsics.h(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(viewT);
            }
            c3004bC.getRoot().addView(viewT, new FrameLayout.LayoutParams(-1, -1));
            p pVar3 = this.binding;
            if (pVar3 == null) {
                Intrinsics.B("binding");
            } else {
                pVar = pVar3;
            }
            pVar.j.addView(c3004bC.getRoot());
        } else {
            viewT = null;
        }
        this.contentView = viewT;
    }

    public final void c0() {
        View view = this.customView;
        if (view != null) {
            LayoutInflater layoutInflater = this.inflater;
            p pVar = this.binding;
            p pVar2 = null;
            if (pVar == null) {
                Intrinsics.B("binding");
                pVar = null;
            }
            C3004b c3004bC = C3004b.c(layoutInflater, pVar.i, false);
            Intrinsics.i(c3004bC, "inflate(...)");
            if (c3004bC.getRoot().getParent() != null) {
                ViewParent parent = c3004bC.getRoot().getParent();
                Intrinsics.h(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(c3004bC.getRoot());
            }
            c3004bC.getRoot().addView(view);
            p pVar3 = this.binding;
            if (pVar3 == null) {
                Intrinsics.B("binding");
                pVar3 = null;
            }
            pVar3.i.addView(c3004bC.getRoot());
            Function1<? super View, Unit> function1 = this.onViewInflated;
            if (function1 != null) {
                function1.invoke(view);
            }
            p pVar4 = this.binding;
            if (pVar4 == null) {
                Intrinsics.B("binding");
            } else {
                pVar2 = pVar4;
            }
            NestedScrollView nestedScrollView = pVar2.l;
            Intrinsics.i(nestedScrollView, "scv");
            nestedScrollView.setVisibility(8);
        }
    }

    public final void c1(String text) {
        TextView textView;
        LinearProgressIndicator linearProgressIndicator;
        Intrinsics.j(text, "text");
        C3007e c3007e = this.progressBinding;
        if (c3007e != null && (linearProgressIndicator = c3007e.b) != null) {
            ViewGroup.LayoutParams layoutParams = linearProgressIndicator.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (int) (6 * Resources.getSystem().getDisplayMetrics().density);
            linearProgressIndicator.setLayoutParams(marginLayoutParams);
        }
        C3007e c3007e2 = this.progressBinding;
        if (c3007e2 == null || (textView = c3007e2.c) == null) {
            return;
        }
        textView.setVisibility(0);
        textView.setText(text);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d0() throws NoWhenBranchMatchedException {
        int i2;
        p pVar = null;
        if (this.message == null) {
            p pVar2 = this.binding;
            if (pVar2 == null) {
                Intrinsics.B("binding");
            } else {
                pVar = pVar2;
            }
            TextView textView = pVar.q;
            Intrinsics.i(textView, "txtMessage");
            textView.setVisibility(8);
            return;
        }
        p pVar3 = this.binding;
        if (pVar3 == null) {
            Intrinsics.B("binding");
        } else {
            pVar = pVar3;
        }
        TextView textView2 = pVar.q;
        Intrinsics.g(textView2);
        textView2.setVisibility(0);
        textView2.setText(this.message);
        Context context = textView2.getContext();
        int i3 = d.a[this.colorMode.ordinal()];
        if (i3 == 1) {
            i2 = S2.j.j0;
        } else if (i3 == 2) {
            i2 = S2.j.W0;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = S2.j.J1;
        }
        textView2.setTextColor(context.getColor(i2));
        InterfaceC3098d interfaceC3098d = this.messageCustomizer;
        if (interfaceC3098d != null) {
            interfaceC3098d.a(textView2);
        }
        Intrinsics.g(textView2);
    }

    public final void e0() {
        if (this.adapter != null) {
            LayoutInflater layoutInflater = this.inflater;
            p pVar = this.binding;
            p pVar2 = null;
            if (pVar == null) {
                Intrinsics.B("binding");
                pVar = null;
            }
            C3005c c3005cC = C3005c.c(layoutInflater, pVar.i, true);
            Intrinsics.i(c3005cC, "inflate(...)");
            RecyclerView recyclerView = c3005cC.b;
            C3227E c3227e = this.adapter;
            if (c3227e != null) {
                c3227e.x(this.mListener);
            } else {
                c3227e = null;
            }
            recyclerView.setAdapter(c3227e);
            recyclerView.setScrollbarFadingEnabled(this.isScrollbarFadingEnabled);
            this.listView = recyclerView;
            p pVar3 = this.binding;
            if (pVar3 == null) {
                Intrinsics.B("binding");
            } else {
                pVar2 = pVar3;
            }
            NestedScrollView nestedScrollView = pVar2.l;
            Intrinsics.i(nestedScrollView, "scv");
            nestedScrollView.setVisibility(8);
        }
    }

    public final void f0() {
        p pVar = this.binding;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.B("binding");
            pVar = null;
        }
        LinearLayout linearLayout = pVar.k;
        Intrinsics.i(linearLayout, "imageTitleContainer");
        TopShadow topShadow = linearLayout.getVisibility() == 0 ? new TopShadow(this.context, null, 0, 6, null) : null;
        p pVar3 = this.binding;
        if (pVar3 == null) {
            Intrinsics.B("binding");
            pVar3 = null;
        }
        LinearLayout linearLayout2 = pVar3.c;
        Intrinsics.i(linearLayout2, "buttonContainer");
        TopShadow topShadow2 = linearLayout2.getVisibility() == 0 ? new TopShadow(this.context, null, 0, 6, null) : null;
        if (topShadow != null) {
            p pVar4 = this.binding;
            if (pVar4 == null) {
                Intrinsics.B("binding");
                pVar4 = null;
            }
            pVar4.p.removeAllViews();
            p pVar5 = this.binding;
            if (pVar5 == null) {
                Intrinsics.B("binding");
                pVar5 = null;
            }
            pVar5.p.addView(topShadow);
        }
        if (topShadow2 != null) {
            p pVar6 = this.binding;
            if (pVar6 == null) {
                Intrinsics.B("binding");
                pVar6 = null;
            }
            pVar6.b.removeAllViews();
            p pVar7 = this.binding;
            if (pVar7 == null) {
                Intrinsics.B("binding");
                pVar7 = null;
            }
            pVar7.b.addView(topShadow2);
        }
        C0544j c0544j = new C0544j(topShadow, topShadow2);
        p pVar8 = this.binding;
        if (pVar8 == null) {
            Intrinsics.B("binding");
            pVar8 = null;
        }
        pVar8.l.setOnScrollChangeListener(c0544j);
        p pVar9 = this.binding;
        if (pVar9 == null) {
            Intrinsics.B("binding");
            pVar9 = null;
        }
        NestedScrollView nestedScrollView = pVar9.l;
        Intrinsics.i(nestedScrollView, "scv");
        nestedScrollView.addOnLayoutChangeListener(new g(c0544j));
        p pVar10 = this.binding;
        if (pVar10 == null) {
            Intrinsics.B("binding");
        } else {
            pVar2 = pVar10;
        }
        pVar2.l.setScrollbarFadingEnabled(this.isScrollbarFadingEnabled);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g0() throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        p pVar = this.binding;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.B("binding");
            pVar = null;
        }
        FrameLayout frameLayout = pVar.m;
        Intrinsics.i(frameLayout, "subMessageContainer");
        frameLayout.setVisibility(this.subMessage != null ? 0 : 8);
        if (this.subMessage != null) {
            p pVar3 = this.binding;
            if (pVar3 == null) {
                Intrinsics.B("binding");
                pVar3 = null;
            }
            pVar3.r.setText(this.subMessage);
            Context context = this.context;
            ColorMode colorMode = this.colorMode;
            int[] iArr = d.a;
            int i4 = iArr[colorMode.ordinal()];
            if (i4 == 1) {
                i2 = S2.j.i0;
            } else if (i4 == 2) {
                i2 = S2.j.V0;
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = S2.j.I1;
            }
            int color = context.getColor(i2);
            Context context2 = this.context;
            int i5 = iArr[this.colorMode.ordinal()];
            if (i5 == 1) {
                i3 = S2.j.R;
            } else if (i5 == 2) {
                i3 = S2.j.D0;
            } else {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = S2.j.q1;
            }
            int color2 = context2.getColor(i3);
            p pVar4 = this.binding;
            if (pVar4 == null) {
                Intrinsics.B("binding");
                pVar4 = null;
            }
            pVar4.r.setTextColor(color);
            p pVar5 = this.binding;
            if (pVar5 == null) {
                Intrinsics.B("binding");
            } else {
                pVar2 = pVar5;
            }
            pVar2.m.setBackgroundTintList(ColorStateList.valueOf(color2));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h0() throws NoWhenBranchMatchedException {
        Window window = this.window;
        if (window == null) {
            return;
        }
        p pVar = this.binding;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.B("binding");
            pVar = null;
        }
        TextView textView = pVar.t;
        i0.s0(textView, true);
        P40.a aVar = P40.a.a;
        View decorView = window.getDecorView();
        Intrinsics.i(decorView, "getDecorView(...)");
        aVar.k(decorView);
        CharSequence charSequence = this.title;
        if (charSequence != null) {
            textView.setText(charSequence);
            Intrinsics.g(textView);
            if (!textView.isLaidOut() || textView.isLayoutRequested()) {
                textView.addOnLayoutChangeListener(new h());
            } else if (this.titleA11yFocusOnInit) {
                aVar.l(textView);
            }
        } else {
            textView.setVisibility(8);
        }
        View view = this.customTitleView;
        if (view != null) {
            ViewParent parent = view != null ? view.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.customTitleView);
            }
            p pVar3 = this.binding;
            if (pVar3 == null) {
                Intrinsics.B("binding");
                pVar3 = null;
            }
            pVar3.o.removeView(this.customTitleView);
            p pVar4 = this.binding;
            if (pVar4 == null) {
                Intrinsics.B("binding");
                pVar4 = null;
            }
            pVar4.o.addView(this.customTitleView);
            p pVar5 = this.binding;
            if (pVar5 == null) {
                Intrinsics.B("binding");
                pVar5 = null;
            }
            LinearLayout linearLayout = pVar5.k;
            Intrinsics.i(linearLayout, "imageTitleContainer");
            linearLayout.setVisibility(8);
        } else {
            p pVar6 = this.binding;
            if (pVar6 == null) {
                Intrinsics.B("binding");
                pVar6 = null;
            }
            LinearLayout linearLayout2 = pVar6.k;
            Intrinsics.i(linearLayout2, "imageTitleContainer");
            linearLayout2.setVisibility(this.title != null ? 0 : 8);
            p pVar7 = this.binding;
            if (pVar7 == null) {
                Intrinsics.B("binding");
                pVar7 = null;
            }
            pVar7.s.setText(this.subtitle);
            p pVar8 = this.binding;
            if (pVar8 == null) {
                Intrinsics.B("binding");
                pVar8 = null;
            }
            TextView textView2 = pVar8.s;
            Intrinsics.i(textView2, "txtSubtitle");
            textView2.setVisibility(this.subtitle != null ? 0 : 8);
            if (this.titleImageView != null) {
                float f2 = 50;
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) (Resources.getSystem().getDisplayMetrics().density * f2), (int) (f2 * Resources.getSystem().getDisplayMetrics().density));
                marginLayoutParams.setMarginEnd((int) (12 * Resources.getSystem().getDisplayMetrics().density));
                View view2 = this.titleImageView;
                ViewParent parent2 = view2 != null ? view2.getParent() : null;
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.titleImageView);
                }
                p pVar9 = this.binding;
                if (pVar9 == null) {
                    Intrinsics.B("binding");
                    pVar9 = null;
                }
                pVar9.k.addView(this.titleImageView, 0, marginLayoutParams);
            }
        }
        int i2 = d.a[this.colorMode.ordinal()];
        if (i2 == 1) {
            p pVar10 = this.binding;
            if (pVar10 == null) {
                Intrinsics.B("binding");
                pVar10 = null;
            }
            pVar10.t.setTextColor(this.context.getColor(S2.j.l0));
            p pVar11 = this.binding;
            if (pVar11 == null) {
                Intrinsics.B("binding");
            } else {
                pVar2 = pVar11;
            }
            pVar2.s.setTextColor(this.context.getColor(S2.j.g0));
            return;
        }
        if (i2 == 2) {
            p pVar12 = this.binding;
            if (pVar12 == null) {
                Intrinsics.B("binding");
                pVar12 = null;
            }
            pVar12.t.setTextColor(this.context.getColor(S2.j.Y0));
            p pVar13 = this.binding;
            if (pVar13 == null) {
                Intrinsics.B("binding");
            } else {
                pVar2 = pVar13;
            }
            pVar2.s.setTextColor(this.context.getColor(S2.j.T0));
            return;
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        p pVar14 = this.binding;
        if (pVar14 == null) {
            Intrinsics.B("binding");
            pVar14 = null;
        }
        pVar14.t.setTextColor(this.context.getColor(S2.j.L1));
        p pVar15 = this.binding;
        if (pVar15 == null) {
            Intrinsics.B("binding");
        } else {
            pVar2 = pVar15;
        }
        pVar2.s.setTextColor(this.context.getColor(S2.j.G1));
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final boolean getIsForceCancelable() {
        return this.isForceCancelable;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j0() throws NoWhenBranchMatchedException {
        V0();
        X();
        f0();
    }

    public final void k0() {
        Button buttonU = U(this.focusOnButtonId);
        if (buttonU != null) {
            buttonU.requestFocus();
        }
    }

    public final void l0(C3227E listAdapter, final Function1<? super Integer, Unit> onClickListener) {
        this.adapter = listAdapter;
        this.mListener = onClickListener == null ? null : new Function1() { // from class: sr.B
            public final Object invoke(Object obj) {
                return TdDialogController.m0(this.C, onClickListener, ((Integer) obj).intValue());
            }
        };
    }

    public final void o0() {
        Window window = this.window;
        if (window != null) {
            window.setType(2038);
        }
    }

    public final void p0(Drawable drawable) {
        this.background = drawable;
    }

    public final void q0(Button button, int id, CharSequence text, final Function1<? super Dialog, Unit> listener) {
        if (button != null) {
            button.setVisibility(text == null || text.length() == 0 ? 8 : 0);
            button.setId(id);
            button.setText(text);
            button.setTextColor(this.buttonTextColor);
            s50.h.m(button, 0L, new Function1() { // from class: sr.x
                public final Object invoke(Object obj) {
                    return TdDialogController.r0(listener, this, (View) obj);
                }
            }, 1, (Object) null);
        }
    }

    public final void s0(int witch, boolean isEnabled) {
        Button buttonU = U(witch);
        if (buttonU != null) {
            buttonU.setEnabled(isEnabled);
        }
    }

    public final void t0(Pair<Integer, Boolean> button) {
        Intrinsics.j(button, "button");
        Button buttonU = U(((Number) button.g()).intValue());
        if (buttonU != null) {
            buttonU.setEnabled(((Boolean) button.h()).booleanValue());
        }
    }

    public final void u0(int whichButton, int visibility) {
        Button buttonU = U(whichButton);
        if (buttonU != null) {
            buttonU.setVisibility(visibility);
        }
    }

    public final void v0(LinearLayout parent) {
        parent.setOrientation(0);
        q qVarC = q.c(this.inflater, parent, true);
        Button button = qVarC.d;
        this.buttonPositive = button;
        this.buttonNegative = qVarC.b;
        this.buttonNeutral = qVarC.c;
        q0(button, -1, this.buttonPositiveText, this.positiveButtonClickListener);
        q0(this.buttonNegative, -2, this.buttonNegativeText, this.negativeButtonClickListener);
        q0(this.buttonNeutral, -3, this.buttonNeutralText, this.neutralButtonClickListener);
        k0();
    }

    public final void w0(LinearLayout parent) {
        parent.setOrientation(1);
        r rVarC = r.c(this.inflater, parent, true);
        Button button = rVarC.d;
        this.buttonPositive = button;
        this.buttonNegative = rVarC.b;
        this.buttonNeutral = rVarC.c;
        q0(button, -1, this.buttonPositiveText, this.positiveButtonClickListener);
        q0(this.buttonNegative, -2, this.buttonNegativeText, this.negativeButtonClickListener);
        q0(this.buttonNeutral, -3, this.buttonNeutralText, this.neutralButtonClickListener);
        k0();
    }

    public final void x0(boolean z) {
        this.cancelable = z;
        this.dialog.setCancelable(z);
        if (z) {
            this.dialog.setCanceledOnTouchOutside(true);
        }
    }

    public final void y0(int viewResId) {
        this.contentViewResId = Integer.valueOf(viewResId);
    }

    public final void z0(View view) {
        Intrinsics.j(view, "view");
        this.contentView = view;
    }

    public final void O() {
    }
}
