package as;

import fr.S2EventEntity;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: S2EventDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Las/A0;", "", "", "limit", "", "Lfr/d;", "a", "(I)Ljava/util/List;", "", "ids", "", "b", "(Ljava/util/List;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface A0 {
    List<S2EventEntity> a(int limit);

    void b(List<Long> ids);
}
