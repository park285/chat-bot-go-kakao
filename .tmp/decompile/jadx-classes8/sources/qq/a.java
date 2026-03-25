package qq;

import com.kakao.talk.core.loco.model.protocol.GetConf;
import eq.Response;
import hq.LocoSocketAddress;
import java.util.List;
import kotlin.Metadata;
import qq.e;

/* JADX INFO: compiled from: LocoAddressDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000bH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\rJ\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000bH&¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\u0007H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u001e\u0010\u0011J\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000bH&¢\u0006\u0004\b\u001f\u0010\u0014¨\u0006 "}, d2 = {"Lqq/a;", "", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "response", "", "j", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;)V", "", "isWifi", "isIpV6", "", "Lhq/a;", "e", "(ZZ)Ljava/util/List;", "Lqq/e$a;", "network", "f", "(Lqq/e$a;)Lhq/a;", "locoSocketAddress", "b", "(Lqq/e$a;Lhq/a;)V", "Leq/A;", "g", "(Leq/A;)V", "k", "c", "i", "()Z", "h", "()V", "a", "d", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    LocoSocketAddress a(e.a network);

    void b(e.a network, LocoSocketAddress locoSocketAddress);

    void c(e.a network, LocoSocketAddress locoSocketAddress);

    void d(e.a network, LocoSocketAddress locoSocketAddress);

    List<LocoSocketAddress> e(boolean isWifi, boolean isIpV6);

    LocoSocketAddress f(e.a network);

    void g(Response response);

    void h();

    boolean i();

    void j(GetConf.Response response);

    List<LocoSocketAddress> k(boolean isWifi, boolean isIpV6);
}
