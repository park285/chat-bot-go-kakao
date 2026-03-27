package com.kakao.talk.drawer.expiring.ui;

import Gu.DrawerSubscriptionReferrer;
import L00.Y0;
import L00.Z0;
import Mz0.l;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader;
import com.kakao.talk.drawer.routing.DrawerURLChannel;
import com.kakao.talk.drawer.routing.DrawerURLObject;
import com.kakao.talk.drawer.routing.DrawerURLType;
import em.t;
import es.Y2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1927c;
import ry0.C3174n;
import ry0.EnumC1925a;
import s50.h;

/* JADX INFO: compiled from: ExpiringMediaSaveResultBottomSheetDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u001b\u0010 \u001a\u00020\u00042\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\"\u00101\u001a\b\u0012\u0004\u0012\u00020,0+8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00106\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/a;", "Lrr/n;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "H5", "K5", "G5", "I5", "L5", "", "icResId", "M5", "(Ljava/lang/Integer;)V", "", "isSuccess", "J5", "(Z)V", "F5", "Les/Y2;", "V0", "Les/Y2;", "binding", "", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$DownloadResult;", "i1", "Ljava/util/List;", "C5", "()Ljava/util/List;", "downloadResults", "x1", "testResults", "y1", "Z", "isSubscriptionInducing", "Lcom/kakao/talk/drawer/expiring/ui/a$a$a;", "A1", "Lcom/kakao/talk/drawer/expiring/ui/a$a$a;", "entryPoint", "g4", "()I", "bottomSheetPeekHeight", "B1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a extends C3174n {

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int C1 = 8;

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public Companion.EnumC0320a entryPoint;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public Y2 binding;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public List<ExpiringMediaDownloader.DownloadResult> downloadResults = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public List<ExpiringMediaDownloader.DownloadResult> testResults = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public boolean isSubscriptionInducing;

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaSaveResultBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/a$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$DownloadResult;", "list", "Lcom/kakao/talk/drawer/expiring/ui/a$a$a;", "entryPoint", "Lcom/kakao/talk/drawer/expiring/ui/a;", "a", "(Ljava/util/List;Lcom/kakao/talk/drawer/expiring/ui/a$a$a;)Lcom/kakao/talk/drawer/expiring/ui/a;", "downloadResult", "b", "(Lcom/kakao/talk/drawer/expiring/utils/ExpiringMediaDownloader$DownloadResult;)Lcom/kakao/talk/drawer/expiring/ui/a;", "", "TAG", "Ljava/lang/String;", "EXTRA_KEY_IS_SUBSCRIPTION_INDUCING", "EXTRA_KEY_ENTRYPOINT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExpiringMediaSaveResultBottomSheetDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/a$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "ViewAll", "AlarmLog", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class EnumC0320a {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ EnumC0320a[] $VALUES;
            public static final EnumC0320a ViewAll = new EnumC0320a("ViewAll", 0);
            public static final EnumC0320a AlarmLog = new EnumC0320a("AlarmLog", 1);

            private static final /* synthetic */ EnumC0320a[] $values() {
                return new EnumC0320a[]{ViewAll, AlarmLog};
            }

            static {
                EnumC0320a[] enumC0320aArr$values = $values();
                $VALUES = enumC0320aArr$values;
                $ENTRIES = EnumEntriesKt.a(enumC0320aArr$values);
            }

            private EnumC0320a(String str, int i) {
            }

            public static EnumEntries<EnumC0320a> getEntries() {
                return $ENTRIES;
            }

            public static EnumC0320a valueOf(String str) {
                return (EnumC0320a) Enum.valueOf(EnumC0320a.class, str);
            }

            public static EnumC0320a[] values() {
                return (EnumC0320a[]) $VALUES.clone();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(List<ExpiringMediaDownloader.DownloadResult> list, EnumC0320a entryPoint) {
            Intrinsics.j(list, "list");
            Intrinsics.j(entryPoint, "entryPoint");
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("results", (Parcelable[]) list.toArray(new ExpiringMediaDownloader.DownloadResult[0]));
            bundle.putSerializable("entrypoint", entryPoint);
            aVar.setArguments(bundle);
            return aVar;
        }

        public final a b(ExpiringMediaDownloader.DownloadResult downloadResult) {
            Intrinsics.j(downloadResult, "downloadResult");
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("results", new ExpiringMediaDownloader.DownloadResult[]{downloadResult});
            bundle.putBoolean("is_subscription_inducing", true);
            aVar.setArguments(bundle);
            return aVar;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaSaveResultBottomSheetDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Companion.EnumC0320a.values().length];
            try {
                iArr[Companion.EnumC0320a.ViewAll.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Companion.EnumC0320a.AlarmLog.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements View.OnLayoutChangeListener {
        public final /* synthetic */ Uri C;
        public final /* synthetic */ Y2 D;

        public c(Uri uri, Y2 y2) {
            this.C = uri;
            this.D = y2;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            Do.a.b().k(this.C).p().t(view.getWidth(), view.getHeight()).m(this.D.f);
        }
    }

    public static final Unit D5(a aVar, boolean z, boolean z2, boolean z3, boolean z4, Ref.ObjectRef objectRef, View view) {
        Intrinsics.j(view, "it");
        if (aVar.isSubscriptionInducing) {
            EnumC1925a.C074.action(6).h();
        } else if (z) {
            EnumC1925a.C072.action(12).h();
        } else if (z2) {
            EnumC1925a.C072.action(14).h();
        } else if (z3) {
            EnumC1925a.C072.action(16).h();
        } else if (z4) {
            EnumC1925a.C072.action(18).h();
        }
        Cs.a intent = t.a().i().getIntent();
        Context contextRequireContext = aVar.requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        intent.j(contextRequireContext, new DrawerSubscriptionReferrer((DrawerURLChannel) objectRef.C, DrawerURLObject.BTN, DrawerURLType.EXPIRING));
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit E5(a aVar) throws NoWhenBranchMatchedException {
        Y2 y2 = aVar.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        ConstraintLayout root = y2.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        aVar.S3(root);
        aVar.initView();
        aVar.F5();
        return Unit.a;
    }

    public static /* synthetic */ void N5(a aVar, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        aVar.M5(num);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v23, types: [int] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [int] */
    /* JADX WARN: Type inference failed for: r8v26, types: [int] */
    /* JADX WARN: Type inference failed for: r8v28, types: [int] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30, types: [int] */
    /* JADX WARN: Type inference failed for: r8v31, types: [int] */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    private final void initView() throws NoWhenBranchMatchedException {
        final boolean z;
        final boolean z2;
        boolean z3;
        boolean z4;
        ?? r8;
        DrawerURLChannel drawerURLChannel;
        DrawerURLChannel drawerURLChannel2;
        DrawerURLChannel drawerURLChannel3;
        DrawerURLChannel drawerURLChannel4;
        Y2 y2 = this.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        List<ExpiringMediaDownloader.DownloadResult> listC5 = C5();
        final boolean z5 = false;
        if ((listC5 instanceof Collection) && listC5.isEmpty()) {
            z = false;
            z5 = true;
        } else {
            Iterator it = listC5.iterator();
            while (it.hasNext()) {
                if (!((ExpiringMediaDownloader.DownloadResult) it.next()).i()) {
                    z = false;
                    break;
                }
            }
            z = false;
            z5 = true;
        }
        List<ExpiringMediaDownloader.DownloadResult> listC52 = C5();
        if ((listC52 instanceof Collection) && listC52.isEmpty()) {
            z2 = z;
            z = true;
        } else {
            Iterator it2 = listC52.iterator();
            while (it2.hasNext()) {
                if (!((ExpiringMediaDownloader.DownloadResult) it2.next()).c()) {
                    z2 = z;
                    break;
                }
            }
            z2 = z;
            z = true;
        }
        List<ExpiringMediaDownloader.DownloadResult> listC53 = C5();
        if ((listC53 instanceof Collection) && listC53.isEmpty()) {
            z3 = z2;
            z2 = true;
        } else {
            Iterator it3 = listC53.iterator();
            while (it3.hasNext()) {
                if (!((ExpiringMediaDownloader.DownloadResult) it3.next()).h()) {
                    z3 = z2;
                    break;
                }
            }
            z3 = z2;
            z2 = true;
        }
        if (z5 || z || z2) {
            z4 = z3;
            r8 = z4;
        } else {
            z4 = true;
            r8 = z3;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.C = DrawerURLChannel.ETC;
        if (this.isSubscriptionInducing) {
            objectRef.C = DrawerURLChannel.EXPIRENOTI_SAVE_ONE;
            EnumC1925a.C074.action(5).h();
            L5();
        } else {
            long size = 0;
            if (z5) {
                Companion.EnumC0320a enumC0320a = this.entryPoint;
                int i = enumC0320a == null ? -1 : b.a[enumC0320a.ordinal()];
                if (i == -1) {
                    drawerURLChannel4 = DrawerURLChannel.EXPIRENOTI_SAVE_SUCCESS;
                } else if (i == 1) {
                    drawerURLChannel4 = DrawerURLChannel.EXPIRENOTI_VIEWALL_SAVE_SUCCESS;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    drawerURLChannel4 = DrawerURLChannel.EXPIRENOTI_SAVE_SUCCESS;
                }
                objectRef.C = drawerURLChannel4;
                C1927c c1927cAction = EnumC1925a.C072.action(15);
                List<ExpiringMediaDownloader.DownloadResult> listC54 = C5();
                if (!(listC54 instanceof Collection) || !listC54.isEmpty()) {
                    Iterator it4 = listC54.iterator();
                    while (it4.hasNext()) {
                        if (((ExpiringMediaDownloader.DownloadResult) it4.next()).i() && (r8 = r8 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                C1927c c1927cE = c1927cAction.e("c", String.valueOf((int) r8));
                Iterator it5 = C5().iterator();
                while (it5.hasNext()) {
                    size += ((ExpiringMediaDownloader.DownloadResult) it5.next()).getSize();
                }
                c1927cE.e("s", String.valueOf(size)).h();
                H5();
            } else if (z) {
                Companion.EnumC0320a enumC0320a2 = this.entryPoint;
                int i2 = enumC0320a2 == null ? -1 : b.a[enumC0320a2.ordinal()];
                if (i2 == -1) {
                    drawerURLChannel3 = DrawerURLChannel.EXPIRENOTI_SAVE_EXPIRED;
                } else if (i2 == 1) {
                    drawerURLChannel3 = DrawerURLChannel.EXPIRENOTI_VIEWALL_SAVE_EXPIRED;
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    drawerURLChannel3 = DrawerURLChannel.EXPIRENOTI_SAVE_EXPIRED;
                }
                objectRef.C = drawerURLChannel3;
                C1927c c1927cAction2 = EnumC1925a.C072.action(11);
                List<ExpiringMediaDownloader.DownloadResult> listC55 = C5();
                if (!(listC55 instanceof Collection) || !listC55.isEmpty()) {
                    Iterator it6 = listC55.iterator();
                    while (it6.hasNext()) {
                        if (!((ExpiringMediaDownloader.DownloadResult) it6.next()).i() && (r8 = r8 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                c1927cAction2.e("f", String.valueOf((int) r8)).h();
                G5();
            } else if (z2) {
                Companion.EnumC0320a enumC0320a3 = this.entryPoint;
                int i3 = enumC0320a3 == null ? -1 : b.a[enumC0320a3.ordinal()];
                if (i3 == -1) {
                    drawerURLChannel2 = DrawerURLChannel.EXPIRENOTI_SAVE_CAPACITY;
                } else if (i3 == 1) {
                    drawerURLChannel2 = DrawerURLChannel.EXPIRENOTI_VIEWALL_SAVE_CAPACITY;
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    drawerURLChannel2 = DrawerURLChannel.EXPIRENOTI_SAVE_CAPACITY;
                }
                objectRef.C = drawerURLChannel2;
                Iterator it7 = C5().iterator();
                while (it7.hasNext()) {
                    size += ((ExpiringMediaDownloader.DownloadResult) it7.next()).getSize();
                }
                EnumC1925a.C072.action(13).e("i", String.valueOf(size - com.kakao.talk.application.b.a.p())).h();
                I5();
            } else if (z4) {
                Companion.EnumC0320a enumC0320a4 = this.entryPoint;
                int i4 = enumC0320a4 == null ? -1 : b.a[enumC0320a4.ordinal()];
                if (i4 == -1) {
                    drawerURLChannel = DrawerURLChannel.EXPIRENOTI_SAVE_PARTIAL;
                } else if (i4 == 1) {
                    drawerURLChannel = DrawerURLChannel.EXPIRENOTI_VIEWALL_SAVE_PARTIAL;
                } else {
                    if (i4 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    drawerURLChannel = DrawerURLChannel.EXPIRENOTI_SAVE_PARTIAL;
                }
                objectRef.C = drawerURLChannel;
                C1927c c1927cAction3 = EnumC1925a.C072.action(17);
                List<ExpiringMediaDownloader.DownloadResult> listC56 = C5();
                if (!(listC56 instanceof Collection) || !listC56.isEmpty()) {
                    Iterator it8 = listC56.iterator();
                    while (it8.hasNext()) {
                        if (((ExpiringMediaDownloader.DownloadResult) it8.next()).i() && (r8 = r8 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                C1927c c1927cE2 = c1927cAction3.e("c", String.valueOf((int) r8));
                Iterator it9 = C5().iterator();
                while (it9.hasNext()) {
                    size += ((ExpiringMediaDownloader.DownloadResult) it9.next()).getSize();
                }
                c1927cE2.e("s", String.valueOf(size)).h();
                K5();
            }
        }
        MaterialButton materialButton = y2.b;
        Intrinsics.i(materialButton, "btnMoreInfo");
        final boolean z6 = z4;
        h.m(materialButton, 0L, new Function1() { // from class: au.O
            public final Object invoke(Object obj) {
                return com.kakao.talk.drawer.expiring.ui.a.D5(this.C, z, z2, z5, z6, objectRef, (View) obj);
            }
        }, 1, (Object) null);
    }

    public final List<ExpiringMediaDownloader.DownloadResult> C5() {
        return this.downloadResults;
    }

    public final void F5() {
        if (this.binding == null) {
            Intrinsics.B("binding");
        }
    }

    public final void G5() {
        Y2 y2 = this.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        y2.m.setText(getString(2132019487));
        y2.b.setText(getString(2132019510));
        M5(2131232655);
        J5(false);
    }

    public final void H5() {
        Y2 y2 = this.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        y2.m.setText(getString(2132019507));
        y2.b.setText(getString(2132019510));
        N5(this, null, 1, null);
        J5(true);
    }

    public final void I5() {
        Y2 y2 = this.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        y2.m.setText(getString(2132019514));
        y2.b.setText(getString(2132019510));
        M5(2131232656);
        J5(false);
    }

    @SuppressLint({"SetTextI18n"})
    public final void J5(boolean isSuccess) {
        Y2 y2 = this.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        TextView textView = y2.l;
        Intrinsics.i(textView, "tvSavedMediaSize");
        int i = 0;
        textView.setVisibility(isSuccess ? 0 : 8);
        View view = y2.d;
        Intrinsics.i(view, "descDivider");
        view.setVisibility(isSuccess ? 0 : 8);
        if (!isSuccess) {
            List<ExpiringMediaDownloader.DownloadResult> listC5 = C5();
            if (!(listC5 instanceof Collection) || !listC5.isEmpty()) {
                Iterator<T> it = listC5.iterator();
                while (it.hasNext()) {
                    if (!((ExpiringMediaDownloader.DownloadResult) it.next()).i() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            y2.k.setText(getString(2132019509, new Object[]{Integer.valueOf(i)}));
            return;
        }
        List<ExpiringMediaDownloader.DownloadResult> listC52 = C5();
        if (!(listC52 instanceof Collection) || !listC52.isEmpty()) {
            Iterator<T> it2 = listC52.iterator();
            while (it2.hasNext()) {
                if (((ExpiringMediaDownloader.DownloadResult) it2.next()).i() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        List<ExpiringMediaDownloader.DownloadResult> listC53 = C5();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC53) {
            if (((ExpiringMediaDownloader.DownloadResult) obj).i()) {
                arrayList.add(obj);
            }
        }
        Iterator it3 = arrayList.iterator();
        long size = 0;
        while (it3.hasNext()) {
            size += ((ExpiringMediaDownloader.DownloadResult) it3.next()).getSize();
        }
        y2.k.setText(getString(2132019511) + " " + getString(2132019474, new Object[]{Integer.valueOf(i)}));
        y2.l.setText(getString(2132019512) + " " + Y0.d(size));
    }

    public final void K5() {
        int i;
        Y2 y2 = this.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        List<ExpiringMediaDownloader.DownloadResult> listC5 = C5();
        if ((listC5 instanceof Collection) && listC5.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = listC5.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((ExpiringMediaDownloader.DownloadResult) it.next()).c() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        String string = getString(2132019486, new Object[]{Integer.valueOf(i)});
        Intrinsics.i(string, "getString(...)");
        y2.m.setText(Html.fromHtml(string, 0));
        y2.b.setText(getString(2132019510));
        N5(this, null, 1, null);
        J5(true);
    }

    public final void L5() {
        Y2 y2 = this.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        y2.m.setText(getString(2132019517));
        y2.b.setText(getString(2132019502));
        CardView cardView = y2.h;
        Intrinsics.i(cardView, "resultDescCv");
        cardView.setVisibility(8);
        TextView textView = y2.j;
        Intrinsics.i(textView, "tvDesc");
        textView.setVisibility(0);
        N5(this, null, 1, null);
    }

    public final void M5(Integer icResId) {
        Y2 y2 = this.binding;
        if (y2 == null) {
            Intrinsics.B("binding");
            y2 = null;
        }
        if (icResId != null) {
            y2.f.setImageResource(icResId.intValue());
            return;
        }
        List<ExpiringMediaDownloader.DownloadResult> listC5 = C5();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listC5, 10));
        Iterator<T> it = listC5.iterator();
        while (it.hasNext()) {
            arrayList.add(((ExpiringMediaDownloader.DownloadResult) it.next()).getItemDownloadResult());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof ExpiringMediaDownloader.ItemDownloadResult.Media) {
                arrayList2.add(obj);
            }
        }
        ExpiringMediaDownloader.ItemDownloadResult.Media media = (ExpiringMediaDownloader.ItemDownloadResult.Media) CollectionsKt.firstOrNull(arrayList2);
        Uri thumbnail = media != null ? media.getThumbnail() : null;
        if (thumbnail != null) {
            MaterialCardView materialCardView = y2.c;
            Intrinsics.i(materialCardView, "cvThumbnailContainer");
            if (!materialCardView.isLaidOut() || materialCardView.isLayoutRequested()) {
                materialCardView.addOnLayoutChangeListener(new c(thumbnail, y2));
                return;
            } else {
                Do.a.b().k(thumbnail).p().t(materialCardView.getWidth(), materialCardView.getHeight()).m(y2.f);
                return;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof ExpiringMediaDownloader.ItemDownloadResult.File) {
                arrayList3.add(obj2);
            }
        }
        ExpiringMediaDownloader.ItemDownloadResult.File file = (ExpiringMediaDownloader.ItemDownloadResult.File) CollectionsKt.firstOrNull(arrayList3);
        y2.f.setImageResource(Z0.a.m(l.d(file != null ? file.getFileName() : null)));
    }

    @Override // ry0.C3174n
    public int g4() {
        return getResources().getDimensionPixelSize(2131167305);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttach(android.content.Context r8) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.j(r8, r0)
            android.os.Bundle r0 = r7.requireArguments()
            java.lang.String r1 = "results"
            java.lang.Class<com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader$DownloadResult> r2 = com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.DownloadResult.class
            android.os.Parcelable[] r0 = N2.b.b(r0, r1, r2)
            r1 = 0
            if (r0 == 0) goto L30
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r0.length
            r4 = r1
        L1b:
            if (r4 >= r3) goto L29
            r5 = r0[r4]
            boolean r6 = r5 instanceof com.kakao.talk.drawer.expiring.utils.ExpiringMediaDownloader.DownloadResult
            if (r6 == 0) goto L26
            r2.add(r5)
        L26:
            int r4 = r4 + 1
            goto L1b
        L29:
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r2)
            if (r0 == 0) goto L30
            goto L34
        L30:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L34:
            android.os.Bundle r2 = r7.requireArguments()
            java.lang.String r3 = "entrypoint"
            java.lang.Class<com.kakao.talk.drawer.expiring.ui.a$a$a> r4 = com.kakao.talk.drawer.expiring.ui.a.Companion.EnumC0320a.class
            java.io.Serializable r2 = N2.b.d(r2, r3, r4)
            com.kakao.talk.drawer.expiring.ui.a$a$a r2 = (com.kakao.talk.drawer.expiring.ui.a.Companion.EnumC0320a) r2
            r7.entryPoint = r2
            r7.downloadResults = r0
            android.os.Bundle r0 = r7.getArguments()
            if (r0 == 0) goto L52
            java.lang.String r2 = "is_subscription_inducing"
            boolean r1 = r0.getBoolean(r2, r1)
        L52:
            r7.isSubscriptionInducing = r1
            java.util.List r0 = r7.C5()
            r0.size()
            super/*androidx.fragment.app.l*/.onAttach(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ui.a.onAttach(android.content.Context):void");
    }

    @Override // ry0.C3174n
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetBehavior bottomSheetBehaviorG;
        com.google.android.material.bottomsheet.a aVarOnCreateDialog = super.onCreateDialog(savedInstanceState);
        com.google.android.material.bottomsheet.a aVar = aVarOnCreateDialog instanceof com.google.android.material.bottomsheet.a ? aVarOnCreateDialog : null;
        if (aVar != null && (bottomSheetBehaviorG = aVar.g()) != null) {
            bottomSheetBehaviorG.x0(3);
            bottomSheetBehaviorG.w0(true);
        }
        return aVarOnCreateDialog;
    }

    @Override // ry0.C3174n
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        this.binding = Y2.c(inflater, container, false);
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ry0.C3174n
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.j(view, "view");
        S4(false);
        super.onViewCreated(view, savedInstanceState);
        W4(new Function0() { // from class: au.N
            public final Object invoke() {
                return com.kakao.talk.drawer.expiring.ui.a.E5(this.C);
            }
        });
    }
}
