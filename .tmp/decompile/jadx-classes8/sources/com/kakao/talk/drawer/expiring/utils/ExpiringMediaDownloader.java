package com.kakao.talk.drawer.expiring.utils;

import L00.R2;
import L00.Z0;
import L00.r0;
import Pj.b0;
import Pj.h0;
import Rj.l;
import XK.b;
import Yt.ExpiringMediaFileItem;
import Yt.ExpiringMediaPhotoItem;
import Yt.ExpiringMediaVideoItem;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.C;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.db.model.chatlog.C1900b;
import com.kakao.talk.drawer.expiring.ExpiringMediaNonCrashException;
import com.kakao.talk.drawer.expiring.ui.a;
import com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader;
import com.kakao.talk.widget.dialog.CircleMediaProgressDialog;
import eA.ChatLogRelayFileTransferEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.ThreadMode;
import ry0.A0;
import ry0.C1560c;
import ry0.C3283d;
import ry0.EnumC1925a;
import ry0.InterfaceC1569i;
import ry0.M;
import ry0.O;
import ry0.d0;
import ty0.g;
import ty0.w;

/* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 m2\u00020\u0001:\u0006Xn^[oVB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u0010\u0010\u001f\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\"\u0010 J#\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140#2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b$\u0010%J%\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0#*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b&\u0010%J\u001f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140#*\b\u0012\u0004\u0012\u00020\u00140#H\u0002¢\u0006\u0004\b'\u0010(J\u0018\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\b\u0012\u0004\u0012\u00020.0#*\b\u0012\u0004\u0012\u00020.0#2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120#*\b\u0012\u0004\u0012\u00020.0#H\u0002¢\u0006\u0004\b1\u0010(J'\u00106\u001a\b\u0012\u0004\u0012\u00020.0#2\u0006\u00103\u001a\u0002022\b\b\u0002\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00140#*\b\u0012\u0004\u0012\u00020\u00140#H\u0002¢\u0006\u0004\b8\u0010(J\u0018\u0010:\u001a\u0002092\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b:\u0010-J\u001f\u0010>\u001a\u0002092\u0006\u0010*\u001a\u00020;2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0018\u0010A\u001a\u00020@2\u0006\u0010*\u001a\u00020;H\u0082@¢\u0006\u0004\bA\u0010BJ\u0018\u0010E\u001a\u00020\u00122\u0006\u0010D\u001a\u00020CH\u0082@¢\u0006\u0004\bE\u0010FJ\u0018\u0010H\u001a\u00020@2\u0006\u0010D\u001a\u00020GH\u0082@¢\u0006\u0004\bH\u0010IJ\u0013\u0010K\u001a\u00020\u0012*\u00020JH\u0002¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\bM\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u00108R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\\\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0010R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001a0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006p"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader;", "", "Landroid/content/Context;", "context", "Landroidx/lifecycle/B;", "lifecycleOwner", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/kakao/talk/drawer/expiring/ui/a$a$a;", "entryPoint", "", "LYt/f;", "items", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/B;Landroidx/fragment/app/FragmentManager;Lcom/kakao/talk/drawer/expiring/ui/a$a$a;Ljava/util/List;)V", "", "I", "()V", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "reason", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$g;", "H", "(Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;)Ljava/util/List;", "list", "R", "(Ljava/util/List;)V", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f;", "event", "Q", "(Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f;)V", "T", "b0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D", "E", "Luy0/g;", "X", "(Ljava/util/List;)Luy0/g;", "G", "N", "(Luy0/g;)Luy0/g;", "LYt/i;", "item", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult$Media;", "O", "(LYt/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LRj/l$b;", "W", "(Luy0/g;LYt/i;)Luy0/g;", "S", "LRj/l;", "mediaViewItem", "", "position", "P", "(LRj/l;I)Luy0/g;", "Z", "", "a0", "LYt/e;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "itemDownloadResult", "Y", "(LYt/e;Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;)Z", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult$File;", "M", "(LYt/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/chatlog/b;", "chatLog", "K", "(Lcom/kakao/talk/db/model/chatlog/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/chatlog/g;", "L", "(Lcom/kakao/talk/db/model/chatlog/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LXK/h;", "c0", "(LXK/h;)Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "F", "a", "Landroid/content/Context;", "b", "Landroidx/lifecycle/B;", "c", "Landroidx/fragment/app/FragmentManager;", "d", "Lcom/kakao/talk/drawer/expiring/ui/a$a$a;", "e", "isDeletedAll", "f", "Ljava/util/List;", "filteredItems", "g", "totalCount", "", "h", "J", "totalSize", "Lcom/kakao/talk/widget/dialog/CircleMediaProgressDialog;", "i", "Lcom/kakao/talk/widget/dialog/CircleMediaProgressDialog;", "expiringMediaDownloadDialog", "Lry0/A0;", "j", "Lry0/A0;", "downloadJob", "Lty0/g;", "k", "Lty0/g;", "dialogEventChannel", "l", "ItemDownloadResult", "DownloadResult", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ExpiringMediaDownloader {
    public static final int m = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final androidx.lifecycle.B lifecycleOwner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final a.Companion.EnumC0320a entryPoint;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean isDeletedAll;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<Yt.f> filteredItems;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int totalCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final long totalSize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final CircleMediaProgressDialog expiringMediaDownloadDialog;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public A0 downloadJob;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final g<f> dialogEventChannel;

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Result;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$saveThumbnailItem$2$onComplete$1", f = "ExpiringMediaDownloader.kt", l = {}, m = "invokeSuspend")
    public static final class A extends SuspendLambda implements Function2<Result<? extends Integer>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ ry0.n<Boolean> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public A(ry0.n<? super Boolean> nVar, Continuation<? super A> continuation) {
            super(2, continuation);
            this.E = nVar;
        }

        public final Object a(Object obj, Continuation<? super Unit> continuation) {
            return create(Result.a(obj), continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            A a = new A(this.E, continuation);
            a.D = obj;
            return a;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Result) obj).j(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Object objJ = ((Result) this.D).j();
            if (Result.h(objJ)) {
                this.E.resumeWith(Result.b(Boxing.a(true)));
            } else if (Result.g(objJ)) {
                Throwable thE = Result.e(objJ);
                this.E.resumeWith(Result.b(thE != null ? ResultKt.a(thE) : Boxing.a(false)));
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$showDialog$2", f = "ExpiringMediaDownloader.kt", l = {}, m = "invokeSuspend")
    public static final class B extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public B(Continuation<? super B> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDownloader.this.new B(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (!ExpiringMediaDownloader.this.expiringMediaDownloadDialog.isShowing()) {
                ExpiringMediaDownloader.this.expiringMediaDownloadDialog.show();
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0012J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0011\u0010(\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b'\u0010&R\u0011\u0010*\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b)\u0010&R\u0011\u0010,\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010&¨\u0006-"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$DownloadResult;", "Landroid/os/Parcelable;", "", "size", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "itemDownloadResult", "", "saveResult", "<init>", "(JLcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "J", "b", "()J", "D", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "a", "()Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "E", "Z", "getSaveResult", "()Z", "i", "isSuccess", "c", "isExpired", "h", "isNotEnoughSpace", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DownloadResult implements Parcelable {
        public static final Parcelable.Creator<DownloadResult> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        public final long size;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
        public final ItemDownloadResult itemDownloadResult;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
        public final boolean saveResult;

        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<DownloadResult> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DownloadResult createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new DownloadResult(parcel.readLong(), (ItemDownloadResult) parcel.readParcelable(DownloadResult.class.getClassLoader()), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DownloadResult[] newArray(int i) {
                return new DownloadResult[i];
            }
        }

        public DownloadResult(long j, ItemDownloadResult itemDownloadResult, boolean z) {
            Intrinsics.j(itemDownloadResult, "itemDownloadResult");
            this.size = j;
            this.itemDownloadResult = itemDownloadResult;
            this.saveResult = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ItemDownloadResult getItemDownloadResult() {
            return this.itemDownloadResult;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        public final boolean c() {
            return this.itemDownloadResult.getStatus() == h.EXPIRED;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadResult)) {
                return false;
            }
            DownloadResult downloadResult = (DownloadResult) other;
            return this.size == downloadResult.size && Intrinsics.e(this.itemDownloadResult, downloadResult.itemDownloadResult) && this.saveResult == downloadResult.saveResult;
        }

        public final boolean h() {
            return this.itemDownloadResult.getStatus() == h.IO_EXCEPTION;
        }

        public int hashCode() {
            return (((Long.hashCode(this.size) * 31) + this.itemDownloadResult.hashCode()) * 31) + Boolean.hashCode(this.saveResult);
        }

        public final boolean i() {
            return this.itemDownloadResult.getStatus() == h.SUCCEED && this.saveResult;
        }

        public String toString() {
            return "DownloadResult(size=" + this.size + ", itemDownloadResult=" + this.itemDownloadResult + ", saveResult=" + this.saveResult + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeLong(this.size);
            dest.writeParcelable(this.itemDownloadResult, flags);
            dest.writeInt(this.saveResult ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$1", f = "ExpiringMediaDownloader.kt", l = {118}, m = "invokeSuspend")
    public static final class C1904a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$1$1", f = "ExpiringMediaDownloader.kt", l = {121}, m = "invokeSuspend")
        public static final class C0321a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ ExpiringMediaDownloader D;

            /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0322a implements uy0.h, FunctionAdapter {
                public final /* synthetic */ ExpiringMediaDownloader C;

                public C0322a(ExpiringMediaDownloader expiringMediaDownloader) {
                    this.C = expiringMediaDownloader;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(f fVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    Object objB = C0321a.b(this.C, fVar, continuation);
                    return objB == rx0.a.f() ? objB : Unit.a;
                }

                public final Function<?> b() {
                    return new AdaptedFunctionReference(2, this.C, ExpiringMediaDownloader.class, "handleDialogEvent", "handleDialogEvent(Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$DialogEvent;)V", 4);
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof uy0.h) && (obj instanceof FunctionAdapter)) {
                        return Intrinsics.e(b(), ((FunctionAdapter) obj).b());
                    }
                    return false;
                }

                public final int hashCode() {
                    return b().hashCode();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0321a(ExpiringMediaDownloader expiringMediaDownloader, Continuation<? super C0321a> continuation) {
                super(2, continuation);
                this.D = expiringMediaDownloader;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final /* synthetic */ Object b(ExpiringMediaDownloader expiringMediaDownloader, f fVar, Continuation continuation) throws NoWhenBranchMatchedException {
                expiringMediaDownloader.Q(fVar);
                return Unit.a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0321a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.g gVarI0 = uy0.i.i0(this.D.dialogEventChannel);
                    C0322a c0322a = new C0322a(this.D);
                    this.C = 1;
                    if (gVarI0.collect(c0322a, this) == objF) {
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

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public C1904a(Continuation<? super C1904a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDownloader.this.new C1904a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                androidx.lifecycle.B b = ExpiringMediaDownloader.this.lifecycleOwner;
                s.b bVar = s.b.RESUMED;
                C0321a c0321a = new C0321a(ExpiringMediaDownloader.this, null);
                this.C = 1;
                if (U.b(b, bVar, c0321a, this) == objF) {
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

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$b", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/B;", "owner", "", "onDestroy", "(Landroidx/lifecycle/B;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C1905b implements DefaultLifecycleObserver {

        /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$b$a */
        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$2$onDestroy$1", f = "ExpiringMediaDownloader.kt", l = {129}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ ExpiringMediaDownloader D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExpiringMediaDownloader expiringMediaDownloader, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = expiringMediaDownloader;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    ExpiringMediaDownloader expiringMediaDownloader = this.D;
                    this.C = 1;
                    if (expiringMediaDownloader.E(this) == objF) {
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

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public C1905b() {
        }

        public void onDestroy(androidx.lifecycle.B owner) {
            Intrinsics.j(owner, "owner");
            super.onDestroy(owner);
            ry0.i.d(C.a(owner), (CoroutineContext) null, (O) null, new a(ExpiringMediaDownloader.this, null), 3, (Object) null);
            w.a.a(ExpiringMediaDownloader.this.dialogEventChannel, (Throwable) null, 1, (Object) null);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$c", "Lcom/kakao/talk/widget/dialog/CircleMediaProgressDialog$OnProgressClickListener;", "", "onActionButtonClick", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements CircleMediaProgressDialog.OnProgressClickListener {

        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$3$onActionButtonClick$1", f = "ExpiringMediaDownloader.kt", l = {138}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ ExpiringMediaDownloader D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExpiringMediaDownloader expiringMediaDownloader, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = expiringMediaDownloader;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    ExpiringMediaDownloader expiringMediaDownloader = this.D;
                    this.C = 1;
                    if (expiringMediaDownloader.E(this) == objF) {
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

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public c() {
        }

        public void onActionButtonClick() {
            ry0.i.d(C.a(ExpiringMediaDownloader.this.lifecycleOwner), (CoroutineContext) null, (O) null, new a(ExpiringMediaDownloader.this, null), 3, (Object) null);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$4$1", f = "ExpiringMediaDownloader.kt", l = {146}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDownloader.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ExpiringMediaDownloader expiringMediaDownloader = ExpiringMediaDownloader.this;
                this.C = 1;
                if (expiringMediaDownloader.E(this) == objF) {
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

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f;", "", "<init>", "()V", "b", "a", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f$a;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class f {

        /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$f$a, reason: from toString */
        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f$a;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f;", "", "title", "message", "", "dismissItemClick", "<init>", "(IIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "Z", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowError extends f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int message;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final boolean dismissItemClick;

            public ShowError(int i, int i2, boolean z) {
                super(null);
                this.title = i;
                this.message = i2;
                this.dismissItemClick = z;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getDismissItemClick() {
                return this.dismissItemClick;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getMessage() {
                return this.message;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getTitle() {
                return this.title;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowError)) {
                    return false;
                }
                ShowError showError = (ShowError) other;
                return this.title == showError.title && this.message == showError.message && this.dismissItemClick == showError.dismissItemClick;
            }

            public int hashCode() {
                return (((Integer.hashCode(this.title) * 31) + Integer.hashCode(this.message)) * 31) + Boolean.hashCode(this.dismissItemClick);
            }

            public String toString() {
                return "ShowError(title=" + this.title + ", message=" + this.message + ", dismissItemClick=" + this.dismissItemClick + ")";
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$f$b, reason: from toString */
        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f$b;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$f;", "", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$DownloadResult;", "results", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowResult extends f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final List<DownloadResult> results;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowResult(List<DownloadResult> list) {
                super(null);
                Intrinsics.j(list, "results");
                this.results = list;
            }

            public final List<DownloadResult> a() {
                return this.results;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowResult) && Intrinsics.e(this.results, ((ShowResult) other).results);
            }

            public int hashCode() {
                return this.results.hashCode();
            }

            public String toString() {
                return "ShowResult(results=" + this.results + ")";
            }
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public f() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "SUCCEED", "NOT_FOUND", "FAILED", "CANCELED", "EXPIRED", "IO_EXCEPTION", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ h[] $VALUES;
        public static final h NONE = new h("NONE", 0);
        public static final h SUCCEED = new h("SUCCEED", 1);
        public static final h NOT_FOUND = new h("NOT_FOUND", 2);
        public static final h FAILED = new h("FAILED", 3);
        public static final h CANCELED = new h("CANCELED", 4);
        public static final h EXPIRED = new h("EXPIRED", 5);
        public static final h IO_EXCEPTION = new h("IO_EXCEPTION", 6);

        private static final /* synthetic */ h[] $values() {
            return new h[]{NONE, SUCCEED, NOT_FOUND, FAILED, CANCELED, EXPIRED, IO_EXCEPTION};
        }

        static {
            h[] hVarArr$values = $values();
            $VALUES = hVarArr$values;
            $ENTRIES = EnumEntriesKt.a(hVarArr$values);
        }

        private h(String str, int i) {
        }

        public static EnumEntries<h> getEntries() {
            return $ENTRIES;
        }

        public static h valueOf(String str) {
            return (h) Enum.valueOf(h.class, str);
        }

        public static h[] values() {
            return (h[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class i {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[l.b.values().length];
            try {
                iArr[l.b.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.b.IO_EXCEPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.b.EXPIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l.b.DOWNLOADED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
            int[] iArr2 = new int[XK.h.values().length];
            try {
                iArr2[XK.h.SUCCEED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[XK.h.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[XK.h.CANCELED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$cancelDialog$2", f = "ExpiringMediaDownloader.kt", l = {}, m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDownloader.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (ExpiringMediaDownloader.this.expiringMediaDownloadDialog.isShowing()) {
                ExpiringMediaDownloader.this.expiringMediaDownloadDialog.cancel();
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$cancelJob$2", f = "ExpiringMediaDownloader.kt", l = {288}, m = "invokeSuspend")
    public static final class k extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaDownloader.this.new k(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ExpiringMediaDownloader expiringMediaDownloader = ExpiringMediaDownloader.this;
                this.C = 1;
                if (expiringMediaDownloader.D(this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            ExpiringMediaDownloader expiringMediaDownloader2 = ExpiringMediaDownloader.this;
            expiringMediaDownloader2.F(expiringMediaDownloader2.filteredItems);
            A0 a0 = ExpiringMediaDownloader.this.downloadJob;
            if (a0 != null) {
                A0.a.a(a0, (CancellationException) null, 1, (Object) null);
            }
            ExpiringMediaDownloader.this.downloadJob = null;
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$download$1$1", f = "ExpiringMediaDownloader.kt", l = {171, 182, 184, 197}, m = "invokeSuspend")
    public static final class l extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public int E;
        public /* synthetic */ Object F;

        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$g;", "it", "", "<anonymous>", "(Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$g;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$download$1$1$1$1", f = "ExpiringMediaDownloader.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<DownloadItemState, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ Ref.LongRef E;
            public final /* synthetic */ ExpiringMediaDownloader F;
            public final /* synthetic */ Ref.IntRef G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.LongRef longRef, ExpiringMediaDownloader expiringMediaDownloader, Ref.IntRef intRef, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = longRef;
                this.F = expiringMediaDownloader;
                this.G = intRef;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DownloadItemState downloadItemState, Continuation<? super Unit> continuation) {
                return create(downloadItemState, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, this.F, this.G, continuation);
                aVar.D = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                DownloadItemState downloadItemState = (DownloadItemState) this.D;
                this.E.C += downloadItemState.getItem().getSize();
                CircleMediaProgressDialog circleMediaProgressDialog = this.F.expiringMediaDownloadDialog;
                Ref.IntRef intRef = this.G;
                int i = intRef.C;
                intRef.C = i + 1;
                circleMediaProgressDialog.setProgressText(i, this.F.totalCount);
                this.F.expiringMediaDownloadDialog.setProgress(this.E.C, this.F.totalSize);
                return Unit.a;
            }
        }

        public l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = ExpiringMediaDownloader.this.new l(continuation);
            lVar.F = obj;
            return lVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00f1, code lost:
        
            if (r11.E(r10) != r0) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00bb A[PHI: r4
          0x00bb: PHI (r4v2 java.lang.Object) = (r4v1 java.lang.Object), (r4v3 java.lang.Object), (r4v3 java.lang.Object) binds: [B:28:0x009a, B:34:0x00b6, B:35:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader", f = "ExpiringMediaDownloader.kt", l = {507, 717}, m = "downloadAudioChatLog")
    public static final class m extends ContinuationImpl {
        public Object C;
        public Object D;
        public boolean E;
        public boolean F;
        public /* synthetic */ Object G;
        public int I;

        public m(Continuation<? super m> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return ExpiringMediaDownloader.this.K(null, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class n implements Function1<Throwable, Unit> {
        public final /* synthetic */ Future<XK.h> C;

        public n(Future<XK.h> future) {
            this.C = future;
        }

        public final void a(Throwable th) {
            this.C.cancel(true);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$o", "LXK/b;", "LXK/h;", "result", "LXK/i;", "type", "", "tokenStr", "category", "", "downSize", "", "useDrawerKage", "useWarehouseKage", "", "a", "(LXK/h;LXK/i;Ljava/lang/String;Ljava/lang/String;JZZ)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class o implements b {
        public final /* synthetic */ ry0.n<h> a;
        public final /* synthetic */ ExpiringMediaDownloader b;

        /* JADX WARN: Multi-variable type inference failed */
        public o(ry0.n<? super h> nVar, ExpiringMediaDownloader expiringMediaDownloader) {
            this.a = nVar;
            this.b = expiringMediaDownloader;
        }

        public void a(XK.h result, XK.i type, String tokenStr, String category, long downSize, boolean useDrawerKage, boolean useWarehouseKage) {
            Intrinsics.j(result, "result");
            Intrinsics.j(type, "type");
            Intrinsics.j(tokenStr, "tokenStr");
            Intrinsics.j(category, "category");
            ry0.n<h> nVar = this.a;
            Result.Companion companion = Result.D;
            nVar.resumeWith(Result.b(this.b.c0(result)));
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader", f = "ExpiringMediaDownloader.kt", l = {584, 717}, m = "downloadFileChatLog")
    public static final class p extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public boolean H;
        public boolean I;
        public /* synthetic */ Object J;
        public int L;

        public p(Continuation<? super p> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.J = obj;
            this.L |= Integer.MIN_VALUE;
            return ExpiringMediaDownloader.this.L(null, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class q implements Function1<Throwable, Unit> {
        public final /* synthetic */ Future<XK.h> C;

        public q(Future<XK.h> future) {
            this.C = future;
        }

        public final void a(Throwable th) {
            this.C.cancel(true);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$r", "LXK/b;", "LXK/h;", "result", "LXK/i;", "type", "", "tokenStr", "category", "", "downSize", "", "useDrawerKage", "useWarehouseKage", "", "a", "(LXK/h;LXK/i;Ljava/lang/String;Ljava/lang/String;JZZ)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class r implements b {
        public final /* synthetic */ ry0.n<ItemDownloadResult.File> b;
        public final /* synthetic */ File c;
        public final /* synthetic */ R2.a d;

        /* JADX WARN: Multi-variable type inference failed */
        public r(ry0.n<? super ItemDownloadResult.File> nVar, File file, R2.a aVar) {
            this.b = nVar;
            this.c = file;
            this.d = aVar;
        }

        public void a(XK.h result, XK.i type, String tokenStr, String category, long downSize, boolean useDrawerKage, boolean useWarehouseKage) {
            Intrinsics.j(result, "result");
            Intrinsics.j(type, "type");
            Intrinsics.j(tokenStr, "tokenStr");
            Intrinsics.j(category, "category");
            h hVarC0 = ExpiringMediaDownloader.this.c0(result);
            ry0.n<ItemDownloadResult.File> nVar = this.b;
            Result.Companion companion = Result.D;
            nVar.resumeWith(Result.b(new ItemDownloadResult.File(hVarC0, hVarC0 == h.SUCCEED ? this.c : null, this.d.f(), tokenStr)));
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader", f = "ExpiringMediaDownloader.kt", l = {496, 497}, m = "downloadFileItem")
    public static final class s extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public s(Continuation<? super s> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return ExpiringMediaDownloader.this.M(null, this);
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class t implements uy0.g<DownloadItemState> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ uy0.g D;
        public final /* synthetic */ ExpiringMediaDownloader E;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;
            public final /* synthetic */ uy0.g D;
            public final /* synthetic */ ExpiringMediaDownloader E;

            /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$t$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$downloadItem$$inlined$map$1$2", f = "ExpiringMediaDownloader.kt", l = {57, 58, 50}, m = "emit")
            public static final class C0323a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;
                public Object E;
                public Object G;
                public Object H;
                public Object I;
                public Object J;

                public C0323a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar, uy0.g gVar, ExpiringMediaDownloader expiringMediaDownloader) {
                this.C = hVar;
                this.D = gVar;
                this.E = expiringMediaDownloader;
            }

            /* JADX WARN: Code restructure failed: missing block: B:65:0x017e, code lost:
            
                if (r0.emit(r13, r15) != r1) goto L67;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
            /* JADX WARN: Type inference failed for: r14v21 */
            /* JADX WARN: Type inference failed for: r14v22 */
            /* JADX WARN: Type inference failed for: r14v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
            /* JADX WARN: Type inference failed for: r2v0, types: [int] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v2 */
            /* JADX WARN: Type inference failed for: r2v24 */
            /* JADX WARN: Type inference failed for: r2v25 */
            /* JADX WARN: Type inference failed for: r2v26 */
            /* JADX WARN: Type inference failed for: r2v27 */
            /* JADX WARN: Type inference failed for: r2v3, types: [Yt.f] */
            /* JADX WARN: Type inference failed for: r2v30 */
            /* JADX WARN: Type inference failed for: r2v31 */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v13 */
            /* JADX WARN: Type inference failed for: r5v2 */
            /* JADX WARN: Type inference failed for: r5v25 */
            /* JADX WARN: Type inference failed for: r5v26 */
            /* JADX WARN: Type inference failed for: r5v27 */
            /* JADX WARN: Type inference failed for: r5v29 */
            /* JADX WARN: Type inference failed for: r5v3 */
            /* JADX WARN: Type inference failed for: r5v8 */
            /* JADX WARN: Type inference failed for: r5v9 */
            /* JADX WARN: Type inference failed for: r7v3, types: [com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$g] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                /*
                    Method dump skipped, instruction units count: 388
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.t.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public t(uy0.g gVar, uy0.g gVar2, ExpiringMediaDownloader expiringMediaDownloader) {
            this.C = gVar;
            this.D = gVar2;
            this.E = expiringMediaDownloader;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D, this.E), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader", f = "ExpiringMediaDownloader.kt", l = {357}, m = "downloadThumbnailItem")
    public static final class u extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public u(Continuation<? super u> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return ExpiringMediaDownloader.this.O(null, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lty0/t;", "LRj/l$b;", "", "<anonymous>", "(Lty0/t;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$downloadThumbnailItemWithDownloader$1", f = "ExpiringMediaDownloader.kt", l = {415}, m = "invokeSuspend")
    public static final class v extends SuspendLambda implements Function2<ty0.t<? super l.b>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ Rj.l E;
        public final /* synthetic */ int F;

        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$v$a", "LPj/h0;", "LRj/l$b;", "status", "", "a", "(LRj/l$b;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements h0 {
            public final /* synthetic */ ty0.t<l.b> a;
            public final /* synthetic */ Ref.ObjectRef<b0> b;

            public a(ty0.t<? super l.b> tVar, Ref.ObjectRef<b0> objectRef) {
                this.a = tVar;
                this.b = objectRef;
            }

            public void a(l.b status) {
                Intrinsics.j(status, "status");
                this.a.c(status);
                b0 b0Var = (b0) this.b.C;
                if (b0Var == null || b0Var.g()) {
                    return;
                }
                w.a.a(this.a, (Throwable) null, 1, (Object) null);
            }
        }

        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$v$b", "", "LeA/k;", "e", "", "onEvent", "(LeA/k;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b {
            public final /* synthetic */ Ref.ObjectRef<b0> a;

            public b(Ref.ObjectRef<b0> objectRef) {
                this.a = objectRef;
            }

            @tA0.l(threadMode = ThreadMode.MAIN)
            public final void onEvent(ChatLogRelayFileTransferEvent e) {
                Intrinsics.j(e, "e");
                b0 b0Var = (b0) this.a.C;
                if (b0Var != null) {
                    b0Var.h(e);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Rj.l lVar, int i, Continuation<? super v> continuation) {
            super(2, continuation);
            this.E = lVar;
            this.F = i;
        }

        public static final Unit b(Ref.ObjectRef objectRef, b bVar) {
            ((b0) objectRef.C).a();
            Tp.a.k(bVar);
            return Unit.a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = new v(this.E, this.F, continuation);
            vVar.D = obj;
            return vVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ty0.t tVar = (ty0.t) this.D;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final b bVar = new b(objectRef);
                Tp.a.i(bVar);
                b0 b0Var = new b0(this.E.l(), this.F, new a(tVar, objectRef));
                objectRef.C = b0Var;
                b0Var.i(true);
                ((b0) objectRef.C).c(false);
                Function0 function0 = new Function0() { // from class: fu.e
                    public final Object invoke() {
                        return ExpiringMediaDownloader.v.b(objectRef, bVar);
                    }
                };
                this.C = 1;
                if (ty0.r.b(tVar, function0, this) == objF) {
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

        public final Object invoke(ty0.t<? super l.b> tVar, Continuation<? super Unit> continuation) {
            return create(tVar, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class w implements uy0.g<h> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$w$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$mapDownloadStatus$$inlined$map$1$2", f = "ExpiringMediaDownloader.kt", l = {50}, m = "emit")
            public static final class C0324a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0324a(Continuation continuation) {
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
                    boolean r0 = r6 instanceof com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.w.a.C0324a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$w$a$a r0 = (com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.w.a.C0324a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$w$a$a r0 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$w$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L62
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    Rj.l$b r5 = (Rj.l.b) r5
                    int[] r6 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.i.a
                    int r5 = r5.ordinal()
                    r5 = r6[r5]
                    if (r5 == r3) goto L57
                    r6 = 2
                    if (r5 == r6) goto L54
                    r6 = 3
                    if (r5 == r6) goto L51
                    r6 = 4
                    if (r5 == r6) goto L4e
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r5 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.NONE
                    goto L59
                L4e:
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r5 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.SUCCEED
                    goto L59
                L51:
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r5 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.EXPIRED
                    goto L59
                L54:
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r5 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.IO_EXCEPTION
                    goto L59
                L57:
                    com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r5 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.FAILED
                L59:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L62
                    return r1
                L62:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.w.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public w(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LRj/l$b;", "it", "", "<anonymous>", "(LRj/l$b;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$reportNonCrashExceptionIfNeeded$1", f = "ExpiringMediaDownloader.kt", l = {}, m = "invokeSuspend")
    public static final class x extends SuspendLambda implements Function2<l.b, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ Yt.i E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(Yt.i iVar, Continuation<? super x> continuation) {
            super(2, continuation);
            this.E = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(l.b bVar, Continuation<? super Unit> continuation) {
            return create(bVar, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            x xVar = new x(this.E, continuation);
            xVar.D = obj;
            return xVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            l.b bVar = (l.b) this.D;
            if (bVar == l.b.FAILED || bVar == l.b.IO_EXCEPTION) {
                String strName = bVar.name();
                com.kakao.talk.db.model.chatlog.c chatLog = this.E.getChatLog();
                String strR0 = chatLog != null ? chatLog.R0() : null;
                com.kakao.talk.db.model.chatlog.c chatLog2 = this.E.getChatLog();
                InterfaceC1569i.a.a(C1560c.a, new ExpiringMediaNonCrashException("Failed to download item: ViewStaus=" + strName + ", kageToken=" + strR0 + ", chatLogId=" + (chatLog2 != null ? Boxing.e(chatLog2.getId()) : null)), null, 2, null);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "LYt/f;", "list", "Luy0/g;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$g;", "<anonymous>", "(Ljava/util/List;)Luy0/g;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$requestDownloadExpiringMediaItems$1", f = "ExpiringMediaDownloader.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class y extends SuspendLambda implements Function2<List<? extends Yt.f>, Continuation<? super uy0.g<? extends DownloadItemState>>, Object> {
        public int C;
        public /* synthetic */ Object D;

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements uy0.g<DownloadItemState> {
            public final /* synthetic */ uy0.g C;

            /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$y$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0325a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$y$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$requestDownloadExpiringMediaItems$1$invokeSuspend$$inlined$map$1$2", f = "ExpiringMediaDownloader.kt", l = {50}, m = "emit")
                public static final class C0326a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0326a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0325a.this.emit(null, this);
                    }
                }

                public C0325a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.y.a.C0325a.C0326a
                        if (r0 == 0) goto L13
                        r0 = r12
                        com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$y$a$a$a r0 = (com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.y.a.C0325a.C0326a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$y$a$a$a r0 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$y$a$a$a
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r12)
                        goto L4b
                    L29:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L31:
                        kotlin.ResultKt.b(r12)
                        uy0.h r10 = r10.C
                        r5 = r11
                        Yt.f r5 = (Yt.f) r5
                        com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$g r4 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$g
                        r8 = 6
                        r9 = 0
                        r6 = 0
                        r7 = 0
                        r4.<init>(r5, r6, r7, r8, r9)
                        r0.D = r3
                        java.lang.Object r10 = r10.emit(r4, r0)
                        if (r10 != r1) goto L4b
                        return r1
                    L4b:
                        kotlin.Unit r10 = kotlin.Unit.a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.y.a.C0325a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(uy0.g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0325a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public y(Continuation<? super y> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<? extends Yt.f> list, Continuation<? super uy0.g<DownloadItemState>> continuation) {
            return create(list, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            y yVar = ExpiringMediaDownloader.this.new y(continuation);
            yVar.D = obj;
            return yVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            List list = (List) this.D;
            ExpiringMediaDownloader expiringMediaDownloader = ExpiringMediaDownloader.this;
            return expiringMediaDownloader.Z(expiringMediaDownloader.N(new a(uy0.i.a(list))));
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class z implements uy0.g<DownloadItemState> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ uy0.g D;
        public final /* synthetic */ ExpiringMediaDownloader E;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;
            public final /* synthetic */ uy0.g D;
            public final /* synthetic */ ExpiringMediaDownloader E;

            /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$z$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$saveItem$$inlined$map$1$2", f = "ExpiringMediaDownloader.kt", l = {57, 50}, m = "emit")
            public static final class C0327a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;
                public Object E;
                public Object G;
                public Object H;
                public Object I;
                public Object J;

                public C0327a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar, uy0.g gVar, ExpiringMediaDownloader expiringMediaDownloader) {
                this.C = hVar;
                this.D = gVar;
                this.E = expiringMediaDownloader;
            }

            /* JADX WARN: Code restructure failed: missing block: B:56:0x0141, code lost:
            
                if (r6.emit(r13, r14) == r1) goto L57;
             */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                /*
                    Method dump skipped, instruction units count: 327
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.z.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public z(uy0.g gVar, uy0.g gVar2, ExpiringMediaDownloader expiringMediaDownloader) {
            this.C = gVar;
            this.D = gVar2;
            this.E = expiringMediaDownloader;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D, this.E), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    public ExpiringMediaDownloader(Context context, androidx.lifecycle.B b, FragmentManager fragmentManager, a.Companion.EnumC0320a enumC0320a, List<? extends Yt.f> list) {
        Intrinsics.j(context, "context");
        Intrinsics.j(b, "lifecycleOwner");
        Intrinsics.j(fragmentManager, "fragmentManager");
        Intrinsics.j(enumC0320a, "entryPoint");
        Intrinsics.j(list, "items");
        this.context = context;
        this.lifecycleOwner = b;
        this.fragmentManager = fragmentManager;
        this.entryPoint = enumC0320a;
        List<? extends Yt.f> list2 = list;
        boolean z2 = true;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!((Yt.f) it.next()).d()) {
                        z2 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.isDeletedAll = z2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!((Yt.f) obj).d()) {
                arrayList.add(obj);
            }
        }
        this.filteredItems = arrayList;
        this.totalCount = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!((Yt.f) obj2).e()) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        long size = 0;
        while (it2.hasNext()) {
            size += ((Yt.f) it2.next()).getSize();
        }
        this.totalSize = size;
        CircleMediaProgressDialog circleMediaProgressDialogBuild = new CircleMediaProgressDialog.Companion.Builder().context(this.context).totalCount(this.totalCount).contentSize(size).build();
        this.expiringMediaDownloadDialog = circleMediaProgressDialogBuild;
        this.dialogEventChannel = ty0.j.b(-1, (ty0.a) null, (Function1) null, 6, (Object) null);
        ry0.i.d(C.a(this.lifecycleOwner), (CoroutineContext) null, (O) null, new C1904a(null), 3, (Object) null);
        this.lifecycleOwner.getLifecycle().c(new C1905b());
        circleMediaProgressDialogBuild.setListener(new c());
        circleMediaProgressDialogBuild.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: fu.b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                return ExpiringMediaDownloader.e(this.C, dialogInterface, i2, keyEvent);
            }
        });
    }

    public static final Unit J(ExpiringMediaDownloader expiringMediaDownloader) {
        expiringMediaDownloader.downloadJob = ry0.i.d(C.a(expiringMediaDownloader.lifecycleOwner), (CoroutineContext) null, (O) null, expiringMediaDownloader.new l(null), 3, (Object) null);
        return Unit.a;
    }

    public static final CharSequence U(DownloadItemState downloadItemState) {
        String string;
        Intrinsics.j(downloadItemState, "it");
        com.kakao.talk.db.model.chatlog.c chatLog = downloadItemState.getItem().getChatLog();
        return (chatLog == null || (string = Long.valueOf(chatLog.getId()).toString()) == null) ? "null" : string;
    }

    public static final CharSequence V(DownloadItemState downloadItemState) {
        String string;
        Intrinsics.j(downloadItemState, "it");
        com.kakao.talk.db.model.chatlog.c chatLog = downloadItemState.getItem().getChatLog();
        return (chatLog == null || (string = Long.valueOf(chatLog.getId()).toString()) == null) ? "null" : string;
    }

    public static final boolean e(ExpiringMediaDownloader expiringMediaDownloader, DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            return true;
        }
        ry0.i.d(C.a(expiringMediaDownloader.lifecycleOwner), (CoroutineContext) null, (O) null, expiringMediaDownloader.new d(null), 3, (Object) null);
        return true;
    }

    public final Object D(Continuation<? super Unit> continuation) {
        Object objG = ry0.i.g(d0.c(), new j(null), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final Object E(Continuation<? super Unit> continuation) {
        Object objG = ry0.i.g(d0.c(), new k(null), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void F(List<? extends Yt.f> items) throws NoWhenBranchMatchedException {
        XK.g gVarB;
        String strO;
        XK.g gVarB2;
        ArrayList arrayList = new ArrayList();
        for (Yt.f fVar : items) {
            XK.j jVarL = null;
            if (fVar instanceof Yt.i) {
                Rj.l lVarC = ((Yt.i) fVar).c();
                if (lVarC != null && (strO = lVarC.o()) != null && (gVarB2 = XK.n.a.B(strO)) != null) {
                    jVarL = gVarB2.l();
                }
            } else {
                if (!(fVar instanceof ExpiringMediaFileItem)) {
                    throw new NoWhenBranchMatchedException();
                }
                com.kakao.talk.db.model.chatlog.c chatLog = ((ExpiringMediaFileItem) fVar).getChatLog();
                if ((chatLog instanceof com.kakao.talk.db.model.chatlog.g) && (gVarB = XK.n.a.B(((com.kakao.talk.db.model.chatlog.g) chatLog).j())) != null) {
                    jVarL = gVarB.l();
                }
            }
            if (jVarL != null) {
                arrayList.add(jVarL);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((XK.j) it.next()).cancel(true);
        }
    }

    public final uy0.g<List<Yt.f>> G(List<? extends Yt.f> list) {
        return uy0.i.a(CollectionsKt.chunked(list, 30));
    }

    public final List<DownloadItemState> H(h reason) {
        List<Yt.f> list = this.filteredItems;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new DownloadItemState((Yt.f) it.next(), new ItemDownloadResult.Unknown(reason), false, 4, null));
        }
        return arrayList;
    }

    public final void I() {
        if (this.isDeletedAll) {
            this.dialogEventChannel.c(new f.ShowError(2132019508, 2132019497, true));
        } else if (com.kakao.talk.application.b.a.w(this.totalSize)) {
            fu.j.a.i(this.context, this.totalSize, new Function0() { // from class: fu.a
                public final Object invoke() {
                    return ExpiringMediaDownloader.J(this.C);
                }
            });
        } else {
            R(H(h.IO_EXCEPTION));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(com.kakao.talk.db.model.chatlog.C1900b r22, kotlin.coroutines.Continuation<? super com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h> r23) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.K(com.kakao.talk.db.model.chatlog.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(com.kakao.talk.db.model.chatlog.g r20, kotlin.coroutines.Continuation<? super com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.ItemDownloadResult.File> r21) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.L(com.kakao.talk.db.model.chatlog.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r14 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(Yt.ExpiringMediaFileItem r13, kotlin.coroutines.Continuation<? super com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.ItemDownloadResult.File> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.s
            if (r0 == 0) goto L13
            r0 = r14
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$s r0 = (com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.s) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$s r0 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$s
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L38
            if (r2 == r3) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.b(r14)
            goto L6e
        L2c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L34:
            kotlin.ResultKt.b(r14)
            return r14
        L38:
            kotlin.ResultKt.b(r14)
            com.kakao.talk.db.model.chatlog.c r13 = r13.getChatLog()
            if (r13 != 0) goto L4f
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$File r5 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$File
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r6 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.NOT_FOUND
            r10 = 14
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        L4f:
            boolean r14 = r13 instanceof com.kakao.talk.db.model.chatlog.g
            if (r14 == 0) goto L5f
            com.kakao.talk.db.model.chatlog.g r13 = (com.kakao.talk.db.model.chatlog.g) r13
            r0.E = r3
            java.lang.Object r12 = r12.L(r13, r0)
            if (r12 != r1) goto L5e
            goto L6d
        L5e:
            return r12
        L5f:
            boolean r14 = r13 instanceof com.kakao.talk.db.model.chatlog.C1900b
            if (r14 == 0) goto L7d
            com.kakao.talk.db.model.chatlog.b r13 = (com.kakao.talk.db.model.chatlog.C1900b) r13
            r0.E = r4
            java.lang.Object r14 = r12.K(r13, r0)
            if (r14 != r1) goto L6e
        L6d:
            return r1
        L6e:
            r1 = r14
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r1 = (com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h) r1
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$File r0 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$File
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 14
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L7d:
            Zq.c r12 = ry0.C1560c.a
            com.kakao.talk.drawer.expiring.ExpiringMediaNonCrashException r14 = new com.kakao.talk.drawer.expiring.ExpiringMediaNonCrashException
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getSimpleName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unsupported chat log type for file download: "
            r0.append(r1)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r14.<init>(r13)
            r13 = 0
            ry0.InterfaceC1569i.a.a(r12, r14, r13, r4, r13)
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$File r5 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$File
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r6 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.NOT_FOUND
            r10 = 14
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.M(Yt.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final uy0.g<DownloadItemState> N(uy0.g<DownloadItemState> gVar) {
        return new t(gVar, gVar, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O(Yt.i r7, kotlin.coroutines.Continuation<? super com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.ItemDownloadResult.Media> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.u
            if (r0 == 0) goto L13
            r0 = r8
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$u r0 = (com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.u) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$u r0 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$u
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            r7 = r6
            Yt.i r7 = (Yt.i) r7
            kotlin.ResultKt.b(r8)
            goto L91
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.b(r8)
            com.kakao.talk.db.model.chatlog.c r8 = r7.getChatLog()
            Rj.l r2 = r7.c()
            if (r8 == 0) goto Laf
            if (r2 != 0) goto L46
            goto Laf
        L46:
            java.io.File r4 = r2.j()
            if (r4 == 0) goto L5e
            boolean r4 = L00.Z0.q(r4)
            if (r4 == 0) goto L5e
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media r6 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r8 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.SUCCEED
            android.net.Uri r7 = r7.g()
            r6.<init>(r8, r7)
            return r6
        L5e:
            boolean r4 = r7 instanceof Yt.ExpiringMediaPhotoItem
            if (r4 == 0) goto L6a
            r4 = r7
            Yt.h r4 = (Yt.ExpiringMediaPhotoItem) r4
            int r4 = r4.getPositionOfMultiPhoto()
            goto L6b
        L6a:
            r4 = 0
        L6b:
            Mj.g$a r5 = Mj.g.a
            Mj.c r8 = r5.a(r8, r4)
            com.kakao.talk.widget.MediaDownloadStatus r8 = r8.b()
            com.kakao.talk.widget.MediaDownloadStatus r5 = com.kakao.talk.widget.MediaDownloadStatus.DOWNLOADED
            if (r8 == r5) goto La3
            uy0.g r8 = r6.P(r2, r4)
            uy0.g r8 = r6.W(r8, r7)
            uy0.g r6 = r6.S(r8)
            r0.C = r7
            r0.F = r3
            r8 = 0
            java.lang.Object r8 = uy0.i.x0(r6, r8, r0, r3, r8)
            if (r8 != r1) goto L91
            return r1
        L91:
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r6 = kotlin.collections.CollectionsKt.last(r8)
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r6 = (com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h) r6
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media r8 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media
            android.net.Uri r7 = r7.g()
            r8.<init>(r6, r7)
            return r8
        La3:
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media r6 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r8 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.SUCCEED
            android.net.Uri r7 = r7.g()
            r6.<init>(r8, r7)
            return r6
        Laf:
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media r6 = new com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$ItemDownloadResult$Media
            com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$h r8 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.h.NOT_FOUND
            android.net.Uri r7 = r7.g()
            r6.<init>(r8, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.O(Yt.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final uy0.g<l.b> P(Rj.l mediaViewItem, int position) {
        return uy0.i.V(uy0.i.g(new v(mediaViewItem, position, null)), d0.b());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void Q(f event) throws NoWhenBranchMatchedException {
        if (event instanceof f.ShowResult) {
            a.INSTANCE.a(((f.ShowResult) event).a(), this.entryPoint).show(this.fragmentManager, "expiringMediaSaveAllResultBottomSheetDialog");
        } else {
            if (!(event instanceof f.ShowError)) {
                throw new NoWhenBranchMatchedException();
            }
            f.ShowError showError = (f.ShowError) event;
            b.a.U(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, this.context, null, 2, null).e0(showError.getTitle()).E(showError.getMessage()).w(showError.getDismissItemClick()), 2132017165, null, 2, null).k0();
        }
    }

    public final void R(List<DownloadItemState> list) {
        boolean z2;
        List<DownloadItemState> list2 = list;
        ArrayList<DownloadResult> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((DownloadItemState) it.next()).e());
        }
        if (arrayList.isEmpty()) {
            z2 = false;
        } else {
            for (DownloadResult downloadResult : arrayList) {
                if (!downloadResult.i() && !downloadResult.c()) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((DownloadResult) it2.next()).getItemDownloadResult().getStatus() != h.IO_EXCEPTION) {
                    if (z2) {
                        EnumC1925a.C072.action(19).h();
                        this.dialogEventChannel.c(new f.ShowError(2132019508, 2132019503, false));
                        T(list);
                        return;
                    }
                }
            }
        }
        ty0.k.b(this.dialogEventChannel.c(new f.ShowResult(arrayList)));
    }

    public final uy0.g<h> S(uy0.g<? extends l.b> gVar) {
        return new w(gVar);
    }

    public final void T(List<DownloadItemState> list) {
        List<DownloadItemState> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            DownloadResult downloadResultE = ((DownloadItemState) obj).e();
            if (!downloadResultE.i() && !downloadResultE.c()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((DownloadItemState) obj2).e().h()) {
                arrayList2.add(obj2);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[Expiring media download failed]\n");
        sb.append("Failed item Ids: " + CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: fu.c
            public final Object invoke(Object obj3) {
                return ExpiringMediaDownloader.U((ExpiringMediaDownloader.DownloadItemState) obj3);
            }
        }, 31, (Object) null) + "\n");
        sb.append("NotEnoughSpace item Ids: " + CollectionsKt.joinToString$default(arrayList2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: fu.d
            public final Object invoke(Object obj3) {
                return ExpiringMediaDownloader.V((ExpiringMediaDownloader.DownloadItemState) obj3);
            }
        }, 31, (Object) null) + "\n");
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        InterfaceC1569i.a.a(C1560c.a, new ExpiringMediaNonCrashException(string), null, 2, null);
    }

    public final uy0.g<l.b> W(uy0.g<? extends l.b> gVar, Yt.i iVar) {
        return uy0.i.e0(gVar, new x(iVar, null));
    }

    public final uy0.g<DownloadItemState> X(List<? extends Yt.f> items) {
        return uy0.i.V(uy0.i.L(G(items), new y(null)), d0.b());
    }

    public final boolean Y(ExpiringMediaFileItem item, ItemDownloadResult itemDownloadResult) {
        ItemDownloadResult.File file;
        File tempFile;
        String tokenStr;
        if (!(itemDownloadResult instanceof ItemDownloadResult.File)) {
            return false;
        }
        if (item.getChatLog() instanceof C1900b) {
            return true;
        }
        if (!(item.getChatLog() instanceof com.kakao.talk.db.model.chatlog.g) || (tempFile = (file = (ItemDownloadResult.File) itemDownloadResult).getTempFile()) == null || (tokenStr = file.getTokenStr()) == null) {
            return false;
        }
        try {
            r0.a.d0(tokenStr, Uri.fromFile(tempFile));
            return true;
        } catch (Exception e) {
            e.getMessage();
            InterfaceC1569i.a.a(C1560c.a, new ExpiringMediaNonCrashException("Failed to save file item: " + e.getMessage(), e), null, 2, null);
            return false;
        }
    }

    public final uy0.g<DownloadItemState> Z(uy0.g<DownloadItemState> gVar) {
        return new z(gVar, gVar, this);
    }

    public final Object a0(Yt.i iVar, Continuation<? super Boolean> continuation) {
        ry0.p pVar = new ry0.p(IntrinsicsKt__IntrinsicsJvmKt.c(continuation), 1);
        pVar.A();
        Rj.l lVarC = iVar.c();
        File fileJ = lVarC != null ? lVarC.j() : null;
        if (fileJ == null || !Z0.q(fileJ)) {
            Result.Companion companion = Result.D;
            pVar.resumeWith(Result.b(Boxing.a(false)));
        } else {
            A a = new A(pVar, null);
            if (iVar instanceof ExpiringMediaPhotoItem) {
                C3283d.m(C3283d.a, null, kotlin.collections.i.listOf(fileJ.getAbsolutePath()), a, 1, null);
            } else if (iVar instanceof ExpiringMediaVideoItem) {
                C3283d c3283d = C3283d.a;
                String absolutePath = fileJ.getAbsolutePath();
                Intrinsics.i(absolutePath, "getAbsolutePath(...)");
                C3283d.r(c3283d, null, absolutePath, a, 1, null);
            }
        }
        Object objT = pVar.t();
        if (objT == rx0.a.f()) {
            DebugProbesKt.c(continuation);
        }
        return objT;
    }

    public final Object b0(Continuation<? super Unit> continuation) {
        Object objG = ry0.i.g(d0.c(), new B(null), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final h c0(XK.h hVar) {
        int i2 = i.b[hVar.ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? h.FAILED : h.CANCELED : h.EXPIRED : h.SUCCEED;
    }

    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "Landroid/os/Parcelable;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "getStatus", "()Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "status", "File", "Media", "Unknown", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult$File;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult$Media;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult$Unknown;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ItemDownloadResult extends Parcelable {

        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult$Media;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "status", "Landroid/net/Uri;", "thumbnail", "<init>", "(Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;Landroid/net/Uri;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "getStatus", "()Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "D", "Landroid/net/Uri;", "a", "()Landroid/net/Uri;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Media implements ItemDownloadResult {
            public static final Parcelable.Creator<Media> CREATOR = new a();

            /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
            public final h status;

            /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
            public final Uri thumbnail;

            /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<Media> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Media createFromParcel(Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    return new Media(h.valueOf(parcel.readString()), (Uri) parcel.readParcelable(Media.class.getClassLoader()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Media[] newArray(int i) {
                    return new Media[i];
                }
            }

            public Media(h hVar, Uri uri) {
                Intrinsics.j(hVar, "status");
                Intrinsics.j(uri, "thumbnail");
                this.status = hVar;
                this.thumbnail = uri;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Uri getThumbnail() {
                return this.thumbnail;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Media)) {
                    return false;
                }
                Media media = (Media) other;
                return this.status == media.status && Intrinsics.e(this.thumbnail, media.thumbnail);
            }

            @Override // com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.ItemDownloadResult
            public h getStatus() {
                return this.status;
            }

            public int hashCode() {
                return (this.status.hashCode() * 31) + this.thumbnail.hashCode();
            }

            public String toString() {
                return "Media(status=" + this.status + ", thumbnail=" + this.thumbnail + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.j(dest, "dest");
                dest.writeString(this.status.name());
                dest.writeParcelable(this.thumbnail, flags);
            }
        }

        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult$Unknown;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "status", "<init>", "(Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "getStatus", "()Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unknown implements ItemDownloadResult {
            public static final Parcelable.Creator<Unknown> CREATOR = new a();

            /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
            public final h status;

            /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<Unknown> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Unknown createFromParcel(Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    return new Unknown(h.valueOf(parcel.readString()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Unknown[] newArray(int i) {
                    return new Unknown[i];
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public Unknown() {
                h hVar = null;
                this(hVar, 1, hVar);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Unknown) && this.status == ((Unknown) other).status;
            }

            @Override // com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.ItemDownloadResult
            public h getStatus() {
                return this.status;
            }

            public int hashCode() {
                return this.status.hashCode();
            }

            public String toString() {
                return "Unknown(status=" + this.status + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.j(dest, "dest");
                dest.writeString(this.status.name());
            }

            public Unknown(h hVar) {
                Intrinsics.j(hVar, "status");
                this.status = hVar;
            }

            public /* synthetic */ Unknown(h hVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? h.NONE : hVar);
            }
        }

        h getStatus();

        /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult$File;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "status", "Ljava/io/File;", "tempFile", "", "fileName", "tokenStr", "<init>", "(Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "getStatus", "()Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$h;", "D", "Ljava/io/File;", "b", "()Ljava/io/File;", "E", "Ljava/lang/String;", "a", "F", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class File implements ItemDownloadResult {
            public static final Parcelable.Creator<File> CREATOR = new a();

            /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
            public final h status;

            /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
            public final java.io.File tempFile;

            /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
            public final String fileName;

            /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
            public final String tokenStr;

            /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<File> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final File createFromParcel(Parcel parcel) {
                    Intrinsics.j(parcel, "parcel");
                    return new File(h.valueOf(parcel.readString()), (java.io.File) parcel.readSerializable(), parcel.readString(), parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final File[] newArray(int i) {
                    return new File[i];
                }
            }

            public File(h hVar, java.io.File file, String str, String str2) {
                Intrinsics.j(hVar, "status");
                this.status = hVar;
                this.tempFile = file;
                this.fileName = str;
                this.tokenStr = str2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final java.io.File getTempFile() {
                return this.tempFile;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getTokenStr() {
                return this.tokenStr;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof File)) {
                    return false;
                }
                File file = (File) other;
                return this.status == file.status && Intrinsics.e(this.tempFile, file.tempFile) && Intrinsics.e(this.fileName, file.fileName) && Intrinsics.e(this.tokenStr, file.tokenStr);
            }

            @Override // com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.ItemDownloadResult
            public h getStatus() {
                return this.status;
            }

            public int hashCode() {
                int iHashCode = this.status.hashCode() * 31;
                java.io.File file = this.tempFile;
                int iHashCode2 = (iHashCode + (file == null ? 0 : file.hashCode())) * 31;
                String str = this.fileName;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.tokenStr;
                return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "File(status=" + this.status + ", tempFile=" + this.tempFile + ", fileName=" + this.fileName + ", tokenStr=" + this.tokenStr + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.j(dest, "dest");
                dest.writeString(this.status.name());
                dest.writeSerializable(this.tempFile);
                dest.writeString(this.fileName);
                dest.writeString(this.tokenStr);
            }

            public /* synthetic */ File(h hVar, java.io.File file, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(hVar, (i & 2) != 0 ? null : file, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
            }
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$g, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaDownloader.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$g;", "", "LYt/f;", "item", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "itemDownloadResult", "", "saveResult", "<init>", "(LYt/f;Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;Z)V", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$DownloadResult;", "e", "()Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$DownloadResult;", "a", "(LYt/f;Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;Z)Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "LYt/f;", "c", "()LYt/f;", "b", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "d", "()Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$ItemDownloadResult;", "Z", "getSaveResult", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DownloadItemState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Yt.f item;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final ItemDownloadResult itemDownloadResult;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean saveResult;

        public DownloadItemState(Yt.f fVar, ItemDownloadResult itemDownloadResult, boolean z) {
            Intrinsics.j(fVar, "item");
            Intrinsics.j(itemDownloadResult, "itemDownloadResult");
            this.item = fVar;
            this.itemDownloadResult = itemDownloadResult;
            this.saveResult = z;
        }

        public static /* synthetic */ DownloadItemState b(DownloadItemState downloadItemState, Yt.f fVar, ItemDownloadResult itemDownloadResult, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                fVar = downloadItemState.item;
            }
            if ((i & 2) != 0) {
                itemDownloadResult = downloadItemState.itemDownloadResult;
            }
            if ((i & 4) != 0) {
                z = downloadItemState.saveResult;
            }
            return downloadItemState.a(fVar, itemDownloadResult, z);
        }

        public final DownloadItemState a(Yt.f item, ItemDownloadResult itemDownloadResult, boolean saveResult) {
            Intrinsics.j(item, "item");
            Intrinsics.j(itemDownloadResult, "itemDownloadResult");
            return new DownloadItemState(item, itemDownloadResult, saveResult);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Yt.f getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final ItemDownloadResult getItemDownloadResult() {
            return this.itemDownloadResult;
        }

        public final DownloadResult e() {
            return new DownloadResult(this.item.getSize(), this.itemDownloadResult, this.saveResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadItemState)) {
                return false;
            }
            DownloadItemState downloadItemState = (DownloadItemState) other;
            return Intrinsics.e(this.item, downloadItemState.item) && Intrinsics.e(this.itemDownloadResult, downloadItemState.itemDownloadResult) && this.saveResult == downloadItemState.saveResult;
        }

        public int hashCode() {
            return (((this.item.hashCode() * 31) + this.itemDownloadResult.hashCode()) * 31) + Boolean.hashCode(this.saveResult);
        }

        public String toString() {
            return "DownloadItemState(item=" + this.item + ", itemDownloadResult=" + this.itemDownloadResult + ", saveResult=" + this.saveResult + ")";
        }

        public /* synthetic */ DownloadItemState(Yt.f fVar, ItemDownloadResult itemDownloadResult, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                h hVar = null;
                itemDownloadResult = new ItemDownloadResult.Unknown(hVar, 1, hVar);
            }
            this(fVar, itemDownloadResult, (i & 4) != 0 ? false : z);
        }
    }
}
