package com.kakao.talk.database;

import androidx.room.d;
import as.AbstractC1628c;
import as.AbstractC1644k;
import as.C0;
import as.C1630d;
import as.C1648m;
import as.C1692q0;
import as.C1695t;
import as.C1697v;
import as.D0;
import as.InterfaceC1690p0;
import as.InterfaceC1691q;
import as.InterfaceC1694s;
import as.InterfaceC1696u;
import as.Q0;
import as.R0;
import as.r;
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
import t5.b;
import w5.f;
import z5.h;

/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class MasterDatabase_Impl extends MasterDatabase {
    public volatile AbstractC1628c q;
    public volatile AbstractC1644k r;
    public volatile InterfaceC1696u s;
    public volatile InterfaceC1691q t;
    public volatile Q0 u;
    public volatile InterfaceC1690p0 v;
    public volatile C0 w;
    public volatile InterfaceC1694s x;

    @Override // com.kakao.talk.database.MasterDatabase
    public AbstractC1628c O() {
        AbstractC1628c abstractC1628c;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new C1630d(this);
                }
                abstractC1628c = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC1628c;
    }

    @Override // com.kakao.talk.database.MasterDatabase
    public AbstractC1644k P() {
        AbstractC1644k abstractC1644k;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new C1648m(this);
                }
                abstractC1644k = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC1644k;
    }

    @Override // com.kakao.talk.database.MasterDatabase
    public InterfaceC1691q Q() {
        InterfaceC1691q interfaceC1691q;
        if (this.t != null) {
            return this.t;
        }
        synchronized (this) {
            try {
                if (this.t == null) {
                    this.t = new r(this);
                }
                interfaceC1691q = this.t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1691q;
    }

    @Override // com.kakao.talk.database.MasterDatabase
    public InterfaceC1694s R() {
        InterfaceC1694s interfaceC1694s;
        if (this.x != null) {
            return this.x;
        }
        synchronized (this) {
            try {
                if (this.x == null) {
                    this.x = new C1695t(this);
                }
                interfaceC1694s = this.x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1694s;
    }

    @Override // com.kakao.talk.database.MasterDatabase
    public InterfaceC1696u S() {
        InterfaceC1696u interfaceC1696u;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                if (this.s == null) {
                    this.s = new C1697v(this);
                }
                interfaceC1696u = this.s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1696u;
    }

    @Override // com.kakao.talk.database.MasterDatabase
    public InterfaceC1690p0 T() {
        InterfaceC1690p0 interfaceC1690p0;
        if (this.v != null) {
            return this.v;
        }
        synchronized (this) {
            try {
                if (this.v == null) {
                    this.v = new C1692q0(this);
                }
                interfaceC1690p0 = this.v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1690p0;
    }

    @Override // com.kakao.talk.database.MasterDatabase
    public C0 U() {
        C0 c0;
        if (this.w != null) {
            return this.w;
        }
        synchronized (this) {
            try {
                if (this.w == null) {
                    this.w = new D0(this);
                }
                c0 = this.w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0;
    }

    @Override // com.kakao.talk.database.MasterDatabase
    public Q0 V() {
        Q0 q0;
        if (this.u != null) {
            return this.u;
        }
        synchronized (this) {
            try {
                if (this.u == null) {
                    this.u = new R0(this);
                }
                q0 = this.u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q0;
    }

    public d k() {
        return new d(this, new HashMap(0), new HashMap(0), new String[]{"chat_rooms", "chat_logs", "chat_sending_logs", "public_key_info", "secret_key_info", "warehouse_info", "chat_threads"});
    }

    public h l(g gVar) {
        return gVar.c.a(h.b.a(gVar.a).d(gVar.b).c(new u(gVar, new a(113), "668b9041e0bc0db4bcb53c5bf9463481", "3c77ca909df9e258b8b8e7667c0b0cca")).b());
    }

    public List<b> n(Map<Class<? extends t5.a>, t5.a> map) {
        return new ArrayList();
    }

    public Set<Class<? extends t5.a>> t() {
        return new HashSet();
    }

    public Map<Class<?>, List<Class<?>>> u() {
        HashMap map = new HashMap();
        map.put(AbstractC1628c.class, C1630d.x());
        map.put(AbstractC1644k.class, C1648m.g2());
        map.put(InterfaceC1696u.class, C1697v.q());
        map.put(InterfaceC1691q.class, r.c());
        map.put(Q0.class, R0.v());
        map.put(InterfaceC1690p0.class, C1692q0.a());
        map.put(C0.class, D0.e());
        map.put(InterfaceC1694s.class, C1695t.i());
        return map;
    }

    public class a extends u.b {
        public a(int i) {
            super(i);
        }

        public void a(z5.g gVar) {
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_rooms` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `id` INTEGER NOT NULL, `type` TEXT, `members` TEXT, `active_member_ids` TEXT, `last_log_id` INTEGER, `last_message` TEXT, `last_updated_at` INTEGER, `unread_count` INTEGER, `watermarks` TEXT, `temporary_message` TEXT, `v` TEXT, `ext` TEXT, `last_read_log_id` INTEGER, `last_update_seen_id` INTEGER, `active_members_count` INTEGER, `meta` TEXT, `is_hint` INTEGER, `private_meta` TEXT, `last_chat_log_type` INTEGER, `schat_token` INTEGER, `last_skey_token` INTEGER, `last_pk_tokens` TEXT, `link_id` INTEGER, `moim_meta` TEXT, `invite_info` TEXT, `blinded_member_ids` TEXT, `mute_until_at` INTEGER, `last_joined_log_id` INTEGER)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `chat_rooms_index1` ON `chat_rooms` (`id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_rooms_index2` ON `chat_rooms` (`last_updated_at`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_rooms_index4` ON `chat_rooms` (`unread_count`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_rooms_index5` ON `chat_rooms` (`link_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_logs` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `id` INTEGER NOT NULL, `type` INTEGER, `chat_id` INTEGER NOT NULL, `thread_id` INTEGER, `scope` INTEGER, `user_id` INTEGER, `message` TEXT, `attachment` TEXT, `created_at` INTEGER, `deleted_at` INTEGER, `client_message_id` INTEGER, `prev_id` INTEGER, `referer` INTEGER, `supplement` TEXT, `v` TEXT)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `chat_logs_index1` ON `chat_logs` (`chat_id`, `id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_logs_index2` ON `chat_logs` (`chat_id`, `created_at`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_logs_index4` ON `chat_logs` (`chat_id`, `type`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_logs_index6` ON `chat_logs` (`chat_id`, `thread_id`, `id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_logs_index7` ON `chat_logs` (`chat_id`, `thread_id`, `created_at`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_sending_logs` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `type` INTEGER, `chat_id` INTEGER NOT NULL, `thread_id` INTEGER, `scope` INTEGER, `message` TEXT, `attachment` TEXT, `created_at` INTEGER, `client_message_id` INTEGER, `supplement` TEXT, `v` TEXT, `is_silence` INTEGER NOT NULL)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_sending_logs_index1` ON `chat_sending_logs` (`chat_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `public_key_info` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `user_id` INTEGER NOT NULL, `pub_key_token` INTEGER NOT NULL, `encrypt_key` TEXT, `sign_key` TEXT, `chain_sign` TEXT, `create_at` INTEGER, `pk_set_token` INTEGER NOT NULL)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `public_key_index1` ON `public_key_info` (`user_id`, `pub_key_token`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `secret_key_info` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `chat_id` INTEGER NOT NULL, `secret_key_token` INTEGER NOT NULL, `secret_key` TEXT, `create_at` INTEGER)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `secret_key_index1` ON `secret_key_info` (`chat_id`, `secret_key_token`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `secret_key_index2` ON `secret_key_info` (`create_at`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `warehouse_info` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `chat_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `description` TEXT, `profile_url` TEXT, `host_id` TEXT NOT NULL, `accessible_pre_chat` INTEGER NOT NULL, `members_invitable` INTEGER NOT NULL, `status` TEXT NOT NULL, `revision` INTEGER NOT NULL, `is_show_welcome` INTEGER NOT NULL, `accessible_log_id` INTEGER NOT NULL, `user_delete_all_id` INTEGER NOT NULL, `create_at` INTEGER NOT NULL, `warehouse_backup_status` TEXT NOT NULL, `ai_chat_bot_management_role` TEXT NOT NULL, `permission` TEXT NOT NULL, `staff` TEXT NOT NULL, `pinCode` TEXT NOT NULL, `pinCode_expired_at` INTEGER NOT NULL, `restrictions` TEXT, FOREIGN KEY(`chat_id`) REFERENCES `chat_rooms`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `warehouse_key_index1` ON `warehouse_info` (`chat_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_threads` (`chat_id` INTEGER NOT NULL, `thread_id` INTEGER NOT NULL, `last_chat_log_id` INTEGER NOT NULL, `last_read_log_id` INTEGER NOT NULL, `last_display_log_id` INTEGER NOT NULL, `mentioned_chat_log_id` INTEGER, `new_chat_log_id` INTEGER, `has_mention` INTEGER NOT NULL, `has_new` INTEGER NOT NULL, `is_participating` INTEGER NOT NULL, `count` INTEGER NOT NULL, `alarm_enabled` INTEGER NOT NULL, `v` TEXT, PRIMARY KEY(`chat_id`, `thread_id`))");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_threads_index1` ON `chat_threads` (`chat_id`, `last_display_log_id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_threads_index2` ON `chat_threads` (`is_participating`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_threads_index3` ON `chat_threads` (`has_mention`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.j2("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '668b9041e0bc0db4bcb53c5bf9463481')");
        }

        public void b(z5.g gVar) {
            gVar.j2("DROP TABLE IF EXISTS `chat_rooms`");
            gVar.j2("DROP TABLE IF EXISTS `chat_logs`");
            gVar.j2("DROP TABLE IF EXISTS `chat_sending_logs`");
            gVar.j2("DROP TABLE IF EXISTS `public_key_info`");
            gVar.j2("DROP TABLE IF EXISTS `secret_key_info`");
            gVar.j2("DROP TABLE IF EXISTS `warehouse_info`");
            gVar.j2("DROP TABLE IF EXISTS `chat_threads`");
            List list = ((s) MasterDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).b(gVar);
                }
            }
        }

        public void c(z5.g gVar) {
            List list = ((s) MasterDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).a(gVar);
                }
            }
        }

        public void d(z5.g gVar) {
            ((s) MasterDatabase_Impl.this).a = gVar;
            gVar.j2("PRAGMA foreign_keys = ON");
            MasterDatabase_Impl.this.B(gVar);
            List list = ((s) MasterDatabase_Impl.this).h;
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
            HashMap map = new HashMap(29);
            map.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map.put("id", new f.a("id", "INTEGER", true, 0, (String) null, 1));
            map.put("type", new f.a("type", "TEXT", false, 0, (String) null, 1));
            map.put("members", new f.a("members", "TEXT", false, 0, (String) null, 1));
            map.put("active_member_ids", new f.a("active_member_ids", "TEXT", false, 0, (String) null, 1));
            map.put("last_log_id", new f.a("last_log_id", "INTEGER", false, 0, (String) null, 1));
            map.put("last_message", new f.a("last_message", "TEXT", false, 0, (String) null, 1));
            map.put("last_updated_at", new f.a("last_updated_at", "INTEGER", false, 0, (String) null, 1));
            map.put("unread_count", new f.a("unread_count", "INTEGER", false, 0, (String) null, 1));
            map.put("watermarks", new f.a("watermarks", "TEXT", false, 0, (String) null, 1));
            map.put("temporary_message", new f.a("temporary_message", "TEXT", false, 0, (String) null, 1));
            map.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            map.put("ext", new f.a("ext", "TEXT", false, 0, (String) null, 1));
            map.put("last_read_log_id", new f.a("last_read_log_id", "INTEGER", false, 0, (String) null, 1));
            map.put("last_update_seen_id", new f.a("last_update_seen_id", "INTEGER", false, 0, (String) null, 1));
            map.put("active_members_count", new f.a("active_members_count", "INTEGER", false, 0, (String) null, 1));
            map.put("meta", new f.a("meta", "TEXT", false, 0, (String) null, 1));
            map.put("is_hint", new f.a("is_hint", "INTEGER", false, 0, (String) null, 1));
            map.put("private_meta", new f.a("private_meta", "TEXT", false, 0, (String) null, 1));
            map.put("last_chat_log_type", new f.a("last_chat_log_type", "INTEGER", false, 0, (String) null, 1));
            map.put("schat_token", new f.a("schat_token", "INTEGER", false, 0, (String) null, 1));
            map.put("last_skey_token", new f.a("last_skey_token", "INTEGER", false, 0, (String) null, 1));
            map.put("last_pk_tokens", new f.a("last_pk_tokens", "TEXT", false, 0, (String) null, 1));
            map.put("link_id", new f.a("link_id", "INTEGER", false, 0, (String) null, 1));
            map.put("moim_meta", new f.a("moim_meta", "TEXT", false, 0, (String) null, 1));
            map.put("invite_info", new f.a("invite_info", "TEXT", false, 0, (String) null, 1));
            map.put("blinded_member_ids", new f.a("blinded_member_ids", "TEXT", false, 0, (String) null, 1));
            map.put("mute_until_at", new f.a("mute_until_at", "INTEGER", false, 0, (String) null, 1));
            map.put("last_joined_log_id", new f.a("last_joined_log_id", "INTEGER", false, 0, (String) null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(4);
            hashSet2.add(new f.e("chat_rooms_index1", true, Arrays.asList("id"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("chat_rooms_index2", false, Arrays.asList("last_updated_at"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("chat_rooms_index4", false, Arrays.asList("unread_count"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("chat_rooms_index5", false, Arrays.asList("link_id"), Arrays.asList("ASC")));
            f fVar = new f("chat_rooms", map, hashSet, hashSet2);
            f fVarA = f.a(gVar, "chat_rooms");
            if (!fVar.equals(fVarA)) {
                return new u.c(false, "chat_rooms(com.kakao.talk.database.entity.ChatRoomEntity).\n Expected:\n" + fVar + "\n Found:\n" + fVarA);
            }
            HashMap map2 = new HashMap(16);
            map2.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map2.put("id", new f.a("id", "INTEGER", true, 0, (String) null, 1));
            map2.put("type", new f.a("type", "INTEGER", false, 0, (String) null, 1));
            map2.put("chat_id", new f.a("chat_id", "INTEGER", true, 0, (String) null, 1));
            map2.put("thread_id", new f.a("thread_id", "INTEGER", false, 0, (String) null, 1));
            map2.put("scope", new f.a("scope", "INTEGER", false, 0, (String) null, 1));
            map2.put("user_id", new f.a("user_id", "INTEGER", false, 0, (String) null, 1));
            map2.put("message", new f.a("message", "TEXT", false, 0, (String) null, 1));
            map2.put("attachment", new f.a("attachment", "TEXT", false, 0, (String) null, 1));
            map2.put("created_at", new f.a("created_at", "INTEGER", false, 0, (String) null, 1));
            map2.put("deleted_at", new f.a("deleted_at", "INTEGER", false, 0, (String) null, 1));
            map2.put("client_message_id", new f.a("client_message_id", "INTEGER", false, 0, (String) null, 1));
            map2.put("prev_id", new f.a("prev_id", "INTEGER", false, 0, (String) null, 1));
            map2.put("referer", new f.a("referer", "INTEGER", false, 0, (String) null, 1));
            map2.put("supplement", new f.a("supplement", "TEXT", false, 0, (String) null, 1));
            map2.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(5);
            hashSet4.add(new f.e("chat_logs_index1", true, Arrays.asList("chat_id", "id"), Arrays.asList("ASC", "ASC")));
            hashSet4.add(new f.e("chat_logs_index2", false, Arrays.asList("chat_id", "created_at"), Arrays.asList("ASC", "ASC")));
            hashSet4.add(new f.e("chat_logs_index4", false, Arrays.asList("chat_id", "type"), Arrays.asList("ASC", "ASC")));
            hashSet4.add(new f.e("chat_logs_index6", false, Arrays.asList("chat_id", "thread_id", "id"), Arrays.asList("ASC", "ASC", "ASC")));
            hashSet4.add(new f.e("chat_logs_index7", false, Arrays.asList("chat_id", "thread_id", "created_at"), Arrays.asList("ASC", "ASC", "ASC")));
            f fVar2 = new f("chat_logs", map2, hashSet3, hashSet4);
            f fVarA2 = f.a(gVar, "chat_logs");
            if (!fVar2.equals(fVarA2)) {
                return new u.c(false, "chat_logs(com.kakao.talk.database.entity.ChatLogEntity).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarA2);
            }
            HashMap map3 = new HashMap(12);
            map3.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map3.put("type", new f.a("type", "INTEGER", false, 0, (String) null, 1));
            map3.put("chat_id", new f.a("chat_id", "INTEGER", true, 0, (String) null, 1));
            map3.put("thread_id", new f.a("thread_id", "INTEGER", false, 0, (String) null, 1));
            map3.put("scope", new f.a("scope", "INTEGER", false, 0, (String) null, 1));
            map3.put("message", new f.a("message", "TEXT", false, 0, (String) null, 1));
            map3.put("attachment", new f.a("attachment", "TEXT", false, 0, (String) null, 1));
            map3.put("created_at", new f.a("created_at", "INTEGER", false, 0, (String) null, 1));
            map3.put("client_message_id", new f.a("client_message_id", "INTEGER", false, 0, (String) null, 1));
            map3.put("supplement", new f.a("supplement", "TEXT", false, 0, (String) null, 1));
            map3.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            map3.put("is_silence", new f.a("is_silence", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet5 = new HashSet(0);
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new f.e("chat_sending_logs_index1", false, Arrays.asList("chat_id"), Arrays.asList("ASC")));
            f fVar3 = new f("chat_sending_logs", map3, hashSet5, hashSet6);
            f fVarA3 = f.a(gVar, "chat_sending_logs");
            if (!fVar3.equals(fVarA3)) {
                return new u.c(false, "chat_sending_logs(com.kakao.talk.database.entity.ChatSendingLogEntity).\n Expected:\n" + fVar3 + "\n Found:\n" + fVarA3);
            }
            HashMap map4 = new HashMap(8);
            map4.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map4.put("user_id", new f.a("user_id", "INTEGER", true, 0, (String) null, 1));
            map4.put("pub_key_token", new f.a("pub_key_token", "INTEGER", true, 0, (String) null, 1));
            map4.put("encrypt_key", new f.a("encrypt_key", "TEXT", false, 0, (String) null, 1));
            map4.put("sign_key", new f.a("sign_key", "TEXT", false, 0, (String) null, 1));
            map4.put("chain_sign", new f.a("chain_sign", "TEXT", false, 0, (String) null, 1));
            map4.put("create_at", new f.a("create_at", "INTEGER", false, 0, (String) null, 1));
            map4.put("pk_set_token", new f.a("pk_set_token", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet7 = new HashSet(0);
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new f.e("public_key_index1", true, Arrays.asList("user_id", "pub_key_token"), Arrays.asList("ASC", "ASC")));
            f fVar4 = new f("public_key_info", map4, hashSet7, hashSet8);
            f fVarA4 = f.a(gVar, "public_key_info");
            if (!fVar4.equals(fVarA4)) {
                return new u.c(false, "public_key_info(com.kakao.talk.database.entity.PublicKeyInfoEntity).\n Expected:\n" + fVar4 + "\n Found:\n" + fVarA4);
            }
            HashMap map5 = new HashMap(5);
            map5.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map5.put("chat_id", new f.a("chat_id", "INTEGER", true, 0, (String) null, 1));
            map5.put("secret_key_token", new f.a("secret_key_token", "INTEGER", true, 0, (String) null, 1));
            map5.put("secret_key", new f.a("secret_key", "TEXT", false, 0, (String) null, 1));
            map5.put("create_at", new f.a("create_at", "INTEGER", false, 0, (String) null, 1));
            HashSet hashSet9 = new HashSet(0);
            HashSet hashSet10 = new HashSet(2);
            hashSet10.add(new f.e("secret_key_index1", true, Arrays.asList("chat_id", "secret_key_token"), Arrays.asList("ASC", "ASC")));
            hashSet10.add(new f.e("secret_key_index2", false, Arrays.asList("create_at"), Arrays.asList("ASC")));
            f fVar5 = new f("secret_key_info", map5, hashSet9, hashSet10);
            f fVarA5 = f.a(gVar, "secret_key_info");
            if (!fVar5.equals(fVarA5)) {
                return new u.c(false, "secret_key_info(com.kakao.talk.database.entity.SecretKeyInfoEntity).\n Expected:\n" + fVar5 + "\n Found:\n" + fVarA5);
            }
            HashMap map6 = new HashMap(21);
            map6.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map6.put("chat_id", new f.a("chat_id", "INTEGER", true, 0, (String) null, 1));
            map6.put("name", new f.a("name", "TEXT", true, 0, (String) null, 1));
            map6.put("description", new f.a("description", "TEXT", false, 0, (String) null, 1));
            map6.put("profile_url", new f.a("profile_url", "TEXT", false, 0, (String) null, 1));
            map6.put("host_id", new f.a("host_id", "TEXT", true, 0, (String) null, 1));
            map6.put("accessible_pre_chat", new f.a("accessible_pre_chat", "INTEGER", true, 0, (String) null, 1));
            map6.put("members_invitable", new f.a("members_invitable", "INTEGER", true, 0, (String) null, 1));
            map6.put("status", new f.a("status", "TEXT", true, 0, (String) null, 1));
            map6.put("revision", new f.a("revision", "INTEGER", true, 0, (String) null, 1));
            map6.put("is_show_welcome", new f.a("is_show_welcome", "INTEGER", true, 0, (String) null, 1));
            map6.put("accessible_log_id", new f.a("accessible_log_id", "INTEGER", true, 0, (String) null, 1));
            map6.put("user_delete_all_id", new f.a("user_delete_all_id", "INTEGER", true, 0, (String) null, 1));
            map6.put("create_at", new f.a("create_at", "INTEGER", true, 0, (String) null, 1));
            map6.put("warehouse_backup_status", new f.a("warehouse_backup_status", "TEXT", true, 0, (String) null, 1));
            map6.put("ai_chat_bot_management_role", new f.a("ai_chat_bot_management_role", "TEXT", true, 0, (String) null, 1));
            map6.put("permission", new f.a("permission", "TEXT", true, 0, (String) null, 1));
            map6.put("staff", new f.a("staff", "TEXT", true, 0, (String) null, 1));
            map6.put("pinCode", new f.a("pinCode", "TEXT", true, 0, (String) null, 1));
            map6.put("pinCode_expired_at", new f.a("pinCode_expired_at", "INTEGER", true, 0, (String) null, 1));
            map6.put("restrictions", new f.a("restrictions", "TEXT", false, 0, (String) null, 1));
            HashSet hashSet11 = new HashSet(1);
            hashSet11.add(new f.c("chat_rooms", "CASCADE", "NO ACTION", Arrays.asList("chat_id"), Arrays.asList("id")));
            HashSet hashSet12 = new HashSet(1);
            hashSet12.add(new f.e("warehouse_key_index1", true, Arrays.asList("chat_id"), Arrays.asList("ASC")));
            f fVar6 = new f("warehouse_info", map6, hashSet11, hashSet12);
            f fVarA6 = f.a(gVar, "warehouse_info");
            if (!fVar6.equals(fVarA6)) {
                return new u.c(false, "warehouse_info(com.kakao.talk.database.entity.WarehouseInfoEntity).\n Expected:\n" + fVar6 + "\n Found:\n" + fVarA6);
            }
            HashMap map7 = new HashMap(13);
            map7.put("chat_id", new f.a("chat_id", "INTEGER", true, 1, (String) null, 1));
            map7.put("thread_id", new f.a("thread_id", "INTEGER", true, 2, (String) null, 1));
            map7.put("last_chat_log_id", new f.a("last_chat_log_id", "INTEGER", true, 0, (String) null, 1));
            map7.put("last_read_log_id", new f.a("last_read_log_id", "INTEGER", true, 0, (String) null, 1));
            map7.put("last_display_log_id", new f.a("last_display_log_id", "INTEGER", true, 0, (String) null, 1));
            map7.put("mentioned_chat_log_id", new f.a("mentioned_chat_log_id", "INTEGER", false, 0, (String) null, 1));
            map7.put("new_chat_log_id", new f.a("new_chat_log_id", "INTEGER", false, 0, (String) null, 1));
            map7.put("has_mention", new f.a("has_mention", "INTEGER", true, 0, (String) null, 1));
            map7.put("has_new", new f.a("has_new", "INTEGER", true, 0, (String) null, 1));
            map7.put("is_participating", new f.a("is_participating", "INTEGER", true, 0, (String) null, 1));
            map7.put("count", new f.a("count", "INTEGER", true, 0, (String) null, 1));
            map7.put("alarm_enabled", new f.a("alarm_enabled", "INTEGER", true, 0, (String) null, 1));
            map7.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            HashSet hashSet13 = new HashSet(0);
            HashSet hashSet14 = new HashSet(3);
            hashSet14.add(new f.e("chat_threads_index1", false, Arrays.asList("chat_id", "last_display_log_id"), Arrays.asList("ASC", "ASC")));
            hashSet14.add(new f.e("chat_threads_index2", false, Arrays.asList("is_participating"), Arrays.asList("ASC")));
            hashSet14.add(new f.e("chat_threads_index3", false, Arrays.asList("has_mention"), Arrays.asList("ASC")));
            f fVar7 = new f("chat_threads", map7, hashSet13, hashSet14);
            f fVarA7 = f.a(gVar, "chat_threads");
            if (fVar7.equals(fVarA7)) {
                return new u.c(true, (String) null);
            }
            return new u.c(false, "chat_threads(com.kakao.talk.thread.data.model.ChatThreadEntity).\n Expected:\n" + fVar7 + "\n Found:\n" + fVarA7);
        }

        public void e(z5.g gVar) {
        }
    }
}
