package Yt;

import com.kakao.talk.db.model.chatlog.m;
import cs.ExpiringMediaAlarmLogChatLogMapperEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpiringMediaItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\f\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/c;", "LYt/j;", "c", "(Lcom/kakao/talk/db/model/chatlog/c;)LYt/j;", "Lcs/k;", "chatLog", "LYt/f;", "b", "(Lcs/k;Lcom/kakao/talk/db/model/chatlog/c;)LYt/f;", "entity", "", "kageToken", "a", "(Lcom/kakao/talk/db/model/chatlog/c;Lcs/k;Ljava/lang/String;)LYt/f;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class g {

    /* JADX INFO: compiled from: ExpiringMediaItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Op.c.values().length];
            try {
                iArr[Op.c.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Op.c.MultiPhoto.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Op.c.Video.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Op.c.File.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Op.c.Audio.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[j.values().length];
            try {
                iArr2[j.Thumbnail.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[j.File.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    public static final f a(com.kakao.talk.db.model.chatlog.c cVar, ExpiringMediaAlarmLogChatLogMapperEntity expiringMediaAlarmLogChatLogMapperEntity, String str) {
        int i = a.a[cVar.v().ordinal()];
        if (i == 1) {
            return new ExpiringMediaPhotoItem(cVar, expiringMediaAlarmLogChatLogMapperEntity.getAlarmLogId(), expiringMediaAlarmLogChatLogMapperEntity.getChatLogCreatedAt(), 0, 8, null);
        }
        if (i == 2) {
            m mVar = cVar instanceof m ? (m) cVar : null;
            if (mVar == null) {
                return null;
            }
            return new ExpiringMediaPhotoItem(cVar, expiringMediaAlarmLogChatLogMapperEntity.getAlarmLogId(), expiringMediaAlarmLogChatLogMapperEntity.getChatLogCreatedAt(), mVar.H2(str));
        }
        if (i == 3) {
            return new ExpiringMediaVideoItem(cVar, expiringMediaAlarmLogChatLogMapperEntity.getAlarmLogId(), expiringMediaAlarmLogChatLogMapperEntity.getChatLogCreatedAt());
        }
        if (i == 4 || i == 5) {
            return new ExpiringMediaFileItem(cVar, expiringMediaAlarmLogChatLogMapperEntity.getAlarmLogId(), expiringMediaAlarmLogChatLogMapperEntity.getChatLogCreatedAt());
        }
        return null;
    }

    public static final f b(ExpiringMediaAlarmLogChatLogMapperEntity expiringMediaAlarmLogChatLogMapperEntity, com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(expiringMediaAlarmLogChatLogMapperEntity, "<this>");
        int i = a.b[expiringMediaAlarmLogChatLogMapperEntity.getType().ordinal()];
        if (i == 1) {
            return (cVar == null || cVar.v() == Op.c.DeletedAll) ? new ExpiringMediaPhotoItem(cVar, expiringMediaAlarmLogChatLogMapperEntity.getAlarmLogId(), expiringMediaAlarmLogChatLogMapperEntity.getChatLogCreatedAt(), 0) : a(cVar, expiringMediaAlarmLogChatLogMapperEntity, expiringMediaAlarmLogChatLogMapperEntity.getKageToken());
        }
        if (i == 2) {
            return (cVar == null || cVar.v() == Op.c.DeletedAll) ? new ExpiringMediaFileItem(cVar, expiringMediaAlarmLogChatLogMapperEntity.getAlarmLogId(), expiringMediaAlarmLogChatLogMapperEntity.getChatLogCreatedAt()) : a(cVar, expiringMediaAlarmLogChatLogMapperEntity, expiringMediaAlarmLogChatLogMapperEntity.getKageToken());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final j c(com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "<this>");
        int i = a.a[cVar.v().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return j.Thumbnail;
        }
        if (i == 4 || i == 5) {
            return j.File;
        }
        return null;
    }
}
