package ln;

import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.db.model.PostObject;
import com.kakao.talk.db.model.chatlog.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln.a;

/* JADX INFO: compiled from: PostUnknownObjectItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lln/b;", "Lln/a;", "<init>", "()V", "", "a", "()I", "Landroid/view/View;", "itemView", "Landroid/view/ViewGroup;", "parent", "Lln/a$c;", "b", "(Landroid/view/View;Landroid/view/ViewGroup;)Lln/a$c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements ln.a {

    /* JADX INFO: compiled from: PostUnknownObjectItem.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lln/b$a;", "Lln/a$c;", "Landroid/view/View;", "itemView", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lln/b;Landroid/view/View;Landroid/view/ViewGroup;)V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "Lcom/kakao/talk/db/model/PostObject;", "items", "", "position", "itemCount", "", "a", "(Lcom/kakao/talk/db/model/chatlog/c;Ljava/util/List;II)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends a.c {
        public final /* synthetic */ b e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, View view, ViewGroup viewGroup) {
            super(view, viewGroup);
            Intrinsics.j(view, "itemView");
            Intrinsics.j(viewGroup, "parent");
            this.e = bVar;
        }

        @Override // ln.a.c
        public void a(c chatLog, List<? extends PostObject> items, int position, int itemCount) {
            Intrinsics.j(chatLog, "chatLog");
            Intrinsics.j(items, "items");
        }
    }

    @Override // ln.a
    public int a() {
        return 2131559125;
    }

    @Override // ln.a
    public a.c b(View itemView, ViewGroup parent) {
        Intrinsics.j(itemView, "itemView");
        Intrinsics.j(parent, "parent");
        return new a(this, itemView, parent);
    }

    @Override // ln.a
    public View c(View view, ViewGroup viewGroup, c cVar, List<? extends PostObject> list, int i, int i2) {
        return a.b.a(this, view, viewGroup, cVar, list, i, i2);
    }
}
