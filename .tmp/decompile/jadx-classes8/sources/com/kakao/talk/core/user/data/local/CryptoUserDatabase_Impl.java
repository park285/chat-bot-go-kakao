package com.kakao.talk.core.user.data.local;

import Ir.c;
import Ir.e;
import Ir.h;
import Ir.i;
import Ir.j;
import Ir.v;
import Sr.b;
import Sr.d;
import java.util.ArrayList;
import java.util.Arrays;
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
public final class CryptoUserDatabase_Impl extends CryptoUserDatabase {
    public volatile j q;
    public volatile b r;
    public volatile Ir.a s;
    public volatile h t;
    public volatile c u;

    @Override // com.kakao.talk.core.user.data.local.CryptoUserDatabase
    public Ir.a N() {
        Ir.a aVar;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                if (this.s == null) {
                    this.s = new Ir.b(this);
                }
                aVar = this.s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.user.data.local.CryptoUserDatabase
    public c O() {
        c cVar;
        if (this.u != null) {
            return this.u;
        }
        synchronized (this) {
            try {
                if (this.u == null) {
                    this.u = new e(this);
                }
                cVar = this.u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @Override // com.kakao.talk.core.user.data.local.CryptoUserDatabase
    public h Q() {
        h hVar;
        if (this.t != null) {
            return this.t;
        }
        synchronized (this) {
            try {
                if (this.t == null) {
                    this.t = new i(this);
                }
                hVar = this.t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    @Override // com.kakao.talk.core.user.data.local.CryptoUserDatabase
    public j R() {
        j jVar;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new v(this);
                }
                jVar = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    @Override // com.kakao.talk.core.user.data.local.CryptoUserDatabase
    public b S() {
        b bVar;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new d(this);
                }
                bVar = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public androidx.room.d k() {
        return new androidx.room.d(this, new HashMap(0), new HashMap(0), new String[]{"user", "user_profile", "blocked_users", "user_contact", "feed_hidden_users"});
    }

    public z5.h l(g gVar) {
        return gVar.c.a(h.b.a(gVar.a).d(gVar.b).c(new u(gVar, new a(9), "b2b17447be487cfe6543812a64a5be71", "54ba063007276a4e5901a791c23723e0")).b());
    }

    public List<t5.b> n(Map<Class<? extends t5.a>, t5.a> map) {
        return new ArrayList();
    }

    public Set<Class<? extends t5.a>> t() {
        return new HashSet();
    }

    public Map<Class<?>, List<Class<?>>> u() {
        HashMap map = new HashMap();
        map.put(j.class, v.m1());
        map.put(b.class, d.z());
        map.put(Ir.a.class, Ir.b.m());
        map.put(Ir.h.class, i.i());
        map.put(c.class, e.d());
        return map;
    }

    public class a extends u.b {
        public a(int i) {
            super(i);
        }

        public void a(z5.g gVar) {
            gVar.j2("CREATE TABLE IF NOT EXISTS `user` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `id` INTEGER NOT NULL, `account_id` INTEGER, `nickname` TEXT NOT NULL, `profile_image_url` TEXT, `full_profile_image_url` TEXT, `original_profile_image_url` TEXT, `status_message` TEXT, `relation` INTEGER NOT NULL, `phone_number` TEXT NOT NULL, `raw_phone_number` TEXT, `phonetic_name` TEXT, `brand_new` INTEGER NOT NULL, `favorite` INTEGER NOT NULL, `blocked` INTEGER NOT NULL, `friend_nickname` TEXT, `user_type` INTEGER NOT NULL, `hidden` INTEGER NOT NULL, `purged` INTEGER NOT NULL, `suspended` INTEGER NOT NULL, `involved_chat_ids` TEXT, `contact_name` TEXT, `created_at` INTEGER, `new_badge_updated_at` INTEGER, `new_badge_seen_at` INTEGER, `screen_token` INTEGER, `access_permit` TEXT, `suspected_impostor` INTEGER NOT NULL, `country_iso` TEXT, `memorial` INTEGER NOT NULL, `verified_creator` INTEGER NOT NULL)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `index_user_id` ON `user` (`id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `index_user_relation` ON `user` (`relation`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `user_profile` (`id` INTEGER NOT NULL, `profile_id` TEXT, `profile_action` TEXT, `birthday_bottom_sheet_last_seen` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `blocked_users` (`user_id` INTEGER NOT NULL, `nickname` TEXT, `profile_image_url` TEXT, `block_type` INTEGER NOT NULL DEFAULT 0, `user_type` INTEGER NOT NULL DEFAULT 0, `suspected_impostor` INTEGER, PRIMARY KEY(`user_id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `user_contact` (`phone_number` TEXT NOT NULL, `raw_phone_number` TEXT NOT NULL, `name` TEXT, `phonetic_name` TEXT, PRIMARY KEY(`phone_number`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `feed_hidden_users` (`user_id` INTEGER NOT NULL, PRIMARY KEY(`user_id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.j2("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b2b17447be487cfe6543812a64a5be71')");
        }

        public void b(z5.g gVar) {
            gVar.j2("DROP TABLE IF EXISTS `user`");
            gVar.j2("DROP TABLE IF EXISTS `user_profile`");
            gVar.j2("DROP TABLE IF EXISTS `blocked_users`");
            gVar.j2("DROP TABLE IF EXISTS `user_contact`");
            gVar.j2("DROP TABLE IF EXISTS `feed_hidden_users`");
            List list = ((s) CryptoUserDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).b(gVar);
                }
            }
        }

        public void c(z5.g gVar) {
            List list = ((s) CryptoUserDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).a(gVar);
                }
            }
        }

        public void d(z5.g gVar) {
            ((s) CryptoUserDatabase_Impl.this).a = gVar;
            CryptoUserDatabase_Impl.this.B(gVar);
            List list = ((s) CryptoUserDatabase_Impl.this).h;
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
            HashMap map = new HashMap(31);
            map.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map.put("id", new f.a("id", "INTEGER", true, 0, (String) null, 1));
            map.put("account_id", new f.a("account_id", "INTEGER", false, 0, (String) null, 1));
            map.put("nickname", new f.a("nickname", "TEXT", true, 0, (String) null, 1));
            map.put("profile_image_url", new f.a("profile_image_url", "TEXT", false, 0, (String) null, 1));
            map.put("full_profile_image_url", new f.a("full_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map.put("original_profile_image_url", new f.a("original_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map.put("status_message", new f.a("status_message", "TEXT", false, 0, (String) null, 1));
            map.put("relation", new f.a("relation", "INTEGER", true, 0, (String) null, 1));
            map.put("phone_number", new f.a("phone_number", "TEXT", true, 0, (String) null, 1));
            map.put("raw_phone_number", new f.a("raw_phone_number", "TEXT", false, 0, (String) null, 1));
            map.put("phonetic_name", new f.a("phonetic_name", "TEXT", false, 0, (String) null, 1));
            map.put("brand_new", new f.a("brand_new", "INTEGER", true, 0, (String) null, 1));
            map.put("favorite", new f.a("favorite", "INTEGER", true, 0, (String) null, 1));
            map.put("blocked", new f.a("blocked", "INTEGER", true, 0, (String) null, 1));
            map.put("friend_nickname", new f.a("friend_nickname", "TEXT", false, 0, (String) null, 1));
            map.put("user_type", new f.a("user_type", "INTEGER", true, 0, (String) null, 1));
            map.put("hidden", new f.a("hidden", "INTEGER", true, 0, (String) null, 1));
            map.put("purged", new f.a("purged", "INTEGER", true, 0, (String) null, 1));
            map.put("suspended", new f.a("suspended", "INTEGER", true, 0, (String) null, 1));
            map.put("involved_chat_ids", new f.a("involved_chat_ids", "TEXT", false, 0, (String) null, 1));
            map.put("contact_name", new f.a("contact_name", "TEXT", false, 0, (String) null, 1));
            map.put("created_at", new f.a("created_at", "INTEGER", false, 0, (String) null, 1));
            map.put("new_badge_updated_at", new f.a("new_badge_updated_at", "INTEGER", false, 0, (String) null, 1));
            map.put("new_badge_seen_at", new f.a("new_badge_seen_at", "INTEGER", false, 0, (String) null, 1));
            map.put("screen_token", new f.a("screen_token", "INTEGER", false, 0, (String) null, 1));
            map.put("access_permit", new f.a("access_permit", "TEXT", false, 0, (String) null, 1));
            map.put("suspected_impostor", new f.a("suspected_impostor", "INTEGER", true, 0, (String) null, 1));
            map.put("country_iso", new f.a("country_iso", "TEXT", false, 0, (String) null, 1));
            map.put("memorial", new f.a("memorial", "INTEGER", true, 0, (String) null, 1));
            map.put("verified_creator", new f.a("verified_creator", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new f.e("index_user_id", true, Arrays.asList("id"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("index_user_relation", false, Arrays.asList("relation"), Arrays.asList("ASC")));
            f fVar = new f("user", map, hashSet, hashSet2);
            f fVarA = f.a(gVar, "user");
            if (!fVar.equals(fVarA)) {
                return new u.c(false, "user(com.kakao.talk.core.user.data.local.entity.UserEntity).\n Expected:\n" + fVar + "\n Found:\n" + fVarA);
            }
            HashMap map2 = new HashMap(4);
            map2.put("id", new f.a("id", "INTEGER", true, 1, (String) null, 1));
            map2.put("profile_id", new f.a("profile_id", "TEXT", false, 0, (String) null, 1));
            map2.put("profile_action", new f.a("profile_action", "TEXT", false, 0, (String) null, 1));
            map2.put("birthday_bottom_sheet_last_seen", new f.a("birthday_bottom_sheet_last_seen", "INTEGER", true, 0, (String) null, 1));
            f fVar2 = new f("user_profile", map2, new HashSet(0), new HashSet(0));
            f fVarA2 = f.a(gVar, "user_profile");
            if (!fVar2.equals(fVarA2)) {
                return new u.c(false, "user_profile(com.kakao.talk.core.userprofile.data.local.UserProfileEntity).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarA2);
            }
            HashMap map3 = new HashMap(6);
            map3.put("user_id", new f.a("user_id", "INTEGER", true, 1, (String) null, 1));
            map3.put("nickname", new f.a("nickname", "TEXT", false, 0, (String) null, 1));
            map3.put("profile_image_url", new f.a("profile_image_url", "TEXT", false, 0, (String) null, 1));
            map3.put("block_type", new f.a("block_type", "INTEGER", true, 0, "0", 1));
            map3.put("user_type", new f.a("user_type", "INTEGER", true, 0, "0", 1));
            map3.put("suspected_impostor", new f.a("suspected_impostor", "INTEGER", false, 0, (String) null, 1));
            f fVar3 = new f("blocked_users", map3, new HashSet(0), new HashSet(0));
            f fVarA3 = f.a(gVar, "blocked_users");
            if (!fVar3.equals(fVarA3)) {
                return new u.c(false, "blocked_users(com.kakao.talk.core.user.data.local.entity.BlockedUserEntity).\n Expected:\n" + fVar3 + "\n Found:\n" + fVarA3);
            }
            HashMap map4 = new HashMap(4);
            map4.put("phone_number", new f.a("phone_number", "TEXT", true, 1, (String) null, 1));
            map4.put("raw_phone_number", new f.a("raw_phone_number", "TEXT", true, 0, (String) null, 1));
            map4.put("name", new f.a("name", "TEXT", false, 0, (String) null, 1));
            map4.put("phonetic_name", new f.a("phonetic_name", "TEXT", false, 0, (String) null, 1));
            f fVar4 = new f("user_contact", map4, new HashSet(0), new HashSet(0));
            f fVarA4 = f.a(gVar, "user_contact");
            if (!fVar4.equals(fVarA4)) {
                return new u.c(false, "user_contact(com.kakao.talk.core.user.data.local.entity.UserContactEntity).\n Expected:\n" + fVar4 + "\n Found:\n" + fVarA4);
            }
            HashMap map5 = new HashMap(1);
            map5.put("user_id", new f.a("user_id", "INTEGER", true, 1, (String) null, 1));
            f fVar5 = new f("feed_hidden_users", map5, new HashSet(0), new HashSet(0));
            f fVarA5 = f.a(gVar, "feed_hidden_users");
            if (fVar5.equals(fVarA5)) {
                return new u.c(true, (String) null);
            }
            return new u.c(false, "feed_hidden_users(com.kakao.talk.core.user.data.local.entity.FeedHiddenUserEntity).\n Expected:\n" + fVar5 + "\n Found:\n" + fVarA5);
        }

        public void e(z5.g gVar) {
        }
    }
}
