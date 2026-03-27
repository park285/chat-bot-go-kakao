package Yt;

import cs.ExpiringMediaAlarmLogChatLogMapperEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateExpiringMediaItemParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LYt/a;", "", "alarmLogId", "Lcs/k;", "a", "(LYt/a;J)Lcs/k;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final ExpiringMediaAlarmLogChatLogMapperEntity a(CreateExpiringMediaItemParams createExpiringMediaItemParams, long j) {
        Intrinsics.j(createExpiringMediaItemParams, "<this>");
        return new ExpiringMediaAlarmLogChatLogMapperEntity(j, createExpiringMediaItemParams.getChatLogId(), createExpiringMediaItemParams.getKageToken(), createExpiringMediaItemParams.getType(), createExpiringMediaItemParams.getChatLogCreatedAt());
    }
}
