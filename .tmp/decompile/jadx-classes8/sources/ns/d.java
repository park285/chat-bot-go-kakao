package ns;

import com.kakao.talk.database.SecondaryDatabase;
import com.kakao.talk.openlink.db.model.OpenLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ns.a;
import ps.OpenLinkEntity;

/* JADX INFO: compiled from: OpenLinkDAO.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0096\u0001¢\u0006\u0004\b\t\u0010\bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lns/d;", "Los/a;", "Lcom/kakao/talk/openlink/db/model/OpenLink;", "<init>", "()V", "t", "", "k", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)V", "j", "", "primaryKey", "", "b", "(J)I", "i", "(J)Lcom/kakao/talk/openlink/db/model/OpenLink;", "", "getAll", "()Ljava/util/List;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements os.a<OpenLink> {
    public static final int c = 8;
    public final /* synthetic */ a<OpenLink, OpenLinkEntity, Unit> a = new a<>(SecondaryDatabase.INSTANCE.c().h0(), new Function1() { // from class: ns.b
        public final Object invoke(Object obj) {
            return d.g((OpenLink) obj);
        }
    }, new Function2() { // from class: ns.c
        public final Object invoke(Object obj, Object obj2) {
            return d.h((OpenLinkEntity) obj, (a.Options) obj2);
        }
    }, null, 8, null);

    public static final OpenLinkEntity g(OpenLink openLink) {
        Intrinsics.j(openLink, "$this$OpenLinkBaseDaoImpl");
        return openLink.l0();
    }

    public static final OpenLink h(OpenLinkEntity openLinkEntity, a.Options options) {
        if (openLinkEntity != null) {
            return OpenLink.T.e(openLinkEntity);
        }
        return null;
    }

    @Override // os.a
    public void a() {
        this.a.a();
    }

    @Override // os.a
    public int b(long primaryKey) {
        return this.a.b(primaryKey);
    }

    @Override // os.a
    public List<OpenLink> getAll() {
        return this.a.getAll();
    }

    @Override // os.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public OpenLink get(long primaryKey) {
        return this.a.get(primaryKey);
    }

    @Override // os.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(OpenLink t) {
        this.a.d(t);
    }

    @Override // os.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void e(OpenLink t) {
        this.a.e(t);
    }
}
