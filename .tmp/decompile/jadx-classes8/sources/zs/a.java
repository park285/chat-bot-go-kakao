package zs;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IDrawerFileWithAudioDownloader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\nJ5\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lzs/a;", "", "Lcom/kakao/talk/drawer/model/b;", "item", "", "isPaid", "isWarehouseChat", "Lkotlin/Pair;", "Landroid/net/Uri;", "", "a", "(Lcom/kakao/talk/drawer/model/b;ZZ)Lkotlin/Pair;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lzs/a$a;", "downloadInfo", "", "b", "(Landroidx/fragment/app/FragmentActivity;Lzs/a$a;)V", "destroy", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    Pair<Uri, String> a(com.kakao.talk.drawer.model.b item, boolean isPaid, boolean isWarehouseChat);

    void b(FragmentActivity activity, C0518a downloadInfo);

    void destroy();

    /* JADX INFO: renamed from: zs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IDrawerFileWithAudioDownloader.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R(\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR+\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, d2 = {"Lzs/a$a;", "", "Landroidx/fragment/app/FragmentActivity;", "context", "Lcom/kakao/talk/drawer/model/b;", "downloadItem", "Ljava/util/concurrent/Future;", "future", "", "handleEvents", "Lkotlin/Function2;", "", "resultCb", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/kakao/talk/drawer/model/b;Ljava/util/concurrent/Future;ZLkotlin/jvm/functions/Function2;)V", "a", "Landroidx/fragment/app/FragmentActivity;", "()Landroidx/fragment/app/FragmentActivity;", "b", "Lcom/kakao/talk/drawer/model/b;", "()Lcom/kakao/talk/drawer/model/b;", "c", "Ljava/util/concurrent/Future;", "()Ljava/util/concurrent/Future;", "f", "(Ljava/util/concurrent/Future;)V", "d", "Z", "()Z", "e", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0518a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final FragmentActivity context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final com.kakao.talk.drawer.model.b downloadItem;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public Future<?> future;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean handleEvents;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Function2<com.kakao.talk.drawer.model.b, Boolean, Unit> resultCb;

        /* JADX WARN: Multi-variable type inference failed */
        public C0518a(FragmentActivity fragmentActivity, com.kakao.talk.drawer.model.b bVar, Future<?> future, boolean z, Function2<? super com.kakao.talk.drawer.model.b, ? super Boolean, Unit> function2) {
            Intrinsics.j(fragmentActivity, "context");
            Intrinsics.j(bVar, "downloadItem");
            this.context = fragmentActivity;
            this.downloadItem = bVar;
            this.future = future;
            this.handleEvents = z;
            this.resultCb = function2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FragmentActivity getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final com.kakao.talk.drawer.model.b getDownloadItem() {
            return this.downloadItem;
        }

        public final Future<?> c() {
            return this.future;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getHandleEvents() {
            return this.handleEvents;
        }

        public final Function2<com.kakao.talk.drawer.model.b, Boolean, Unit> e() {
            return this.resultCb;
        }

        public final void f(Future<?> future) {
            this.future = future;
        }

        public /* synthetic */ C0518a(FragmentActivity fragmentActivity, com.kakao.talk.drawer.model.b bVar, Future future, boolean z, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(fragmentActivity, bVar, (i & 4) != 0 ? null : future, (i & 8) != 0 ? true : z, (i & 16) != 0 ? null : function2);
        }
    }
}
