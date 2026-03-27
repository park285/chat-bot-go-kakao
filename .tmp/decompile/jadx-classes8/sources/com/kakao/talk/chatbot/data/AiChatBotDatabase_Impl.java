package com.kakao.talk.chatbot.data;

import Lo.InterfaceC0802a;
import Lo.b;
import Lo.h;
import Lo.i;
import Lo.p;
import Lo.t;
import Lo.x;
import Lo.z;
import androidx.room.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import s5.g;
import s5.s;
import s5.u;
import w5.f;
import z5.h;

/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class AiChatBotDatabase_Impl extends AiChatBotDatabase {
    public volatile h u;
    public volatile InterfaceC0802a v;
    public volatile p w;
    public volatile x x;

    @Override // com.kakao.talk.chatbot.data.AiChatBotDatabase
    public InterfaceC0802a a0() {
        InterfaceC0802a interfaceC0802a;
        if (this.v != null) {
            return this.v;
        }
        synchronized (this) {
            try {
                if (this.v == null) {
                    this.v = new b(this);
                }
                interfaceC0802a = this.v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0802a;
    }

    @Override // com.kakao.talk.chatbot.data.AiChatBotDatabase
    public h b0() {
        h hVar;
        if (this.u != null) {
            return this.u;
        }
        synchronized (this) {
            try {
                if (this.u == null) {
                    this.u = new i(this);
                }
                hVar = this.u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    @Override // com.kakao.talk.chatbot.data.AiChatBotDatabase
    public p c0() {
        p pVar;
        if (this.w != null) {
            return this.w;
        }
        synchronized (this) {
            try {
                if (this.w == null) {
                    this.w = new t(this);
                }
                pVar = this.w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVar;
    }

    @Override // com.kakao.talk.chatbot.data.AiChatBotDatabase
    public x d0() {
        x xVar;
        if (this.x != null) {
            return this.x;
        }
        synchronized (this) {
            try {
                if (this.x == null) {
                    this.x = new z(this);
                }
                xVar = this.x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVar;
    }

    public d k() {
        return new d(this, new HashMap(0), new HashMap(0), new String[]{"ai_chat_bot", "ai_chat_bot_command", "bot_command_logs", "chat_bot_ranking"});
    }

    public z5.h l(g gVar) {
        return gVar.c.a(h.b.a(gVar.a).d(gVar.b).c(new u(gVar, new a(5), "562aa379df36b0fedaacc40df4587373", "45a4141ca5fae89737ebb0717523a691")).b());
    }

    public List<t5.b> n(Map<Class<? extends t5.a>, t5.a> map) {
        return new ArrayList();
    }

    public Set<Class<? extends t5.a>> t() {
        return new HashSet();
    }

    public Map<Class<?>, List<Class<?>>> u() {
        HashMap map = new HashMap();
        map.put(Lo.h.class, i.e());
        map.put(InterfaceC0802a.class, b.j());
        map.put(p.class, t.v());
        map.put(x.class, z.i());
        return map;
    }

    public class a extends u.b {
        public a(int i) {
            super(i);
        }

        public void a(z5.g gVar) {
            gVar.j2("CREATE TABLE IF NOT EXISTS `ai_chat_bot` (`channelId` INTEGER NOT NULL, `ttl` INTEGER NOT NULL, `lastUpdatedAt` INTEGER NOT NULL, PRIMARY KEY(`channelId`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `ai_chat_bot_command` (`id` TEXT NOT NULL, `text` TEXT NOT NULL, `type` TEXT NOT NULL, `channelId` INTEGER NOT NULL, `order` INTEGER NOT NULL, `lastUsedAt` INTEGER NOT NULL, `description` TEXT NOT NULL, PRIMARY KEY(`id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `bot_command_logs` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `message` TEXT, `attachment` TEXT, `bookmarkAt` INTEGER NOT NULL, `encType` INTEGER NOT NULL)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_bot_ranking` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `botId` TEXT, `profileId` INTEGER, `profileName` TEXT, `thumbnailUrl` TEXT, `description` TEXT)");
            gVar.j2("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.j2("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '562aa379df36b0fedaacc40df4587373')");
        }

        public void b(z5.g gVar) {
            gVar.j2("DROP TABLE IF EXISTS `ai_chat_bot`");
            gVar.j2("DROP TABLE IF EXISTS `ai_chat_bot_command`");
            gVar.j2("DROP TABLE IF EXISTS `bot_command_logs`");
            gVar.j2("DROP TABLE IF EXISTS `chat_bot_ranking`");
            List list = ((s) AiChatBotDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).b(gVar);
                }
            }
        }

        public void c(z5.g gVar) {
            List list = ((s) AiChatBotDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).a(gVar);
                }
            }
        }

        public void d(z5.g gVar) {
            ((s) AiChatBotDatabase_Impl.this).a = gVar;
            AiChatBotDatabase_Impl.this.B(gVar);
            List list = ((s) AiChatBotDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).c(gVar);
                }
            }
        }

        public void f(z5.g gVar) {
            w5.b.b(gVar);
        }

        public u.c g(z5.g gVar) {
            HashMap map = new HashMap(3);
            map.put("channelId", new f.a("channelId", "INTEGER", true, 1, (String) null, 1));
            map.put("ttl", new f.a("ttl", "INTEGER", true, 0, (String) null, 1));
            map.put("lastUpdatedAt", new f.a("lastUpdatedAt", "INTEGER", true, 0, (String) null, 1));
            f fVar = new f("ai_chat_bot", map, new HashSet(0), new HashSet(0));
            f fVarA = f.a(gVar, "ai_chat_bot");
            if (!fVar.equals(fVarA)) {
                return new u.c(false, "ai_chat_bot(com.kakao.talk.chatbot.data.AiChatBotEntity).\n Expected:\n" + fVar + "\n Found:\n" + fVarA);
            }
            HashMap map2 = new HashMap(7);
            map2.put("id", new f.a("id", "TEXT", true, 1, (String) null, 1));
            map2.put("text", new f.a("text", "TEXT", true, 0, (String) null, 1));
            map2.put("type", new f.a("type", "TEXT", true, 0, (String) null, 1));
            map2.put("channelId", new f.a("channelId", "INTEGER", true, 0, (String) null, 1));
            map2.put("order", new f.a("order", "INTEGER", true, 0, (String) null, 1));
            map2.put("lastUsedAt", new f.a("lastUsedAt", "INTEGER", true, 0, (String) null, 1));
            map2.put("description", new f.a("description", "TEXT", true, 0, (String) null, 1));
            f fVar2 = new f("ai_chat_bot_command", map2, new HashSet(0), new HashSet(0));
            f fVarA2 = f.a(gVar, "ai_chat_bot_command");
            if (!fVar2.equals(fVarA2)) {
                return new u.c(false, "ai_chat_bot_command(com.kakao.talk.chatbot.data.AiChatBotCommandEntity).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarA2);
            }
            HashMap map3 = new HashMap(5);
            map3.put("_id", new f.a("_id", "INTEGER", true, 1, (String) null, 1));
            map3.put("message", new f.a("message", "TEXT", false, 0, (String) null, 1));
            map3.put("attachment", new f.a("attachment", "TEXT", false, 0, (String) null, 1));
            map3.put("bookmarkAt", new f.a("bookmarkAt", "INTEGER", true, 0, (String) null, 1));
            map3.put("encType", new f.a("encType", "INTEGER", true, 0, (String) null, 1));
            f fVar3 = new f("bot_command_logs", map3, new HashSet(0), new HashSet(0));
            f fVarA3 = f.a(gVar, "bot_command_logs");
            if (!fVar3.equals(fVarA3)) {
                return new u.c(false, "bot_command_logs(com.kakao.talk.chatbot.data.BotCommandLogEntity).\n Expected:\n" + fVar3 + "\n Found:\n" + fVarA3);
            }
            HashMap map4 = new HashMap(6);
            map4.put("_id", new f.a("_id", "INTEGER", true, 1, (String) null, 1));
            map4.put("botId", new f.a("botId", "TEXT", false, 0, (String) null, 1));
            map4.put("profileId", new f.a("profileId", "INTEGER", false, 0, (String) null, 1));
            map4.put("profileName", new f.a("profileName", "TEXT", false, 0, (String) null, 1));
            map4.put("thumbnailUrl", new f.a("thumbnailUrl", "TEXT", false, 0, (String) null, 1));
            map4.put("description", new f.a("description", "TEXT", false, 0, (String) null, 1));
            f fVar4 = new f("chat_bot_ranking", map4, new HashSet(0), new HashSet(0));
            f fVarA4 = f.a(gVar, "chat_bot_ranking");
            if (fVar4.equals(fVarA4)) {
                return new u.c(true, (String) null);
            }
            return new u.c(false, "chat_bot_ranking(com.kakao.talk.chatbot.data.ChatBotRankingEntity).\n Expected:\n" + fVar4 + "\n Found:\n" + fVarA4);
        }

        public void e(z5.g gVar) {
        }
    }
}
