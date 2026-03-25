package ry0;

import Mz0.s;
import android.database.Cursor;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.db.model.chatlog.ChatLogBlobTooBigException;
import iy0.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import z5.g;

/* JADX INFO: renamed from: hs.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogBlobTooBigExceptionLogger.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b¨\u0006\u001d"}, d2 = {"Lhs/d;", "", "<init>", "()V", "", "chatLogId", "", "f", "(J)V", "chatId", "Lkotlin/Pair;", "", "idComparator", "a", "(JLkotlin/Pair;)V", "lastChatLogId", "d", "(JJ)V", "e", "c", "Landroid/database/Cursor;", "cursor", "b", "(Landroid/database/Cursor;)V", "Lz5/g;", "Lz5/g;", "database", "Ljava/lang/Long;", "lastReadChatLogId", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2781d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final g database = MasterDatabase.INSTANCE.c().r().getReadableDatabase();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Long lastReadChatLogId;

    public final void a(long chatId, Pair<String, String> idComparator) {
        Long l = this.lastReadChatLogId;
        if (l != null) {
            d(chatId, l.longValue());
        } else if (idComparator == null) {
            c(chatId);
        } else {
            e(chatId, idComparator);
        }
    }

    public final void b(Cursor cursor) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            cursor.moveToNext();
            objB = Result.b(new ChatLogBlobTooBigException("success on message = " + cursor.getInt(0) + ", attachment = " + cursor.getInt(1) + ", vField = " + cursor.getInt(2) + ", chatLogType = " + cursor.getInt(3)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            objB = new ChatLogBlobTooBigException("failed on " + thE);
        }
        InterfaceC1569i.a.a(C1560c.a.j(), (ChatLogBlobTooBigException) objB, null, 2, null);
        s.h(cursor);
    }

    public final void c(long chatId) {
        b(this.database.X3(l.m("\n            SELECT\n                LENGTH(message) AS msg_len,\n                LENGTH(attachment) AS attach_len,\n                LENGTH(v) AS vfield_len,\n                type AS type_value\n            FROM chat_logs\n            WHERE\n                chat_id    = " + chatId + "\n                AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT 1\n        ")));
    }

    public final void d(long chatId, long lastChatLogId) {
        b(this.database.X3(l.m("\n            SELECT\n                LENGTH(message) AS msg_len,\n                LENGTH(attachment) AS attach_len,\n                LENGTH(v) AS vfield_len,\n                type AS type_value\n            FROM chat_logs\n            WHERE\n                chat_id    = " + chatId + "\n                AND id     < " + lastChatLogId + "\n                AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT 1\n        ")));
    }

    public final void e(long chatId, Pair<String, String> idComparator) {
        b(this.database.X3(l.m("\n            SELECT\n                LENGTH(message) AS msg_len,\n                LENGTH(attachment) AS attach_len,\n                LENGTH(v) AS vfield_len,\n                type AS type_value\n            FROM chat_logs\n            WHERE\n                chat_id    = " + chatId + "\n                AND id     " + idComparator.g() + " " + idComparator.h() + "\n                AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT 1\n        ")));
    }

    public final void f(long chatLogId) {
        this.lastReadChatLogId = Long.valueOf(chatLogId);
    }
}
