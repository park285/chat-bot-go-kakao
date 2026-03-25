package as;

import cs.ExpiringMediaAlarmLogChatLogMapperEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpiringMediaAlarmLogDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Las/S;", "", "Lcs/l;", "alarmLog", "", "Lcs/k;", "mappers", "<init>", "(Lcs/l;Ljava/util/List;)V", "a", "Lcs/l;", "()Lcs/l;", "b", "Ljava/util/List;", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class S {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final cs.l alarmLog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<ExpiringMediaAlarmLogChatLogMapperEntity> mappers;

    public S(cs.l lVar, List<ExpiringMediaAlarmLogChatLogMapperEntity> list) {
        Intrinsics.j(lVar, "alarmLog");
        Intrinsics.j(list, "mappers");
        this.alarmLog = lVar;
        this.mappers = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final cs.l getAlarmLog() {
        return this.alarmLog;
    }

    public final List<ExpiringMediaAlarmLogChatLogMapperEntity> b() {
        return this.mappers;
    }
}
