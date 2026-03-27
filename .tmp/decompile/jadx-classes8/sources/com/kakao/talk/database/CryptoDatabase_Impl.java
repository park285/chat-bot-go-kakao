package com.kakao.talk.database;

import androidx.room.d;
import as.C1689p;
import as.InterfaceC1687o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import s5.s;
import s5.u;
import t5.b;
import w5.f;
import z5.g;
import z5.h;

/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class CryptoDatabase_Impl extends CryptoDatabase {
    public volatile InterfaceC1687o q;

    @Override // com.kakao.talk.database.CryptoDatabase
    public InterfaceC1687o O() {
        InterfaceC1687o interfaceC1687o;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new C1689p(this);
                }
                interfaceC1687o = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1687o;
    }

    public void h() {
        super.e();
        g writableDatabase = super.r().getWritableDatabase();
        try {
            super.g();
            writableDatabase.j2("DELETE FROM `chat_log_search`");
            super.K();
        } finally {
            super.m();
            writableDatabase.X3("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.g4()) {
                writableDatabase.j2("VACUUM");
            }
        }
    }

    public d k() {
        return new d(this, new HashMap(0), new HashMap(0), new String[]{"chat_log_search"});
    }

    public h l(s5.g gVar) {
        return gVar.c.a(h.b.a(gVar.a).d(gVar.b).c(new u(gVar, new a(1), "fd127cd3563d3cee849a3d490e40cae4", "64a21daf0afac4c3a3863af5deed81b5")).b());
    }

    public List<b> n(Map<Class<? extends t5.a>, t5.a> map) {
        return new ArrayList();
    }

    public Set<Class<? extends t5.a>> t() {
        return new HashSet();
    }

    public Map<Class<?>, List<Class<?>>> u() {
        HashMap map = new HashMap();
        map.put(InterfaceC1687o.class, C1689p.n());
        return map;
    }

    public class a extends u.b {
        public a(int i) {
            super(i);
        }

        public void a(g gVar) {
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_log_search` (`id` INTEGER NOT NULL, `type` INTEGER, `chat_id` INTEGER NOT NULL, `user_id` INTEGER, `created_at` INTEGER, `deleted_at` INTEGER, `searchable_text` TEXT, `mention_ids` TEXT, PRIMARY KEY(`id`))");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_log_search_index1` ON `chat_log_search` (`created_at`)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `chat_log_search_index2` ON `chat_log_search` (`chat_id`, `id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_log_search_index3` ON `chat_log_search` (`chat_id`, `created_at`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.j2("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'fd127cd3563d3cee849a3d490e40cae4')");
        }

        public void b(g gVar) {
            gVar.j2("DROP TABLE IF EXISTS `chat_log_search`");
            List list = ((s) CryptoDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).b(gVar);
                }
            }
        }

        public void c(g gVar) {
            List list = ((s) CryptoDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).a(gVar);
                }
            }
        }

        public void d(g gVar) {
            ((s) CryptoDatabase_Impl.this).a = gVar;
            CryptoDatabase_Impl.this.B(gVar);
            List list = ((s) CryptoDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).c(gVar);
                }
            }
        }

        public void f(g gVar) {
            w5.b.b(gVar);
        }

        public u.c g(g gVar) {
            HashMap map = new HashMap(8);
            map.put("id", new f.a("id", "INTEGER", true, 1, (String) null, 1));
            map.put("type", new f.a("type", "INTEGER", false, 0, (String) null, 1));
            map.put("chat_id", new f.a("chat_id", "INTEGER", true, 0, (String) null, 1));
            map.put("user_id", new f.a("user_id", "INTEGER", false, 0, (String) null, 1));
            map.put("created_at", new f.a("created_at", "INTEGER", false, 0, (String) null, 1));
            map.put("deleted_at", new f.a("deleted_at", "INTEGER", false, 0, (String) null, 1));
            map.put("searchable_text", new f.a("searchable_text", "TEXT", false, 0, (String) null, 1));
            map.put("mention_ids", new f.a("mention_ids", "TEXT", false, 0, (String) null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(3);
            hashSet2.add(new f.e("chat_log_search_index1", false, Arrays.asList("created_at"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("chat_log_search_index2", true, Arrays.asList("chat_id", "id"), Arrays.asList("ASC", "ASC")));
            hashSet2.add(new f.e("chat_log_search_index3", false, Arrays.asList("chat_id", "created_at"), Arrays.asList("ASC", "ASC")));
            f fVar = new f("chat_log_search", map, hashSet, hashSet2);
            f fVarA = f.a(gVar, "chat_log_search");
            if (fVar.equals(fVarA)) {
                return new u.c(true, (String) null);
            }
            return new u.c(false, "chat_log_search(com.kakao.talk.database.entity.ChatLogSearchEntity).\n Expected:\n" + fVar + "\n Found:\n" + fVarA);
        }

        public void e(g gVar) {
        }
    }
}
