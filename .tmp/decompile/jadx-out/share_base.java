package com.kakao.talk.activity;

import Er.C11545a;
import Fp.AbstractC11945k;
import Fp.C11949o;
import IZ.a2;
import L00.A2;
import L00.C14845o2;
import Mp.C15492b;
import S2.Z0;
import Tp.C19380a;
import Xp.C21386d;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.kakao.talk.activity.i;
import com.kakao.talk.activity.main.MainActivity;
import com.kakao.talk.application.App;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.media.pickimage.s;
import com.kakao.talk.model.kakaolink.KakaoLinkSpec;
import com.kakao.talk.model.media.FileItem;
import com.kakao.talk.studio.R;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.util.l;
import com.kakao.talk.widget.tab.SlidingTabLayout;
import com.raonsecure.oms.auth.q.oms_jb;
import dr.EnumC28170a;
import eA.C28470a;
import es.C29847s;
import i50.C32612b;
import iy0.C33636s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import qr.Z;
import rx0.C41451a;
import ry0.C41475N;
import ry0.C41494d0;
import ry0.C41503i;
import ry0.C41507k;
import ry0.InterfaceC41474M;
import sr.C42306H;
import wm.C46144a;

/* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u00012\u00020\u0002:\u0001gB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0017\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J%\u0010\"\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J/\u0010%\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u00142\f\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0003¢\u0006\u0004\b'\u0010\u0004J\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010.\u001a\u00020\u0010*\u00020-H\u0002¢\u0006\u0004\b.\u0010/J.\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0082@¢\u0006\u0004\b0\u00101J'\u00106\u001a\u0002052\u0006\u00102\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J)\u0010<\u001a\u00020:2\u0006\u00102\u001a\u00020 2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J)\u0010>\u001a\u00020\u00102\u0006\u00102\u001a\u00020 2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b>\u0010?J)\u0010@\u001a\u00020\u00102\u0006\u00102\u001a\u00020 2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b@\u0010?J\u0019\u0010B\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0005H\u0017¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020\u0005H\u0014¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0014¢\u0006\u0004\bF\u0010\u0004J\u0017\u0010I\u001a\u00020\u00052\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0005H\u0014¢\u0006\u0004\bK\u0010\u0004J\u000f\u0010L\u001a\u00020\u0010H$¢\u0006\u0004\bL\u0010\u0012J\u000f\u0010M\u001a\u00020\u0007H\u0016¢\u0006\u0004\bM\u0010,R\u0016\u0010P\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010OR\u0016\u0010\\\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010OR\u001b\u0010a\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010U\u001a\u0004\b_\u0010`R\u001a\u0010f\u001a\u00020b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010c\u001a\u0004\bd\u0010e¨\u0006h"}, d2 = {"Lcom/kakao/talk/activity/f;", "Lcom/kakao/talk/activity/e;", "Lcom/kakao/talk/activity/i;", "<init>", "()V", "", "O5", "", "color", "W5", "(I)V", "LFp/k;", "connection", "a6", "(LFp/k;)V", "U5", "", "C5", "()Z", "E5", "Landroid/content/Intent;", "intent", "isCanceled", "Z5", "(Landroid/content/Intent;Z)V", "T5", "(Landroid/content/Intent;)V", "G5", "(Landroid/content/Intent;)Landroid/content/Intent;", "D5", "actionSendIntent", "", "Landroid/net/Uri;", "uris", "N5", "(Landroid/content/Intent;Ljava/util/List;)V", "uriList", "b6", "(Landroid/content/Intent;Landroid/content/Intent;Ljava/util/List;)V", "V5", "J5", "(Landroid/content/Intent;)Ljava/util/List;", "Y5", "H5", "()I", "Landroid/os/Bundle;", "P5", "(Landroid/os/Bundle;)Z", "F5", "(Ljava/util/List;Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uri", "Lcom/kakao/talk/model/media/FileItem;", "fileItem", "Lcom/kakao/talk/activity/f$a;", "K5", "(Landroid/net/Uri;Landroid/content/Intent;Lcom/kakao/talk/model/media/FileItem;)Lcom/kakao/talk/activity/f$a;", "LFp/k$b;", "shareContentType", "", "intentType", "L5", "(Landroid/net/Uri;LFp/k$b;Ljava/lang/String;)Ljava/lang/String;", "R5", "(Landroid/net/Uri;LFp/k$b;Ljava/lang/String;)Z", "Q5", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onResume", "onPause", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "i5", "X5", "getStatusBarColor", "T", "Z", "isLocked", "U", "isDialogCanceled", "Landroid/app/Dialog;", "V", "Lkotlin/Lazy;", "M5", "()Landroid/app/Dialog;", "waitingDialog", "W", "isFirstResume", "X", "isIntentProcessing", "Les/s;", "Y", "I5", "()Les/s;", "binding", "Lcom/kakao/talk/activity/i$a;", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class f extends e implements i {

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    public boolean isLocked;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    public boolean isDialogCanceled;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public volatile boolean isIntentProcessing;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public final Lazy waitingDialog = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xd.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return com.kakao.talk.activity.f.c6(this.f122574C);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public boolean isFirstResume = true;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public final Lazy binding = LazyKt__LazyJVMKt.b(new Function0() { // from class: Xd.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return com.kakao.talk.activity.f.B5(this.f122575C);
        }
    });

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public final i.a themeApplyType = i.a.ALL;

    /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/activity/f$a;", "", "c", oms_jb.f259410s, "a", "Lcom/kakao/talk/activity/f$a$a;", "Lcom/kakao/talk/activity/f$a$b;", "Lcom/kakao/talk/activity/f$a$c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: com.kakao.talk.activity.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/activity/f$a$a;", "Lcom/kakao/talk/activity/f$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class C4173a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C4173a f176470a = new C4173a();

            public boolean equals(Object other) {
                return this == other || (other instanceof C4173a);
            }

            public int hashCode() {
                return 2015621423;
            }

            public String toString() {
                return "InValid";
            }
        }

        /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/activity/f$a$b;", "Lcom/kakao/talk/activity/f$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f176471a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -176089648;
            }

            public String toString() {
                return "InValidSize";
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.activity.f$a$c, reason: from toString */
        /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/activity/f$a$c;", "Lcom/kakao/talk/activity/f$a;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "()Landroid/net/Uri;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Valid implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final Uri uri;

            public Valid(Uri uri) {
                Intrinsics.j(uri, "uri");
                this.uri = uri;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Uri getUri() {
                return this.uri;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Valid) && Intrinsics.e(this.uri, ((Valid) other).uri);
            }

            public int hashCode() {
                return this.uri.hashCode();
            }

            public String toString() {
                return "Valid(uri=" + this.uri + ")";
            }
        }
    }

    /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "Landroid/net/Uri;", "<anonymous>", "(Lry0/M;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.activity.BaseIntentFilterActivity$filterAndGetValidUriList$2", f = "BaseIntentFilterActivity.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<InterfaceC41474M, Continuation<? super List<? extends Uri>>, Object> {

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f176473C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public final /* synthetic */ Intent f176474D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public final /* synthetic */ f f176475E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public final /* synthetic */ List<Uri> f176476F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Intent intent, f fVar, List<? extends Uri> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f176474D = intent;
            this.f176475E = fVar;
            this.f176476F = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f176474D, this.f176475E, this.f176476F, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws com.kakao.talk.connection.exception.ConnectValidationException {
            /*
                Method dump skipped, instruction units count: 516
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.activity.f.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC41474M interfaceC41474M, Continuation<? super List<? extends Uri>> continuation) {
            return ((b) create(interfaceC41474M, continuation)).invokeSuspend(Unit.f309540a);
        }
    }

    /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.activity.BaseIntentFilterActivity$verifyUriAndHandleSharingIntent$1", f = "BaseIntentFilterActivity.kt", l = {358, 363, 370, 382}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<InterfaceC41474M, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public Object f176477C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public Object f176478D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f176479E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public /* synthetic */ Object f176480F;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ Intent f176482H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public final /* synthetic */ List<Uri> f176483I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public final /* synthetic */ Intent f176484J;

        /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.activity.BaseIntentFilterActivity$verifyUriAndHandleSharingIntent$1$1$1", f = "BaseIntentFilterActivity.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<InterfaceC41474M, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            public int f176485C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            public final /* synthetic */ f f176486D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(f fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f176486D = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f176486D, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C41451a.f();
                if (this.f176485C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                this.f176486D.M5().show();
                return Unit.f309540a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC41474M interfaceC41474M, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC41474M, continuation)).invokeSuspend(Unit.f309540a);
            }
        }

        /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.activity.BaseIntentFilterActivity$verifyUriAndHandleSharingIntent$1$2$1", f = "BaseIntentFilterActivity.kt", l = {}, m = "invokeSuspend")
        public static final class b extends SuspendLambda implements Function2<InterfaceC41474M, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            public int f176487C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            public final /* synthetic */ f f176488D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            public final /* synthetic */ Intent f176489E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(f fVar, Intent intent, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f176488D = fVar;
                this.f176489E = intent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f176488D, this.f176489E, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C41451a.f();
                if (this.f176487C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                f fVar = this.f176488D;
                fVar.Z5(this.f176489E, fVar.isDialogCanceled);
                return Unit.f309540a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC41474M interfaceC41474M, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC41474M, continuation)).invokeSuspend(Unit.f309540a);
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.activity.f$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseIntentFilterActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.activity.BaseIntentFilterActivity$verifyUriAndHandleSharingIntent$1$4$1", f = "BaseIntentFilterActivity.kt", l = {}, m = "invokeSuspend")
        public static final class C4174c extends SuspendLambda implements Function2<InterfaceC41474M, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            public int f176490C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            public final /* synthetic */ f f176491D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C4174c(f fVar, Continuation<? super C4174c> continuation) {
                super(2, continuation);
                this.f176491D = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C4174c(this.f176491D, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C41451a.f();
                if (this.f176490C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                this.f176491D.M5().dismiss();
                return Unit.f309540a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC41474M interfaceC41474M, Continuation<? super Unit> continuation) {
                return ((C4174c) create(interfaceC41474M, continuation)).invokeSuspend(Unit.f309540a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Intent intent, List<? extends Uri> list, Intent intent2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f176482H = intent;
            this.f176483I = list;
            this.f176484J = intent2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = f.this.new c(this.f176482H, this.f176483I, this.f176484J, continuation);
            cVar.f176480F = obj;
            return cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00da A[PHI: r1
          0x00da: PHI (r1v3 java.lang.Object) = (r1v2 java.lang.Object), (r1v2 java.lang.Object), (r1v11 java.lang.Object) binds: [B:36:0x00b1, B:38:0x00d7, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0102  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 290
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.activity.f.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC41474M interfaceC41474M, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC41474M, continuation)).invokeSuspend(Unit.f309540a);
        }
    }

    public static final C29847s B5(f fVar) {
        return C29847s.c(fVar.getLayoutInflater());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Dialog M5() {
        return (Dialog) this.waitingDialog.getValue();
    }

    private final void O5() {
        if (!C5()) {
            finish();
            return;
        }
        if (this.isIntentProcessing || isFinishing() || !X5() || !HU.h.f36700a.G()) {
            return;
        }
        if (E5()) {
            finish();
        } else {
            D5();
        }
    }

    public static final void S5(f fVar) {
        if (C32612b.f295635a.c()) {
            return;
        }
        a2.Companion companion = a2.INSTANCE;
        if (companion.c().Q(fVar, 2131236044)) {
            fVar.I5().f280763f.setVisibility(4);
            ThemeImageView themeImageView = fVar.I5().f280759b;
            themeImageView.setVisibility(0);
            themeImageView.setImageDrawable(a2.J(companion.c(), fVar, 2131236044, 0, null, false, 28, null));
        }
    }

    public static final Dialog c6(final f fVar) {
        Dialog dialogU = C42306H.u(fVar, null, false, 6, null);
        dialogU.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: Xd.q
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                com.kakao.talk.activity.f.d6(this.f122576C, dialogInterface);
            }
        });
        return dialogU;
    }

    public static final void d6(f fVar, DialogInterface dialogInterface) {
        fVar.isDialogCanceled = true;
        fVar.finish();
    }

    public final boolean C5() {
        if (!A2.f57207a.d()) {
            return false;
        }
        try {
            com.kakao.talk.application.b.f182754a.j(this);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void D5() {
        String type;
        try {
            AbstractC11945k.Companion companion = AbstractC11945k.INSTANCE;
            Intent intent = getIntent();
            Intrinsics.i(intent, "getIntent(...)");
            AbstractC11945k abstractC11945kJ = companion.j(intent);
            if (abstractC11945kJ != null) {
                a6(abstractC11945kJ);
            } else {
                abstractC11945kJ = null;
            }
            if (abstractC11945kJ == null) {
                Y5();
                finish();
                return;
            }
            Intent intentI = abstractC11945kJ.i(this);
            Intent intentG5 = G5(intentI);
            List<Uri> listJ5 = J5(intentG5);
            if (intentG5 != null && !listJ5.isEmpty() && (type = getIntent().getType()) != null && !StringsKt__StringsKt.z0(type)) {
                b6(intentI, intentG5, listJ5);
                return;
            }
            Z5(intentI, false);
        } catch (ConnectValidationException e7) {
            Z.h(e7.c(), 0, this, 2, null);
            finish();
        } catch (KakaoLinkSpec.KakaoLinkParseException unused) {
            Z.g(R.string.error_message_for_unsupport_sendable_type, 0, this, 0L, 10, null);
            finish();
        } catch (SecurityException unused2) {
            Z.g(R.string.message_for_file_read_fail, 0, null, 0L, 14, null);
            finish();
        }
    }

    public final boolean E5() {
        Uri data = getIntent().getData();
        return data != null && C11545a.m(data, this, C46144a.f378146a.d(), false);
    }

    public final Object F5(List<? extends Uri> list, Intent intent, Continuation<? super List<? extends Uri>> continuation) throws ConnectValidationException {
        return C41503i.g(C41494d0.b(), new b(intent, this, list, null), continuation);
    }

    public final Intent G5(Intent intent) {
        if (intent == null) {
            return null;
        }
        Intent intent2 = (Intent) D2.c.c(intent, "EXTRA_SEND_INTENT", Intent.class);
        if (intent2 != null) {
            intent = intent2;
        }
        Intent intent3 = (Intent) D2.c.c(intent, "ConnectManager.ACTION_SEND_INTENT", Intent.class);
        if (intent3 != null) {
            return intent3;
        }
        return null;
    }

    public final int H5() {
        a2.Companion companion = a2.INSTANCE;
        return (companion.c().c0() || companion.c().e0()) ? Color.parseColor("#121212") : Color.parseColor("#FAE100");
    }

    public final C29847s I5() {
        return (C29847s) this.binding.getValue();
    }

    public final List<Uri> J5(Intent intent) {
        List<Uri> listListOf;
        if (intent == null || !intent.hasExtra("android.intent.extra.STREAM")) {
            return CollectionsKt.emptyList();
        }
        if (Intrinsics.e("android.intent.action.SEND_MULTIPLE", intent.getAction())) {
            ArrayList arrayListB = D2.c.b(intent, "android.intent.extra.STREAM", Uri.class);
            return arrayListB != null ? arrayListB : CollectionsKt.emptyList();
        }
        Uri uri = (Uri) D2.c.c(intent, "android.intent.extra.STREAM", Uri.class);
        return (uri == null || (listListOf = kotlin.collections.i.listOf(uri)) == null) ? CollectionsKt.emptyList() : listListOf;
    }

    public final a K5(Uri uri, Intent intent, FileItem fileItem) {
        boolean zQ2 = Intrinsics.e(intent.getType(), "ConnectManager.ACTION_TYPE_SEND") ? l.Q(fileItem) : l.P(fileItem);
        if (!zQ2) {
            if (zQ2) {
                throw new NoWhenBranchMatchedException();
            }
            return a.C4173a.f176470a;
        }
        long jH2 = s.h(fileItem);
        if (jH2 < C21386d.f123605b.B().getTrailerInfo().getVideoUpMaxSize()) {
            return new a.Valid(uri);
        }
        s.G(fileItem.a(), jH2);
        return a.b.f176471a;
    }

    public final String L5(Uri uri, AbstractC11945k.b shareContentType, String intentType) {
        int iB2 = com.kakao.talk.util.g.b(uri);
        char c7 = 0;
        if (iB2 != 0 && iB2 != 1 && iB2 == 2) {
            c7 = 2;
        }
        String strS = c7 != 0 ? c7 != 2 ? l.s(uri) : l.s(uri) : R5(uri, shareContentType, intentType) ? l.F(uri) : Q5(uri, shareContentType, intentType) ? l.t(uri) : l.s(uri);
        Intrinsics.i(strS, "let(...)");
        return strS;
    }

    public final void N5(Intent actionSendIntent, List<? extends Uri> uris) {
        Iterator<T> it = uris.iterator();
        while (it.hasNext()) {
            C14845o2.f57584a.C(this, actionSendIntent, (Uri) it.next());
        }
        C14845o2.f57584a.B(App.INSTANCE.a(), uris);
    }

    public final boolean P5(Bundle bundle) {
        return bundle.getInt("EXTRA_CHAT_MESSAGE_TYPE_VALUE") > 0;
    }

    public final boolean Q5(Uri uri, AbstractC11945k.b shareContentType, String intentType) {
        String strP;
        if (shareContentType != AbstractC11945k.b.Image && (intentType == null || !C33636s.W(intentType, "image", true))) {
            String string = uri.toString();
            Intrinsics.i(string, "toString(...)");
            String path = MediaStore.Video.Media.EXTERNAL_CONTENT_URI.getPath();
            if (path == null) {
                path = "";
            }
            if (!StringsKt__StringsKt.f0(string, path, false, 2, null) && ((strP = l.b.p(App.INSTANCE.a(), uri)) == null || !C33636s.W(strP, "image", true))) {
                return false;
            }
        }
        return true;
    }

    public final boolean R5(Uri uri, AbstractC11945k.b shareContentType, String intentType) {
        String strP;
        if (shareContentType != AbstractC11945k.b.Video && (intentType == null || !C33636s.W(intentType, "video", true))) {
            String string = uri.toString();
            Intrinsics.i(string, "toString(...)");
            String path = MediaStore.Video.Media.EXTERNAL_CONTENT_URI.getPath();
            if (path == null) {
                path = "";
            }
            if (!StringsKt__StringsKt.f0(string, path, false, 2, null) && ((strP = l.b.p(App.INSTANCE.a(), uri)) == null || !C33636s.W(strP, "video", true))) {
                return false;
            }
        }
        return true;
    }

    public final void T5(Intent intent) {
        String stringExtra = intent.getStringExtra("share_type");
        if (stringExtra != null) {
            intent.putExtra("share_type", stringExtra);
        }
        int intExtra = intent.getIntExtra("action_type", 0);
        if (intExtra > 0) {
            intent.putExtra("action_type", intExtra);
        }
    }

    public final void U5() {
        CoordinatorLayout root = I5().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        I4(root, false);
        if (C32612b.f295635a.c()) {
            ThemeImageView splash = I5().f280763f;
            Intrinsics.i(splash, "splash");
            splash.setVisibility(8);
            ThemeImageView bg2 = I5().f280759b;
            Intrinsics.i(bg2, "bg");
            bg2.setVisibility(0);
            I5().f280759b.setImageDrawable(new ColorDrawable(H5()));
        }
    }

    public final void V5() {
        Window window = M5().getWindow();
        if (window != null) {
            window.setStatusBarColor(H5());
            window.setNavigationBarColor(H5());
            a2.Companion companion = a2.INSTANCE;
            boolean z11 = (companion.c().c0() || companion.c().e0()) ? false : true;
            new Z0(window, window.getDecorView()).d(z11);
            new Z0(window, window.getDecorView()).c(z11);
        }
    }

    public final void W5(int color) {
        if (C32612b.f295635a.c()) {
            getWindow().setStatusBarColor(color);
            getWindow().setNavigationBarColor(color);
            Z0 z02 = new Z0(getWindow(), getWindow().getDecorView());
            a2.Companion companion = a2.INSTANCE;
            boolean z11 = true;
            z02.d((companion.c().c0() && companion.c().e0()) ? false : true);
            Z0 z03 = new Z0(getWindow(), getWindow().getDecorView());
            if (companion.c().c0() && companion.c().e0()) {
                z11 = false;
            }
            z03.c(z11);
        }
    }

    public abstract boolean X5();

    public final void Y5() {
        if (isFinishing()) {
            return;
        }
        if (C15492b.a(Kp.b.f54751a).a() == 0) {
            setRequestedOrientation(getResources().getConfiguration().orientation);
        }
        Intent intentD = MainActivity.Companion.d(MainActivity.INSTANCE, getApplicationContext(), null, false, null, 14, null);
        intentD.setFlags(intentD.getFlags() & (-32769));
        startActivity(intentD);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z5(android.content.Intent r9, boolean r10) {
        /*
            r8 = this;
            if (r10 != 0) goto L3a
            if (r9 == 0) goto Lf
            L00.a2 r10 = L00.C14789a2.f57441a
            java.lang.String r10 = r10.a()
            java.lang.String r0 = "callingPkg"
            r9.putExtra(r0, r10)
        Lf:
            if (r9 == 0) goto L3a
            java.lang.String r10 = "startMainActivity"
            r0 = 0
            boolean r10 = r9.getBooleanExtra(r10, r0)
            if (r10 == 0) goto L2b
            com.kakao.talk.activity.main.MainActivity$a r1 = com.kakao.talk.activity.main.MainActivity.INSTANCE
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r8
            r3 = r9
            android.content.Intent r8 = com.kakao.talk.activity.main.MainActivity.Companion.d(r1, r2, r3, r4, r5, r6, r7)
            r2.startActivity(r8)
            goto L3b
        L2b:
            r2 = r8
            r3 = r9
            r2.T5(r3)
            com.kakao.talk.activity.TaskRootActivity$a r8 = com.kakao.talk.activity.TaskRootActivity.INSTANCE
            android.content.Intent r8 = r8.c(r2, r3, r0)
            r2.startActivity(r8)
            goto L3b
        L3a:
            r2 = r8
        L3b:
            r2.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.activity.f.Z5(android.content.Intent, boolean):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a6(AbstractC11945k connection) {
        String strSubstring;
        String type = connection.getIntent().getType();
        String str = "";
        if (type != null) {
            int iV0 = StringsKt__StringsKt.v0(type, '/', 0, false, 6, null);
            if (iV0 >= 0) {
                strSubstring = type.substring(0, iV0);
                Intrinsics.i(strSubstring, "substring(...)");
            } else {
                strSubstring = "";
            }
        } else {
            strSubstring = null;
        }
        String action = connection.getIntent().getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1173264947) {
                if (iHashCode != -58484670) {
                    if (iHashCode != 2068787464 || !action.equals("android.intent.action.SENDTO")) {
                        return;
                    }
                } else if (!action.equals("android.intent.action.SEND_MULTIPLE")) {
                    return;
                }
            } else if (!action.equals("android.intent.action.SEND")) {
                return;
            }
            if (strSubstring != null) {
                switch (strSubstring.hashCode()) {
                    case 3556653:
                        if (strSubstring.equals("text")) {
                            str = "t";
                        }
                        break;
                    case 93166550:
                        if (strSubstring.equals("audio")) {
                            str = "m";
                        }
                        break;
                    case 100313435:
                        if (strSubstring.equals("image")) {
                            str = "p";
                        }
                        break;
                    case 112202875:
                        if (strSubstring.equals("video")) {
                            str = "v";
                        }
                        break;
                    case 1554253136:
                        if (strSubstring.equals("application")) {
                            str = "a";
                        }
                        break;
                }
            }
            EnumC28170a.A052.action(C11949o.INSTANCE.a(connection.getIntent()) ? 2 : 1).e("c", str).h();
        }
    }

    public final void b6(Intent intent, Intent actionSendIntent, List<? extends Uri> uriList) {
        if (C32612b.f295635a.c()) {
            V5();
        }
        N5(actionSendIntent, uriList);
        C41507k.d(C41475N.a(C41494d0.a()), null, null, new c(intent, uriList, actionSendIntent, null), 3, null);
    }

    @Override // com.kakao.talk.activity.e, com.kakao.talk.activity.d
    public int getStatusBarColor() {
        return SlidingTabLayout.DEFAULT_BOTTOM_BORDER_COLOR;
    }

    @Override // com.kakao.talk.activity.e
    public void i5() {
        e5().setValue(Boolean.FALSE);
    }

    @Override // com.kakao.talk.activity.d, androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated
    public void onBackPressed() {
        this.isDialogCanceled = true;
        C19380a.f102982a.b(new C28470a(1));
        super.onBackPressed();
    }

    @Override // com.kakao.talk.activity.d, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        S5(this);
    }

    @Override // com.kakao.talk.activity.e, com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        k5(false);
        super.onCreate(savedInstanceState);
        U5();
        W5(H5());
        l5();
    }

    @Override // com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        if (!this.isLocked) {
            this.isFirstResume = false;
        }
        M5().dismiss();
        super.onPause();
    }

    @Override // com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        boolean zA4 = A4();
        this.isLocked = zA4;
        if (zA4) {
            return;
        }
        O5();
        if (this.isFirstResume || !C32612b.f295635a.c()) {
            return;
        }
        M5().dismiss();
        LinearLayout containerProgress = I5().f280760c;
        Intrinsics.i(containerProgress, "containerProgress");
        containerProgress.setVisibility(0);
    }

    @Override // com.kakao.talk.activity.i
    /* JADX INFO: renamed from: t3, reason: from getter */
    public i.a getThemeApplyType() {
        return this.themeApplyType;
    }
}
