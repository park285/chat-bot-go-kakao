package com.kakao.talk.chatbot.data;

import Lo.InterfaceC0802a;
import Lo.h;
import Lo.p;
import Lo.x;
import android.content.Context;
import android.database.Cursor;
import com.kakao.talk.application.App;
import com.kakao.talk.chatbot.data.AiChatBotDatabase;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1400A;
import s5.r;
import s5.s;
import t5.b;
import z5.g;

/* JADX INFO: compiled from: AiChatBotDatabase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/kakao/talk/chatbot/data/AiChatBotDatabase;", "Ls5/s;", "<init>", "()V", "LLo/h;", "b0", "()LLo/h;", "LLo/a;", "a0", "()LLo/a;", "LLo/p;", "c0", "()LLo/p;", "LLo/x;", "d0", "()LLo/x;", "o", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AiChatBotDatabase extends s {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy<AiChatBotDatabase> p = LazyKt__LazyJVMKt.b(new Function0() { // from class: Lo.j
        public final Object invoke() {
            return AiChatBotDatabase.e0();
        }
    });
    public static final b q = C1400A.a(1, 2, new Function1() { // from class: Lo.k
        public final Object invoke(Object obj) {
            return AiChatBotDatabase.R((z5.g) obj);
        }
    });
    public static final b r = C1400A.a(2, 3, new Function1() { // from class: Lo.l
        public final Object invoke(Object obj) {
            return AiChatBotDatabase.S((z5.g) obj);
        }
    });
    public static final b s = C1400A.a(3, 4, new Function1() { // from class: Lo.m
        public final Object invoke(Object obj) {
            return AiChatBotDatabase.T((z5.g) obj);
        }
    });
    public static final b t = C1400A.a(4, 5, new Function1() { // from class: Lo.n
        public final Object invoke(Object obj) {
            return AiChatBotDatabase.U((z5.g) obj);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.chatbot.data.AiChatBotDatabase$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AiChatBotDatabase.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\r\u001a\u00020\u00068GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/chatbot/data/AiChatBotDatabase$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/chatbot/data/AiChatBotDatabase;", "b", "(Landroid/content/Context;)Lcom/kakao/talk/chatbot/data/AiChatBotDatabase;", "sharedInstance$delegate", "Lkotlin/Lazy;", "c", "()Lcom/kakao/talk/chatbot/data/AiChatBotDatabase;", "sharedInstance", "", "DATABASE_NAME", "Ljava/lang/String;", "Lt5/b;", "MIGRATION_1_2", "Lt5/b;", "MIGRATION_2_3", "MIGRATION_3_4", "MIGRATION_4_5", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AiChatBotDatabase b(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.i(applicationContext, "getApplicationContext(...)");
            return (AiChatBotDatabase) r.a(applicationContext, AiChatBotDatabase.class, "ai_chat_bot_database.db").b(new b[]{AiChatBotDatabase.q, AiChatBotDatabase.r, AiChatBotDatabase.s, AiChatBotDatabase.t}).d();
        }

        public final AiChatBotDatabase c() {
            return (AiChatBotDatabase) AiChatBotDatabase.p.getValue();
        }

        public Companion() {
        }
    }

    public static final Unit R(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(ai_chat_bot_command)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE ai_chat_bot_command ADD COLUMN lastUsedAt INTEGER NOT NULL DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "lastUsedAt")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit S(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(ai_chat_bot_command)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE ai_chat_bot_command ADD COLUMN description TEXT NOT NULL DEFAULT ''");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "description")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit T(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS bot_command_logs (\n    _id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,\n    message TEXT,\n    attachment TEXT,\n    bookmark INTEGER NOT NULL,\n    encType INTEGER NOT NULL\n)");
        gVar.j2("CREATE TABLE IF NOT EXISTS chat_bot_ranking (\n    _id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,\n    botId TEXT,\n    profileId INTEGER,\n    profileName TEXT,\n    thumbnailUrl TEXT,\n    description TEXT\n)");
        return Unit.a;
    }

    public static final Unit U(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("  CREATE TABLE IF NOT EXISTS bot_command_logs_new (\n    _id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,\n    message TEXT,\n    attachment TEXT,\n    bookmarkAt INTEGER NOT NULL,\n    encType INTEGER NOT NULL\n)");
        gVar.j2("INSERT INTO bot_command_logs_new (_id, message, attachment, bookmarkAt, encType)\nSELECT _id, message, attachment, bookmark, encType\nFROM bot_command_logs");
        gVar.j2("DROP TABLE bot_command_logs");
        gVar.j2("ALTER TABLE bot_command_logs_new RENAME TO bot_command_logs");
        return Unit.a;
    }

    public static final AiChatBotDatabase e0() {
        return INSTANCE.b(App.I.a());
    }

    public abstract InterfaceC0802a a0();

    public abstract h b0();

    public abstract p c0();

    public abstract x d0();
}
