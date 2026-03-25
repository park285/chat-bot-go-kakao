package ln;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.db.model.PostObject;
import fO.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import yM.t;

/* JADX INFO: compiled from: PostObjectItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00032\u00020\u0001:\u0002\u0014\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0014\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lln/a;", "", "", "a", "()I", "Landroid/view/View;", "itemView", "Landroid/view/ViewGroup;", "parent", "Lln/a$c;", "b", "(Landroid/view/View;Landroid/view/ViewGroup;)Lln/a$c;", "view", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "Lcom/kakao/talk/db/model/PostObject;", "items", "position", "itemCount", "c", "(Landroid/view/View;Landroid/view/ViewGroup;Lcom/kakao/talk/db/model/chatlog/c;Ljava/util/List;II)Landroid/view/View;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: ln.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PostObjectItem.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lln/a$a;", "", "<init>", "()V", "Lcom/kakao/talk/db/model/PostObject;", "postObject", "LfO/j;", "openLinkDetector", "Lln/a;", "a", "(Lcom/kakao/talk/db/model/PostObject;LfO/j;)Lln/a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        public final a a(PostObject postObject, j openLinkDetector) {
            Intrinsics.j(postObject, "postObject");
            return t.K().createPostObjectItem(postObject, openLinkDetector);
        }
    }

    /* JADX INFO: compiled from: PostObjectItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        public static View a(a aVar, View view, ViewGroup viewGroup, com.kakao.talk.db.model.chatlog.c cVar, List<? extends PostObject> list, int i, int i2) {
            Intrinsics.j(viewGroup, "parent");
            Intrinsics.j(cVar, "chatLog");
            Intrinsics.j(list, "items");
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(aVar.a(), viewGroup, false);
            }
            Intrinsics.g(view);
            Object tag = view.getTag();
            c cVarB = tag instanceof c ? (c) tag : null;
            if (cVarB == null) {
                cVarB = aVar.b(view, viewGroup);
                view.setTag(cVarB);
            }
            cVarB.a(cVar, list, i, i2);
            View view2 = cVarB.topShadow;
            if (view2 != null) {
                view2.setVisibility((i == 1 && list.get(0).getType() == 3) ? 0 : 8);
            }
            View view3 = cVarB.bottomShadow;
            if (view3 != null) {
                view3.setVisibility((i == i2 + (-2) && list.get(i2 - 1).getType() == 2) ? 0 : 8);
            }
            return view;
        }
    }

    /* JADX INFO: compiled from: PostObjectItem.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013¨\u0006\u001c"}, d2 = {"Lln/a$c;", "", "Landroid/view/View;", "itemView", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "Lcom/kakao/talk/db/model/PostObject;", "items", "", "position", "itemCount", "", "a", "(Lcom/kakao/talk/db/model/chatlog/c;Ljava/util/List;II)V", "Landroid/view/View;", "b", "()Landroid/view/View;", "Landroid/view/ViewGroup;", "c", "()Landroid/view/ViewGroup;", "topShadow", "d", "bottomShadow", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final View itemView;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ViewGroup parent;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @JvmField
        public View topShadow;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @JvmField
        public View bottomShadow;

        public c(View view, ViewGroup viewGroup) {
            Intrinsics.j(view, "itemView");
            Intrinsics.j(viewGroup, "parent");
            this.itemView = view;
            this.parent = viewGroup;
            this.topShadow = view.findViewById(2131367240);
            this.bottomShadow = view.findViewById(2131362322);
        }

        public abstract void a(com.kakao.talk.db.model.chatlog.c chatLog, List<? extends PostObject> items, int position, int itemCount);

        /* JADX INFO: renamed from: b, reason: from getter */
        public final View getItemView() {
            return this.itemView;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ViewGroup getParent() {
            return this.parent;
        }
    }

    int a();

    c b(View itemView, ViewGroup parent);

    View c(View view, ViewGroup parent, com.kakao.talk.db.model.chatlog.c chatLog, List<? extends PostObject> items, int position, int itemCount);
}
