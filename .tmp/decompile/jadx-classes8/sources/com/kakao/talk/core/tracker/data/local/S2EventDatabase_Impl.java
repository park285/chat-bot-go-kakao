package com.kakao.talk.core.tracker.data.local;

import androidx.room.d;
import fr.C2518b;
import fr.InterfaceC2517a;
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
import t5.b;
import w5.f;
import z5.h;

/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S2EventDatabase_Impl extends S2EventDatabase {
    public volatile InterfaceC2517a q;

    @Override // com.kakao.talk.core.tracker.data.local.S2EventDatabase
    public InterfaceC2517a P() {
        InterfaceC2517a interfaceC2517a;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new C2518b(this);
                }
                interfaceC2517a = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC2517a;
    }

    public d k() {
        return new d(this, new HashMap(0), new HashMap(0), new String[]{"s2_events"});
    }

    public h l(g gVar) {
        return gVar.c.a(h.b.a(gVar.a).d(gVar.b).c(new u(gVar, new a(1), "a266cb7d691e9b143e42cdbcd57a886e", "3186abd1aadf32a68e080f6981198b5b")).b());
    }

    public List<b> n(Map<Class<? extends t5.a>, t5.a> map) {
        return new ArrayList();
    }

    public Set<Class<? extends t5.a>> t() {
        return new HashSet();
    }

    public Map<Class<?>, List<Class<?>>> u() {
        HashMap map = new HashMap();
        map.put(InterfaceC2517a.class, C2518b.f());
        return map;
    }

    public class a extends u.b {
        public a(int i) {
            super(i);
        }

        public void a(z5.g gVar) {
            gVar.j2("CREATE TABLE IF NOT EXISTS `s2_events` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `date` TEXT, `page_id` TEXT, `action_id` INTEGER, `metadata` TEXT, `time_stamp` INTEGER NOT NULL)");
            gVar.j2("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.j2("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a266cb7d691e9b143e42cdbcd57a886e')");
        }

        public void b(z5.g gVar) {
            gVar.j2("DROP TABLE IF EXISTS `s2_events`");
            List list = ((s) S2EventDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).b(gVar);
                }
            }
        }

        public void c(z5.g gVar) {
            List list = ((s) S2EventDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).a(gVar);
                }
            }
        }

        public void d(z5.g gVar) {
            ((s) S2EventDatabase_Impl.this).a = gVar;
            S2EventDatabase_Impl.this.B(gVar);
            List list = ((s) S2EventDatabase_Impl.this).h;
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
            HashMap map = new HashMap(6);
            map.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map.put("date", new f.a("date", "TEXT", false, 0, (String) null, 1));
            map.put("page_id", new f.a("page_id", "TEXT", false, 0, (String) null, 1));
            map.put("action_id", new f.a("action_id", "INTEGER", false, 0, (String) null, 1));
            map.put("metadata", new f.a("metadata", "TEXT", false, 0, (String) null, 1));
            map.put("time_stamp", new f.a("time_stamp", "INTEGER", true, 0, (String) null, 1));
            f fVar = new f("s2_events", map, new HashSet(0), new HashSet(0));
            f fVarA = f.a(gVar, "s2_events");
            if (fVar.equals(fVarA)) {
                return new u.c(true, (String) null);
            }
            return new u.c(false, "s2_events(com.kakao.talk.core.tracker.data.local.S2EventEntity).\n Expected:\n" + fVar + "\n Found:\n" + fVarA);
        }

        public void e(z5.g gVar) {
        }
    }
}
