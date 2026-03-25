package com.kakao.talk.database;

import as.A;
import as.A0;
import as.AbstractC1643j0;
import as.AbstractC1647l0;
import as.AbstractC1686n0;
import as.AbstractC1700y;
import as.B;
import as.B0;
import as.C1625a0;
import as.C1626b;
import as.C1633e0;
import as.C1634f;
import as.C1637g0;
import as.C1641i0;
import as.C1645k0;
import as.C1684m0;
import as.C1688o0;
import as.D;
import as.E;
import as.E0;
import as.F;
import as.G;
import as.I;
import as.InterfaceC1624a;
import as.InterfaceC1631d0;
import as.InterfaceC1632e;
import as.InterfaceC1635f0;
import as.InterfaceC1639h0;
import as.InterfaceC1693r0;
import as.J;
import as.L;
import as.O;
import as.O0;
import as.Q;
import as.T;
import as.U;
import as.V;
import as.W;
import as.X;
import as.s0;
import as.t0;
import as.w0;
import as.x0;
import as.z0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import js.b;
import js.c;
import qs.d;
import qs.e;
import ry0.C2560r;
import ry0.InterfaceC2555p;
import s5.g;
import s5.s;
import s5.u;
import w5.f;
import z5.h;

/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class SecondaryDatabase_Impl extends SecondaryDatabase {
    public volatile T A;
    public volatile InterfaceC1631d0 B;
    public volatile InterfaceC1639h0 C;
    public volatile InterfaceC1635f0 D;
    public volatile AbstractC1643j0 E;
    public volatile InterfaceC1632e F;
    public volatile b G;
    public volatile InterfaceC1624a H;
    public volatile V I;
    public volatile d J;
    public volatile qs.b K;
    public volatile InterfaceC1693r0 L;
    public volatile ks.b M;
    public volatile AbstractC1647l0 N;
    public volatile x0 O;
    public volatile O P;
    public volatile InterfaceC2555p Q;
    public volatile E0 q;
    public volatile AbstractC1686n0 r;
    public volatile A0 s;
    public volatile J t;
    public volatile B u;
    public volatile AbstractC1700y v;
    public volatile t0 w;
    public volatile E x;
    public volatile G y;
    public volatile X z;

    @Override // com.kakao.talk.database.SecondaryDatabase
    public InterfaceC1624a O() {
        InterfaceC1624a interfaceC1624a;
        if (this.H != null) {
            return this.H;
        }
        synchronized (this) {
            try {
                if (this.H == null) {
                    this.H = new C1626b(this);
                }
                interfaceC1624a = this.H;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1624a;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public InterfaceC1632e P() {
        InterfaceC1632e interfaceC1632e;
        if (this.F != null) {
            return this.F;
        }
        synchronized (this) {
            try {
                if (this.F == null) {
                    this.F = new C1634f(this);
                }
                interfaceC1632e = this.F;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1632e;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public b Q() {
        b bVar;
        if (this.G != null) {
            return this.G;
        }
        synchronized (this) {
            try {
                if (this.G == null) {
                    this.G = new c(this);
                }
                bVar = this.G;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public AbstractC1700y R() {
        AbstractC1700y abstractC1700y;
        if (this.v != null) {
            return this.v;
        }
        synchronized (this) {
            try {
                if (this.v == null) {
                    this.v = new A(this);
                }
                abstractC1700y = this.v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC1700y;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public B S() {
        B b;
        if (this.u != null) {
            return this.u;
        }
        synchronized (this) {
            try {
                if (this.u == null) {
                    this.u = new D(this);
                }
                b = this.u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public E T() {
        E e;
        if (this.x != null) {
            return this.x;
        }
        synchronized (this) {
            try {
                if (this.x == null) {
                    this.x = new F(this);
                }
                e = this.x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public G U() {
        G g;
        if (this.y != null) {
            return this.y;
        }
        synchronized (this) {
            try {
                if (this.y == null) {
                    this.y = new I(this);
                }
                g = this.y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return g;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public J V() {
        J j;
        if (this.t != null) {
            return this.t;
        }
        synchronized (this) {
            try {
                if (this.t == null) {
                    this.t = new L(this);
                }
                j = this.t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public t0 W() {
        t0 t0Var;
        if (this.w != null) {
            return this.w;
        }
        synchronized (this) {
            try {
                if (this.w == null) {
                    this.w = new w0(this);
                }
                t0Var = this.w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t0Var;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public O X() {
        O o;
        if (this.P != null) {
            return this.P;
        }
        synchronized (this) {
            try {
                if (this.P == null) {
                    this.P = new Q(this);
                }
                o = this.P;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public T Y() {
        T t;
        if (this.A != null) {
            return this.A;
        }
        synchronized (this) {
            try {
                if (this.A == null) {
                    this.A = new U(this);
                }
                t = this.A;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public V Z() {
        V v;
        if (this.I != null) {
            return this.I;
        }
        synchronized (this) {
            try {
                if (this.I == null) {
                    this.I = new W(this);
                }
                v = this.I;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public X a0() {
        X x;
        if (this.z != null) {
            return this.z;
        }
        synchronized (this) {
            try {
                if (this.z == null) {
                    this.z = new C1625a0(this);
                }
                x = this.z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return x;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public InterfaceC1631d0 b0() {
        InterfaceC1631d0 interfaceC1631d0;
        if (this.B != null) {
            return this.B;
        }
        synchronized (this) {
            try {
                if (this.B == null) {
                    this.B = new C1633e0(this);
                }
                interfaceC1631d0 = this.B;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1631d0;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public InterfaceC1635f0 c0() {
        InterfaceC1635f0 interfaceC1635f0;
        if (this.D != null) {
            return this.D;
        }
        synchronized (this) {
            try {
                if (this.D == null) {
                    this.D = new C1637g0(this);
                }
                interfaceC1635f0 = this.D;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1635f0;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public InterfaceC1639h0 d0() {
        InterfaceC1639h0 interfaceC1639h0;
        if (this.C != null) {
            return this.C;
        }
        synchronized (this) {
            try {
                if (this.C == null) {
                    this.C = new C1641i0(this);
                }
                interfaceC1639h0 = this.C;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1639h0;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public AbstractC1643j0 e0() {
        AbstractC1643j0 abstractC1643j0;
        if (this.E != null) {
            return this.E;
        }
        synchronized (this) {
            try {
                if (this.E == null) {
                    this.E = new C1645k0(this);
                }
                abstractC1643j0 = this.E;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC1643j0;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public AbstractC1647l0 f0() {
        AbstractC1647l0 abstractC1647l0;
        if (this.N != null) {
            return this.N;
        }
        synchronized (this) {
            try {
                if (this.N == null) {
                    this.N = new C1684m0(this);
                }
                abstractC1647l0 = this.N;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC1647l0;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public qs.b g0() {
        qs.b bVar;
        if (this.K != null) {
            return this.K;
        }
        synchronized (this) {
            try {
                if (this.K == null) {
                    this.K = new qs.c(this);
                }
                bVar = this.K;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public d h0() {
        d dVar;
        if (this.J != null) {
            return this.J;
        }
        synchronized (this) {
            try {
                if (this.J == null) {
                    this.J = new e(this);
                }
                dVar = this.J;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public AbstractC1686n0 i0() {
        AbstractC1686n0 abstractC1686n0;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new C1688o0(this);
                }
                abstractC1686n0 = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC1686n0;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public InterfaceC1693r0 j0() {
        InterfaceC1693r0 interfaceC1693r0;
        if (this.L != null) {
            return this.L;
        }
        synchronized (this) {
            try {
                if (this.L == null) {
                    this.L = new s0(this);
                }
                interfaceC1693r0 = this.L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1693r0;
    }

    public androidx.room.d k() {
        return new androidx.room.d(this, new HashMap(0), new HashMap(0), new String[]{"friends", "plusfriend_add_info", "item", "item_resource", "recently_emoticons", "favorite_emoticons", "emoticon_instant_keyword", "url_log", "open_link", "open_profile", "music_playlist", "music_history", "music_recent_playlist", "s2_events", "inapp_browser_url", "emoticon_keyword_dictionary", "file_path", "openchat_bot_command", "chat_log_bookmarks", "chat_log_meta", "call_log", "geo_location_log", "recent_sent_file", "tch_chat_log_meta", "open_chat_member", "recommended_friends", "expiring_media_alarm_logs", "expiring_media_alarm_log_chat_log_mapper"});
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public x0 k0() {
        x0 x0Var;
        if (this.O != null) {
            return this.O;
        }
        synchronized (this) {
            try {
                if (this.O == null) {
                    this.O = new z0(this);
                }
                x0Var = this.O;
            } catch (Throwable th) {
                throw th;
            }
        }
        return x0Var;
    }

    public h l(g gVar) {
        return gVar.c.a(h.b.a(gVar.a).d(gVar.b).c(new u(gVar, new a(79), "4cb17927f38cf159daf3002602e732b2", "88284958a3ad99f9ab5fd2898b729775")).b());
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public A0 l0() {
        A0 a0;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                if (this.s == null) {
                    this.s = new B0(this);
                }
                a0 = this.s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a0;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public E0 m0() {
        E0 e0;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new O0(this);
                }
                e0 = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e0;
    }

    public List<t5.b> n(Map<Class<? extends t5.a>, t5.a> map) {
        return new ArrayList();
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public ks.b n0() {
        ks.b bVar;
        if (this.M != null) {
            return this.M;
        }
        synchronized (this) {
            try {
                if (this.M == null) {
                    this.M = new ks.c(this);
                }
                bVar = this.M;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // com.kakao.talk.database.SecondaryDatabase
    public InterfaceC2555p o0() {
        InterfaceC2555p interfaceC2555p;
        if (this.Q != null) {
            return this.Q;
        }
        synchronized (this) {
            try {
                if (this.Q == null) {
                    this.Q = new C2560r(this);
                }
                interfaceC2555p = this.Q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC2555p;
    }

    public Set<Class<? extends t5.a>> t() {
        return new HashSet();
    }

    public Map<Class<?>, List<Class<?>>> u() {
        HashMap map = new HashMap();
        map.put(E0.class, O0.N0());
        map.put(AbstractC1686n0.class, C1688o0.g());
        map.put(A0.class, B0.c());
        map.put(J.class, L.l());
        map.put(B.class, D.k());
        map.put(AbstractC1700y.class, A.p());
        map.put(t0.class, w0.t());
        map.put(E.class, F.m());
        map.put(G.class, I.o());
        map.put(X.class, C1625a0.t());
        map.put(T.class, U.i());
        map.put(InterfaceC1631d0.class, C1633e0.j());
        map.put(InterfaceC1639h0.class, C1641i0.f());
        map.put(InterfaceC1635f0.class, C1637g0.n());
        map.put(AbstractC1643j0.class, C1645k0.i());
        map.put(InterfaceC1632e.class, C1634f.p());
        map.put(b.class, c.j());
        map.put(InterfaceC1624a.class, C1626b.m());
        map.put(V.class, W.g());
        map.put(d.class, e.j());
        map.put(qs.b.class, qs.c.i());
        map.put(InterfaceC1693r0.class, s0.q());
        map.put(ks.b.class, ks.c.f());
        map.put(AbstractC1647l0.class, C1684m0.j());
        map.put(x0.class, z0.m());
        map.put(O.class, Q.t());
        map.put(InterfaceC2555p.class, C2560r.p());
        return map;
    }

    public class a extends u.b {
        public a(int i) {
            super(i);
        }

        public void a(z5.g gVar) {
            gVar.j2("CREATE TABLE IF NOT EXISTS `friends` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `contact_id` INTEGER, `id` INTEGER, `type` INTEGER NOT NULL, `uuid` TEXT, `phone_number` TEXT NOT NULL, `raw_phone_number` TEXT, `name` TEXT NOT NULL, `phonetic_name` TEXT, `profile_image_url` TEXT, `full_profile_image_url` TEXT, `original_profile_image_url` TEXT, `status_message` TEXT, `chat_id` INTEGER NOT NULL, `brand_new` INTEGER NOT NULL, `blocked` INTEGER NOT NULL, `favorite` INTEGER NOT NULL, `position` INTEGER NOT NULL, `v` TEXT, `board_v` TEXT, `ext` TEXT, `nick_name` TEXT, `user_type` INTEGER NOT NULL, `story_user_id` INTEGER, `account_id` INTEGER, `linked_services` TEXT, `hidden` INTEGER NOT NULL, `purged` INTEGER NOT NULL, `suspended` INTEGER NOT NULL, `member_type` INTEGER NOT NULL, `involved_chat_ids` TEXT, `contact_name` TEXT, `enc` INTEGER, `created_at` INTEGER, `new_badge_updated_at` INTEGER, `new_badge_seen_at` INTEGER, `status_action_token` INTEGER, `access_permit` TEXT, `suspected_impostor` INTEGER NOT NULL)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `friends_index1` ON `friends` (`id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `friends_index2` ON `friends` (`name`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `friends_index3` ON `friends` (`phone_number`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `friends_index4` ON `friends` (`contact_id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `friends_index5` ON `friends` (`brand_new`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `friends_index6` ON `friends` (`position`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `friends_index7` ON `friends` (`member_type`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `friends_index8` ON `friends` (`account_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `plusfriend_add_info` (`uuid` TEXT NOT NULL, `profile_id` TEXT, `click_id` TEXT, `ad_service_id` TEXT, `time_stamp` INTEGER NOT NULL, `v` TEXT, `track_id` TEXT, PRIMARY KEY(`uuid`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `item` (`id` TEXT NOT NULL, `category` INTEGER NOT NULL, `set_order` INTEGER, `enc` INTEGER, `v` TEXT, PRIMARY KEY(`id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `item_resource` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `item_category` INTEGER NOT NULL, `item_id` TEXT NOT NULL, `enc` INTEGER, `v` TEXT)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `recently_emoticons` (`emoticon_id` INTEGER, `last_used_at` INTEGER, `count_used` INTEGER, `v` TEXT, `item_id` TEXT, `item_category` INTEGER NOT NULL, PRIMARY KEY(`emoticon_id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `favorite_emoticons` (`item_id` TEXT NOT NULL, `emot_idx` INTEGER NOT NULL, `item_resource` TEXT, `v` TEXT, PRIMARY KEY(`item_id`, `emot_idx`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `emoticon_instant_keyword` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `kid` INTEGER NOT NULL, `last_used_at` INTEGER NOT NULL, `use_count` INTEGER NOT NULL, `v` TEXT)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `emoticon_instant_keyword_index1` ON `emoticon_instant_keyword` (`kid`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `url_log` (`chat_id` INTEGER, `chat_room_id` INTEGER, `type` INTEGER, `url` TEXT, `title` TEXT, `description` TEXT, `image_url` TEXT, `created_at` INTEGER, `suspected` INTEGER, `user_id` INTEGER, `scrap_status` INTEGER, PRIMARY KEY(`chat_id`))");
            gVar.j2("CREATE INDEX IF NOT EXISTS `url_log_index1` ON `url_log` (`chat_room_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `open_link` (`id` INTEGER, `user_id` INTEGER NOT NULL, `token` INTEGER, `name` TEXT, `url` TEXT, `image_url` TEXT, `type` INTEGER, `member_limit` INTEGER, `direct_chat_limit` INTEGER, `active` INTEGER, `expired` INTEGER, `created_at` INTEGER, `view_type` INTEGER, `push_alert` INTEGER, `icon_url` TEXT, `v` TEXT, `searchable` INTEGER, `description` TEXT, PRIMARY KEY(`id`))");
            gVar.j2("CREATE INDEX IF NOT EXISTS `open_link_index1` ON `open_link` (`id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `open_profile` (`link_id` INTEGER, `user_id` INTEGER NOT NULL, `profile_type` INTEGER NOT NULL, `link_member_type` INTEGER NOT NULL, `nickname` TEXT, `profile_image_url` TEXT, `f_profile_image_url` TEXT, `o_profile_image_url` TEXT, `token` INTEGER, `profile_link_id` INTEGER, `privilege` INTEGER, `v` TEXT, PRIMARY KEY(`link_id`))");
            gVar.j2("CREATE INDEX IF NOT EXISTS `open_profile_index1` ON `open_profile` (`link_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `music_playlist` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `song_id` TEXT NOT NULL, `song_name` TEXT, `song_url` TEXT, `duration` INTEGER, `album_id` TEXT, `album_name` TEXT, `album_url` TEXT, `album_thumbnail_url` TEXT, `artist_id` TEXT, `artist_name` TEXT, `adult` INTEGER, `song_cache` TEXT, `song_file_length` INTEGER, `song_order` INTEGER NOT NULL, `create_at` INTEGER NOT NULL, `play_count` INTEGER, `menu_id` TEXT, `v` TEXT)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `music_history` (`song_id` TEXT NOT NULL, `song_name` TEXT, `song_url` TEXT, `duration` INTEGER, `album_id` TEXT, `album_name` TEXT, `album_url` TEXT, `album_thumbnail_url` TEXT, `artist_id` TEXT, `artist_name` TEXT, `adult` INTEGER, `song_cache` TEXT, `song_file_length` INTEGER, `song_order` INTEGER NOT NULL, `create_at` INTEGER NOT NULL, `play_count` INTEGER, `menu_id` TEXT, `v` TEXT, `_id` INTEGER, PRIMARY KEY(`song_id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `music_recent_playlist` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `writer` TEXT NOT NULL, `thumbnails` TEXT NOT NULL, `song_count` INTEGER NOT NULL, `song_ids` TEXT NOT NULL, `created_at` INTEGER NOT NULL)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `s2_events` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `date` TEXT, `page_id` TEXT, `action_id` INTEGER, `metadata` TEXT, `time_stamp` INTEGER NOT NULL)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `inapp_browser_url` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `title` TEXT, `url` TEXT NOT NULL, `created_at` INTEGER, `v` TEXT)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `inapp_browser_url_index1` ON `inapp_browser_url` (`created_at`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `emoticon_keyword_dictionary` (`keyword_id` INTEGER NOT NULL, `keyword` TEXT NOT NULL, `matching_texts` TEXT NOT NULL, `hint_icon` TEXT, `related_ids` TEXT NOT NULL, `v` TEXT, PRIMARY KEY(`keyword_id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `file_path` (`token` TEXT NOT NULL, `name` TEXT NOT NULL, `path` TEXT NOT NULL, `v` TEXT, PRIMARY KEY(`token`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `openchat_bot_command` (`id` TEXT NOT NULL, `bot_id` INTEGER NOT NULL, `chat_id` INTEGER NOT NULL, `link_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `description` TEXT, `revision` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            gVar.j2("CREATE INDEX IF NOT EXISTS `openchat_bot_command_index1` ON `openchat_bot_command` (`chat_id`, `bot_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_log_bookmarks` (`bookmark_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `chat_id` INTEGER NOT NULL, `chat_log_id` INTEGER NOT NULL, `chat_message_type` INTEGER NOT NULL, `bookmark_memo` TEXT)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `chat_log_meta` (`chat_id` INTEGER NOT NULL, `log_id` INTEGER NOT NULL, `type` INTEGER NOT NULL, `link_id` INTEGER NOT NULL, `content` TEXT NOT NULL, `extra` TEXT, `revision` INTEGER NOT NULL, `extra_revision` INTEGER NOT NULL, PRIMARY KEY(`chat_id`, `log_id`, `type`))");
            gVar.j2("CREATE INDEX IF NOT EXISTS `chat_log_meta_index2` ON `chat_log_meta` (`chat_id`, `revision`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `call_log` (`call_log_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `chat_room_id` INTEGER NOT NULL, `call_nested_count` INTEGER NOT NULL, `last_call_type` TEXT NOT NULL, `is_my_chat_log` INTEGER NOT NULL, `last_call_time` INTEGER NOT NULL)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `geo_location_log` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `usedAt` INTEGER NOT NULL, `osVersion` TEXT NOT NULL, `purpose` TEXT NOT NULL)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `recent_sent_file` (`messageId` INTEGER NOT NULL, `chat_log__id` INTEGER, `chat_log_id` INTEGER NOT NULL, `chat_log_type` INTEGER, `chat_log_chat_id` INTEGER NOT NULL, `chat_log_user_id` INTEGER, `chat_log_message` TEXT, `chat_log_attachment` TEXT, `chat_log_created_at` INTEGER, `chat_log_deleted_at` INTEGER, `chat_log_client_message_id` INTEGER, `chat_log_prev_id` INTEGER, `chat_log_referer` INTEGER, `chat_log_supplement` TEXT, `chat_log_v` TEXT, PRIMARY KEY(`messageId`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `tch_chat_log_meta` (`chat_log_id` INTEGER NOT NULL DEFAULT 0, `type` TEXT NOT NULL DEFAULT '', `service_id` TEXT NOT NULL DEFAULT '', `message_id` INTEGER NOT NULL DEFAULT 0, `need_refresh` INTEGER NOT NULL DEFAULT 1, `value` TEXT NOT NULL, PRIMARY KEY(`chat_log_id`))");
            gVar.j2("CREATE TABLE IF NOT EXISTS `open_chat_member` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `link_id` INTEGER NOT NULL, `user_id` INTEGER NOT NULL, `type` INTEGER NOT NULL, `profile_type` INTEGER, `link_member_type` INTEGER NOT NULL, `nickname` TEXT, `profile_image_url` TEXT, `full_profile_image_url` TEXT, `original_profile_image_url` TEXT, `involved_chat_id` INTEGER NOT NULL, `profile_link_id` INTEGER, `privilege` INTEGER, `report` INTEGER NOT NULL, `enc` INTEGER NOT NULL)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `open_chat_member_index1` ON `open_chat_member` (`user_id`)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `open_chat_member_index2` ON `open_chat_member` (`user_id`, `link_id`)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `open_chat_member_index3` ON `open_chat_member` (`involved_chat_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `recommended_friends` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `user_id` INTEGER NOT NULL, `nick_name` TEXT, `profile_image_url` TEXT, `full_profile_image_url` TEXT, `original_profile_image_url` TEXT, `type` INTEGER NOT NULL, `phone_number` TEXT, `status_message` TEXT, `uuid` TEXT, `account_id` INTEGER, `user_type` INTEGER NOT NULL, `ext` TEXT, `screen_token` INTEGER NOT NULL, `suspended` INTEGER, `direct_chat_id` INTEGER NOT NULL, `access_permit` TEXT, `verified_creator` INTEGER NOT NULL, `hidden` INTEGER, `suspected_impostor` INTEGER NOT NULL, `enc` INTEGER)");
            gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `recommended_friends_index1` ON `recommended_friends` (`user_id`)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `expiring_media_alarm_logs` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `control_policy_n` INTEGER NOT NULL, `control_policy_d` INTEGER NOT NULL, `control_policy_e` INTEGER NOT NULL, `control_policy_h` INTEGER NOT NULL, `control_policy_m` INTEGER NOT NULL, `created_at` INTEGER NOT NULL, `is_read` INTEGER NOT NULL DEFAULT 0)");
            gVar.j2("CREATE INDEX IF NOT EXISTS `index_expiring_media_alarm_logs_created_at` ON `expiring_media_alarm_logs` (`created_at` DESC)");
            gVar.j2("CREATE TABLE IF NOT EXISTS `expiring_media_alarm_log_chat_log_mapper` (`alarm_log_id` INTEGER NOT NULL, `chat_log_id` INTEGER NOT NULL, `kage_token` TEXT NOT NULL, `type` TEXT NOT NULL, `chat_log_created_at` INTEGER NOT NULL, PRIMARY KEY(`alarm_log_id`, `chat_log_id`, `kage_token`), FOREIGN KEY(`alarm_log_id`) REFERENCES `expiring_media_alarm_logs`(`_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            gVar.j2("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gVar.j2("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4cb17927f38cf159daf3002602e732b2')");
        }

        public void b(z5.g gVar) {
            gVar.j2("DROP TABLE IF EXISTS `friends`");
            gVar.j2("DROP TABLE IF EXISTS `plusfriend_add_info`");
            gVar.j2("DROP TABLE IF EXISTS `item`");
            gVar.j2("DROP TABLE IF EXISTS `item_resource`");
            gVar.j2("DROP TABLE IF EXISTS `recently_emoticons`");
            gVar.j2("DROP TABLE IF EXISTS `favorite_emoticons`");
            gVar.j2("DROP TABLE IF EXISTS `emoticon_instant_keyword`");
            gVar.j2("DROP TABLE IF EXISTS `url_log`");
            gVar.j2("DROP TABLE IF EXISTS `open_link`");
            gVar.j2("DROP TABLE IF EXISTS `open_profile`");
            gVar.j2("DROP TABLE IF EXISTS `music_playlist`");
            gVar.j2("DROP TABLE IF EXISTS `music_history`");
            gVar.j2("DROP TABLE IF EXISTS `music_recent_playlist`");
            gVar.j2("DROP TABLE IF EXISTS `s2_events`");
            gVar.j2("DROP TABLE IF EXISTS `inapp_browser_url`");
            gVar.j2("DROP TABLE IF EXISTS `emoticon_keyword_dictionary`");
            gVar.j2("DROP TABLE IF EXISTS `file_path`");
            gVar.j2("DROP TABLE IF EXISTS `openchat_bot_command`");
            gVar.j2("DROP TABLE IF EXISTS `chat_log_bookmarks`");
            gVar.j2("DROP TABLE IF EXISTS `chat_log_meta`");
            gVar.j2("DROP TABLE IF EXISTS `call_log`");
            gVar.j2("DROP TABLE IF EXISTS `geo_location_log`");
            gVar.j2("DROP TABLE IF EXISTS `recent_sent_file`");
            gVar.j2("DROP TABLE IF EXISTS `tch_chat_log_meta`");
            gVar.j2("DROP TABLE IF EXISTS `open_chat_member`");
            gVar.j2("DROP TABLE IF EXISTS `recommended_friends`");
            gVar.j2("DROP TABLE IF EXISTS `expiring_media_alarm_logs`");
            gVar.j2("DROP TABLE IF EXISTS `expiring_media_alarm_log_chat_log_mapper`");
            List list = ((s) SecondaryDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).b(gVar);
                }
            }
        }

        public void c(z5.g gVar) {
            List list = ((s) SecondaryDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s.b) it.next()).a(gVar);
                }
            }
        }

        public void d(z5.g gVar) {
            ((s) SecondaryDatabase_Impl.this).a = gVar;
            gVar.j2("PRAGMA foreign_keys = ON");
            SecondaryDatabase_Impl.this.B(gVar);
            List list = ((s) SecondaryDatabase_Impl.this).h;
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
            HashMap map = new HashMap(39);
            map.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map.put("contact_id", new f.a("contact_id", "INTEGER", false, 0, (String) null, 1));
            map.put("id", new f.a("id", "INTEGER", false, 0, (String) null, 1));
            map.put("type", new f.a("type", "INTEGER", true, 0, (String) null, 1));
            map.put("uuid", new f.a("uuid", "TEXT", false, 0, (String) null, 1));
            map.put("phone_number", new f.a("phone_number", "TEXT", true, 0, (String) null, 1));
            map.put("raw_phone_number", new f.a("raw_phone_number", "TEXT", false, 0, (String) null, 1));
            map.put("name", new f.a("name", "TEXT", true, 0, (String) null, 1));
            map.put("phonetic_name", new f.a("phonetic_name", "TEXT", false, 0, (String) null, 1));
            map.put("profile_image_url", new f.a("profile_image_url", "TEXT", false, 0, (String) null, 1));
            map.put("full_profile_image_url", new f.a("full_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map.put("original_profile_image_url", new f.a("original_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map.put("status_message", new f.a("status_message", "TEXT", false, 0, (String) null, 1));
            map.put("chat_id", new f.a("chat_id", "INTEGER", true, 0, (String) null, 1));
            map.put("brand_new", new f.a("brand_new", "INTEGER", true, 0, (String) null, 1));
            map.put("blocked", new f.a("blocked", "INTEGER", true, 0, (String) null, 1));
            map.put("favorite", new f.a("favorite", "INTEGER", true, 0, (String) null, 1));
            map.put("position", new f.a("position", "INTEGER", true, 0, (String) null, 1));
            map.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            map.put("board_v", new f.a("board_v", "TEXT", false, 0, (String) null, 1));
            map.put("ext", new f.a("ext", "TEXT", false, 0, (String) null, 1));
            map.put("nick_name", new f.a("nick_name", "TEXT", false, 0, (String) null, 1));
            map.put("user_type", new f.a("user_type", "INTEGER", true, 0, (String) null, 1));
            map.put("story_user_id", new f.a("story_user_id", "INTEGER", false, 0, (String) null, 1));
            map.put("account_id", new f.a("account_id", "INTEGER", false, 0, (String) null, 1));
            map.put("linked_services", new f.a("linked_services", "TEXT", false, 0, (String) null, 1));
            map.put("hidden", new f.a("hidden", "INTEGER", true, 0, (String) null, 1));
            map.put("purged", new f.a("purged", "INTEGER", true, 0, (String) null, 1));
            map.put("suspended", new f.a("suspended", "INTEGER", true, 0, (String) null, 1));
            map.put("member_type", new f.a("member_type", "INTEGER", true, 0, (String) null, 1));
            map.put("involved_chat_ids", new f.a("involved_chat_ids", "TEXT", false, 0, (String) null, 1));
            map.put("contact_name", new f.a("contact_name", "TEXT", false, 0, (String) null, 1));
            map.put("enc", new f.a("enc", "INTEGER", false, 0, (String) null, 1));
            map.put("created_at", new f.a("created_at", "INTEGER", false, 0, (String) null, 1));
            map.put("new_badge_updated_at", new f.a("new_badge_updated_at", "INTEGER", false, 0, (String) null, 1));
            map.put("new_badge_seen_at", new f.a("new_badge_seen_at", "INTEGER", false, 0, (String) null, 1));
            map.put("status_action_token", new f.a("status_action_token", "INTEGER", false, 0, (String) null, 1));
            map.put("access_permit", new f.a("access_permit", "TEXT", false, 0, (String) null, 1));
            map.put("suspected_impostor", new f.a("suspected_impostor", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(8);
            hashSet2.add(new f.e("friends_index1", true, Arrays.asList("id"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("friends_index2", false, Arrays.asList("name"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("friends_index3", false, Arrays.asList("phone_number"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("friends_index4", false, Arrays.asList("contact_id"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("friends_index5", false, Arrays.asList("brand_new"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("friends_index6", false, Arrays.asList("position"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("friends_index7", false, Arrays.asList("member_type"), Arrays.asList("ASC")));
            hashSet2.add(new f.e("friends_index8", false, Arrays.asList("account_id"), Arrays.asList("ASC")));
            f fVar = new f("friends", map, hashSet, hashSet2);
            f fVarA = f.a(gVar, "friends");
            if (!fVar.equals(fVarA)) {
                return new u.c(false, "friends(com.kakao.talk.database.entity.FriendEntity).\n Expected:\n" + fVar + "\n Found:\n" + fVarA);
            }
            HashMap map2 = new HashMap(7);
            map2.put("uuid", new f.a("uuid", "TEXT", true, 1, (String) null, 1));
            map2.put("profile_id", new f.a("profile_id", "TEXT", false, 0, (String) null, 1));
            map2.put("click_id", new f.a("click_id", "TEXT", false, 0, (String) null, 1));
            map2.put("ad_service_id", new f.a("ad_service_id", "TEXT", false, 0, (String) null, 1));
            map2.put("time_stamp", new f.a("time_stamp", "INTEGER", true, 0, (String) null, 1));
            map2.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            map2.put("track_id", new f.a("track_id", "TEXT", false, 0, (String) null, 1));
            f fVar2 = new f("plusfriend_add_info", map2, new HashSet(0), new HashSet(0));
            f fVarA2 = f.a(gVar, "plusfriend_add_info");
            if (!fVar2.equals(fVarA2)) {
                return new u.c(false, "plusfriend_add_info(com.kakao.talk.database.entity.PlusFriendAddInfoEntity).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarA2);
            }
            HashMap map3 = new HashMap(5);
            map3.put("id", new f.a("id", "TEXT", true, 1, (String) null, 1));
            map3.put("category", new f.a("category", "INTEGER", true, 0, (String) null, 1));
            map3.put("set_order", new f.a("set_order", "INTEGER", false, 0, (String) null, 1));
            map3.put("enc", new f.a("enc", "INTEGER", false, 0, (String) null, 1));
            map3.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            f fVar3 = new f("item", map3, new HashSet(0), new HashSet(0));
            f fVarA3 = f.a(gVar, "item");
            if (!fVar3.equals(fVarA3)) {
                return new u.c(false, "item(com.kakao.talk.database.entity.ItemEntity).\n Expected:\n" + fVar3 + "\n Found:\n" + fVarA3);
            }
            HashMap map4 = new HashMap(5);
            map4.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map4.put("item_category", new f.a("item_category", "INTEGER", true, 0, (String) null, 1));
            map4.put("item_id", new f.a("item_id", "TEXT", true, 0, (String) null, 1));
            map4.put("enc", new f.a("enc", "INTEGER", false, 0, (String) null, 1));
            map4.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            f fVar4 = new f("item_resource", map4, new HashSet(0), new HashSet(0));
            f fVarA4 = f.a(gVar, "item_resource");
            if (!fVar4.equals(fVarA4)) {
                return new u.c(false, "item_resource(com.kakao.talk.database.entity.ItemResourceEntity).\n Expected:\n" + fVar4 + "\n Found:\n" + fVarA4);
            }
            HashMap map5 = new HashMap(6);
            map5.put("emoticon_id", new f.a("emoticon_id", "INTEGER", false, 1, (String) null, 1));
            map5.put("last_used_at", new f.a("last_used_at", "INTEGER", false, 0, (String) null, 1));
            map5.put("count_used", new f.a("count_used", "INTEGER", false, 0, (String) null, 1));
            map5.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            map5.put("item_id", new f.a("item_id", "TEXT", false, 0, (String) null, 1));
            map5.put("item_category", new f.a("item_category", "INTEGER", true, 0, (String) null, 1));
            f fVar5 = new f("recently_emoticons", map5, new HashSet(0), new HashSet(0));
            f fVarA5 = f.a(gVar, "recently_emoticons");
            if (!fVar5.equals(fVarA5)) {
                return new u.c(false, "recently_emoticons(com.kakao.talk.database.entity.RecentlyEmoticonEntity).\n Expected:\n" + fVar5 + "\n Found:\n" + fVarA5);
            }
            HashMap map6 = new HashMap(4);
            map6.put("item_id", new f.a("item_id", "TEXT", true, 1, (String) null, 1));
            map6.put("emot_idx", new f.a("emot_idx", "INTEGER", true, 2, (String) null, 1));
            map6.put("item_resource", new f.a("item_resource", "TEXT", false, 0, (String) null, 1));
            map6.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            f fVar6 = new f("favorite_emoticons", map6, new HashSet(0), new HashSet(0));
            f fVarA6 = f.a(gVar, "favorite_emoticons");
            if (!fVar6.equals(fVarA6)) {
                return new u.c(false, "favorite_emoticons(com.kakao.talk.database.entity.FavoriteEmoticonEntity).\n Expected:\n" + fVar6 + "\n Found:\n" + fVarA6);
            }
            HashMap map7 = new HashMap(5);
            map7.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map7.put("kid", new f.a("kid", "INTEGER", true, 0, (String) null, 1));
            map7.put("last_used_at", new f.a("last_used_at", "INTEGER", true, 0, (String) null, 1));
            map7.put("use_count", new f.a("use_count", "INTEGER", true, 0, (String) null, 1));
            map7.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(1);
            hashSet4.add(new f.e("emoticon_instant_keyword_index1", true, Arrays.asList("kid"), Arrays.asList("ASC")));
            f fVar7 = new f("emoticon_instant_keyword", map7, hashSet3, hashSet4);
            f fVarA7 = f.a(gVar, "emoticon_instant_keyword");
            if (!fVar7.equals(fVarA7)) {
                return new u.c(false, "emoticon_instant_keyword(com.kakao.talk.database.entity.EmoticonInstantKeywordEntity).\n Expected:\n" + fVar7 + "\n Found:\n" + fVarA7);
            }
            HashMap map8 = new HashMap(11);
            map8.put("chat_id", new f.a("chat_id", "INTEGER", false, 1, (String) null, 1));
            map8.put("chat_room_id", new f.a("chat_room_id", "INTEGER", false, 0, (String) null, 1));
            map8.put("type", new f.a("type", "INTEGER", false, 0, (String) null, 1));
            map8.put("url", new f.a("url", "TEXT", false, 0, (String) null, 1));
            map8.put("title", new f.a("title", "TEXT", false, 0, (String) null, 1));
            map8.put("description", new f.a("description", "TEXT", false, 0, (String) null, 1));
            map8.put("image_url", new f.a("image_url", "TEXT", false, 0, (String) null, 1));
            map8.put("created_at", new f.a("created_at", "INTEGER", false, 0, (String) null, 1));
            map8.put("suspected", new f.a("suspected", "INTEGER", false, 0, (String) null, 1));
            map8.put("user_id", new f.a("user_id", "INTEGER", false, 0, (String) null, 1));
            map8.put("scrap_status", new f.a("scrap_status", "INTEGER", false, 0, (String) null, 1));
            HashSet hashSet5 = new HashSet(0);
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new f.e("url_log_index1", false, Arrays.asList("chat_room_id"), Arrays.asList("ASC")));
            f fVar8 = new f("url_log", map8, hashSet5, hashSet6);
            f fVarA8 = f.a(gVar, "url_log");
            if (!fVar8.equals(fVarA8)) {
                return new u.c(false, "url_log(com.kakao.talk.database.entity.UrlLogEntity).\n Expected:\n" + fVar8 + "\n Found:\n" + fVarA8);
            }
            HashMap map9 = new HashMap(18);
            map9.put("id", new f.a("id", "INTEGER", false, 1, (String) null, 1));
            map9.put("user_id", new f.a("user_id", "INTEGER", true, 0, (String) null, 1));
            map9.put("token", new f.a("token", "INTEGER", false, 0, (String) null, 1));
            map9.put("name", new f.a("name", "TEXT", false, 0, (String) null, 1));
            map9.put("url", new f.a("url", "TEXT", false, 0, (String) null, 1));
            map9.put("image_url", new f.a("image_url", "TEXT", false, 0, (String) null, 1));
            map9.put("type", new f.a("type", "INTEGER", false, 0, (String) null, 1));
            map9.put("member_limit", new f.a("member_limit", "INTEGER", false, 0, (String) null, 1));
            map9.put("direct_chat_limit", new f.a("direct_chat_limit", "INTEGER", false, 0, (String) null, 1));
            map9.put("active", new f.a("active", "INTEGER", false, 0, (String) null, 1));
            map9.put("expired", new f.a("expired", "INTEGER", false, 0, (String) null, 1));
            map9.put("created_at", new f.a("created_at", "INTEGER", false, 0, (String) null, 1));
            map9.put("view_type", new f.a("view_type", "INTEGER", false, 0, (String) null, 1));
            map9.put("push_alert", new f.a("push_alert", "INTEGER", false, 0, (String) null, 1));
            map9.put("icon_url", new f.a("icon_url", "TEXT", false, 0, (String) null, 1));
            map9.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            map9.put("searchable", new f.a("searchable", "INTEGER", false, 0, (String) null, 1));
            map9.put("description", new f.a("description", "TEXT", false, 0, (String) null, 1));
            HashSet hashSet7 = new HashSet(0);
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new f.e("open_link_index1", false, Arrays.asList("id"), Arrays.asList("ASC")));
            f fVar9 = new f("open_link", map9, hashSet7, hashSet8);
            f fVarA9 = f.a(gVar, "open_link");
            if (!fVar9.equals(fVarA9)) {
                return new u.c(false, "open_link(com.kakao.talk.db.openlink.entity.OpenLinkEntity).\n Expected:\n" + fVar9 + "\n Found:\n" + fVarA9);
            }
            HashMap map10 = new HashMap(12);
            map10.put("link_id", new f.a("link_id", "INTEGER", false, 1, (String) null, 1));
            map10.put("user_id", new f.a("user_id", "INTEGER", true, 0, (String) null, 1));
            map10.put("profile_type", new f.a("profile_type", "INTEGER", true, 0, (String) null, 1));
            map10.put("link_member_type", new f.a("link_member_type", "INTEGER", true, 0, (String) null, 1));
            map10.put("nickname", new f.a("nickname", "TEXT", false, 0, (String) null, 1));
            map10.put("profile_image_url", new f.a("profile_image_url", "TEXT", false, 0, (String) null, 1));
            map10.put("f_profile_image_url", new f.a("f_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map10.put("o_profile_image_url", new f.a("o_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map10.put("token", new f.a("token", "INTEGER", false, 0, (String) null, 1));
            map10.put("profile_link_id", new f.a("profile_link_id", "INTEGER", false, 0, (String) null, 1));
            map10.put("privilege", new f.a("privilege", "INTEGER", false, 0, (String) null, 1));
            map10.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            HashSet hashSet9 = new HashSet(0);
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new f.e("open_profile_index1", false, Arrays.asList("link_id"), Arrays.asList("ASC")));
            f fVar10 = new f("open_profile", map10, hashSet9, hashSet10);
            f fVarA10 = f.a(gVar, "open_profile");
            if (!fVar10.equals(fVarA10)) {
                return new u.c(false, "open_profile(com.kakao.talk.db.openlink.entity.OpenProfileEntity).\n Expected:\n" + fVar10 + "\n Found:\n" + fVarA10);
            }
            HashMap map11 = new HashMap(19);
            map11.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map11.put("song_id", new f.a("song_id", "TEXT", true, 0, (String) null, 1));
            map11.put("song_name", new f.a("song_name", "TEXT", false, 0, (String) null, 1));
            map11.put("song_url", new f.a("song_url", "TEXT", false, 0, (String) null, 1));
            map11.put("duration", new f.a("duration", "INTEGER", false, 0, (String) null, 1));
            map11.put("album_id", new f.a("album_id", "TEXT", false, 0, (String) null, 1));
            map11.put("album_name", new f.a("album_name", "TEXT", false, 0, (String) null, 1));
            map11.put("album_url", new f.a("album_url", "TEXT", false, 0, (String) null, 1));
            map11.put("album_thumbnail_url", new f.a("album_thumbnail_url", "TEXT", false, 0, (String) null, 1));
            map11.put("artist_id", new f.a("artist_id", "TEXT", false, 0, (String) null, 1));
            map11.put("artist_name", new f.a("artist_name", "TEXT", false, 0, (String) null, 1));
            map11.put("adult", new f.a("adult", "INTEGER", false, 0, (String) null, 1));
            map11.put("song_cache", new f.a("song_cache", "TEXT", false, 0, (String) null, 1));
            map11.put("song_file_length", new f.a("song_file_length", "INTEGER", false, 0, (String) null, 1));
            map11.put("song_order", new f.a("song_order", "INTEGER", true, 0, (String) null, 1));
            map11.put("create_at", new f.a("create_at", "INTEGER", true, 0, (String) null, 1));
            map11.put("play_count", new f.a("play_count", "INTEGER", false, 0, (String) null, 1));
            map11.put("menu_id", new f.a("menu_id", "TEXT", false, 0, (String) null, 1));
            map11.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            f fVar11 = new f("music_playlist", map11, new HashSet(0), new HashSet(0));
            f fVarA11 = f.a(gVar, "music_playlist");
            if (!fVar11.equals(fVarA11)) {
                return new u.c(false, "music_playlist(com.kakao.talk.database.entity.PlayListSongEntity).\n Expected:\n" + fVar11 + "\n Found:\n" + fVarA11);
            }
            HashMap map12 = new HashMap(19);
            map12.put("song_id", new f.a("song_id", "TEXT", true, 1, (String) null, 1));
            map12.put("song_name", new f.a("song_name", "TEXT", false, 0, (String) null, 1));
            map12.put("song_url", new f.a("song_url", "TEXT", false, 0, (String) null, 1));
            map12.put("duration", new f.a("duration", "INTEGER", false, 0, (String) null, 1));
            map12.put("album_id", new f.a("album_id", "TEXT", false, 0, (String) null, 1));
            map12.put("album_name", new f.a("album_name", "TEXT", false, 0, (String) null, 1));
            map12.put("album_url", new f.a("album_url", "TEXT", false, 0, (String) null, 1));
            map12.put("album_thumbnail_url", new f.a("album_thumbnail_url", "TEXT", false, 0, (String) null, 1));
            map12.put("artist_id", new f.a("artist_id", "TEXT", false, 0, (String) null, 1));
            map12.put("artist_name", new f.a("artist_name", "TEXT", false, 0, (String) null, 1));
            map12.put("adult", new f.a("adult", "INTEGER", false, 0, (String) null, 1));
            map12.put("song_cache", new f.a("song_cache", "TEXT", false, 0, (String) null, 1));
            map12.put("song_file_length", new f.a("song_file_length", "INTEGER", false, 0, (String) null, 1));
            map12.put("song_order", new f.a("song_order", "INTEGER", true, 0, (String) null, 1));
            map12.put("create_at", new f.a("create_at", "INTEGER", true, 0, (String) null, 1));
            map12.put("play_count", new f.a("play_count", "INTEGER", false, 0, (String) null, 1));
            map12.put("menu_id", new f.a("menu_id", "TEXT", false, 0, (String) null, 1));
            map12.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            map12.put("_id", new f.a("_id", "INTEGER", false, 0, (String) null, 1));
            f fVar12 = new f("music_history", map12, new HashSet(0), new HashSet(0));
            f fVarA12 = f.a(gVar, "music_history");
            if (!fVar12.equals(fVarA12)) {
                return new u.c(false, "music_history(com.kakao.talk.database.entity.MusicHistorySongEntity).\n Expected:\n" + fVar12 + "\n Found:\n" + fVarA12);
            }
            HashMap map13 = new HashMap(7);
            map13.put("_id", new f.a("_id", "INTEGER", true, 1, (String) null, 1));
            map13.put("title", new f.a("title", "TEXT", true, 0, (String) null, 1));
            map13.put("writer", new f.a("writer", "TEXT", true, 0, (String) null, 1));
            map13.put("thumbnails", new f.a("thumbnails", "TEXT", true, 0, (String) null, 1));
            map13.put("song_count", new f.a("song_count", "INTEGER", true, 0, (String) null, 1));
            map13.put("song_ids", new f.a("song_ids", "TEXT", true, 0, (String) null, 1));
            map13.put("created_at", new f.a("created_at", "INTEGER", true, 0, (String) null, 1));
            f fVar13 = new f("music_recent_playlist", map13, new HashSet(0), new HashSet(0));
            f fVarA13 = f.a(gVar, "music_recent_playlist");
            if (!fVar13.equals(fVarA13)) {
                return new u.c(false, "music_recent_playlist(com.kakao.talk.database.entity.MusicRecentPlayListEntity).\n Expected:\n" + fVar13 + "\n Found:\n" + fVarA13);
            }
            HashMap map14 = new HashMap(6);
            map14.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map14.put("date", new f.a("date", "TEXT", false, 0, (String) null, 1));
            map14.put("page_id", new f.a("page_id", "TEXT", false, 0, (String) null, 1));
            map14.put("action_id", new f.a("action_id", "INTEGER", false, 0, (String) null, 1));
            map14.put("metadata", new f.a("metadata", "TEXT", false, 0, (String) null, 1));
            map14.put("time_stamp", new f.a("time_stamp", "INTEGER", true, 0, (String) null, 1));
            f fVar14 = new f("s2_events", map14, new HashSet(0), new HashSet(0));
            f fVarA14 = f.a(gVar, "s2_events");
            if (!fVar14.equals(fVarA14)) {
                return new u.c(false, "s2_events(com.kakao.talk.core.tracker.data.local.S2EventEntity).\n Expected:\n" + fVar14 + "\n Found:\n" + fVarA14);
            }
            HashMap map15 = new HashMap(5);
            map15.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map15.put("title", new f.a("title", "TEXT", false, 0, (String) null, 1));
            map15.put("url", new f.a("url", "TEXT", true, 0, (String) null, 1));
            map15.put("created_at", new f.a("created_at", "INTEGER", false, 0, (String) null, 1));
            map15.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            HashSet hashSet11 = new HashSet(0);
            HashSet hashSet12 = new HashSet(1);
            hashSet12.add(new f.e("inapp_browser_url_index1", false, Arrays.asList("created_at"), Arrays.asList("ASC")));
            f fVar15 = new f("inapp_browser_url", map15, hashSet11, hashSet12);
            f fVarA15 = f.a(gVar, "inapp_browser_url");
            if (!fVar15.equals(fVarA15)) {
                return new u.c(false, "inapp_browser_url(com.kakao.talk.database.entity.InAppBrowserUrlEntry).\n Expected:\n" + fVar15 + "\n Found:\n" + fVarA15);
            }
            HashMap map16 = new HashMap(6);
            map16.put("keyword_id", new f.a("keyword_id", "INTEGER", true, 1, (String) null, 1));
            map16.put("keyword", new f.a("keyword", "TEXT", true, 0, (String) null, 1));
            map16.put("matching_texts", new f.a("matching_texts", "TEXT", true, 0, (String) null, 1));
            map16.put("hint_icon", new f.a("hint_icon", "TEXT", false, 0, (String) null, 1));
            map16.put("related_ids", new f.a("related_ids", "TEXT", true, 0, (String) null, 1));
            map16.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            f fVar16 = new f("emoticon_keyword_dictionary", map16, new HashSet(0), new HashSet(0));
            f fVarA16 = f.a(gVar, "emoticon_keyword_dictionary");
            if (!fVar16.equals(fVarA16)) {
                return new u.c(false, "emoticon_keyword_dictionary(com.kakao.talk.database.entity.EmoticonKeywordDictionaryEntity).\n Expected:\n" + fVar16 + "\n Found:\n" + fVarA16);
            }
            HashMap map17 = new HashMap(4);
            map17.put("token", new f.a("token", "TEXT", true, 1, (String) null, 1));
            map17.put("name", new f.a("name", "TEXT", true, 0, (String) null, 1));
            map17.put("path", new f.a("path", "TEXT", true, 0, (String) null, 1));
            map17.put("v", new f.a("v", "TEXT", false, 0, (String) null, 1));
            f fVar17 = new f("file_path", map17, new HashSet(0), new HashSet(0));
            f fVarA17 = f.a(gVar, "file_path");
            if (!fVar17.equals(fVarA17)) {
                return new u.c(false, "file_path(com.kakao.talk.database.entity.FilePathEntity).\n Expected:\n" + fVar17 + "\n Found:\n" + fVarA17);
            }
            HashMap map18 = new HashMap(8);
            map18.put("id", new f.a("id", "TEXT", true, 1, (String) null, 1));
            map18.put("bot_id", new f.a("bot_id", "INTEGER", true, 0, (String) null, 1));
            map18.put("chat_id", new f.a("chat_id", "INTEGER", true, 0, (String) null, 1));
            map18.put("link_id", new f.a("link_id", "INTEGER", true, 0, (String) null, 1));
            map18.put("name", new f.a("name", "TEXT", true, 0, (String) null, 1));
            map18.put("description", new f.a("description", "TEXT", false, 0, (String) null, 1));
            map18.put("revision", new f.a("revision", "INTEGER", true, 0, (String) null, 1));
            map18.put("updated_at", new f.a("updated_at", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet13 = new HashSet(0);
            HashSet hashSet14 = new HashSet(1);
            hashSet14.add(new f.e("openchat_bot_command_index1", false, Arrays.asList("chat_id", "bot_id"), Arrays.asList("ASC", "ASC")));
            f fVar18 = new f("openchat_bot_command", map18, hashSet13, hashSet14);
            f fVarA18 = f.a(gVar, "openchat_bot_command");
            if (!fVar18.equals(fVarA18)) {
                return new u.c(false, "openchat_bot_command(com.kakao.talk.database.entity.OpenChatBotCommandEntity).\n Expected:\n" + fVar18 + "\n Found:\n" + fVarA18);
            }
            HashMap map19 = new HashMap(5);
            map19.put("bookmark_id", new f.a("bookmark_id", "INTEGER", true, 1, (String) null, 1));
            map19.put("chat_id", new f.a("chat_id", "INTEGER", true, 0, (String) null, 1));
            map19.put("chat_log_id", new f.a("chat_log_id", "INTEGER", true, 0, (String) null, 1));
            map19.put("chat_message_type", new f.a("chat_message_type", "INTEGER", true, 0, (String) null, 1));
            map19.put("bookmark_memo", new f.a("bookmark_memo", "TEXT", false, 0, (String) null, 1));
            f fVar19 = new f("chat_log_bookmarks", map19, new HashSet(0), new HashSet(0));
            f fVarA19 = f.a(gVar, "chat_log_bookmarks");
            if (!fVar19.equals(fVarA19)) {
                return new u.c(false, "chat_log_bookmarks(com.kakao.talk.database.entity.ChatLogBookmarkEntity).\n Expected:\n" + fVar19 + "\n Found:\n" + fVarA19);
            }
            HashMap map20 = new HashMap(8);
            map20.put("chat_id", new f.a("chat_id", "INTEGER", true, 1, (String) null, 1));
            map20.put("log_id", new f.a("log_id", "INTEGER", true, 2, (String) null, 1));
            map20.put("type", new f.a("type", "INTEGER", true, 3, (String) null, 1));
            map20.put("link_id", new f.a("link_id", "INTEGER", true, 0, (String) null, 1));
            map20.put("content", new f.a("content", "TEXT", true, 0, (String) null, 1));
            map20.put("extra", new f.a("extra", "TEXT", false, 0, (String) null, 1));
            map20.put("revision", new f.a("revision", "INTEGER", true, 0, (String) null, 1));
            map20.put("extra_revision", new f.a("extra_revision", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet15 = new HashSet(0);
            HashSet hashSet16 = new HashSet(1);
            hashSet16.add(new f.e("chat_log_meta_index2", false, Arrays.asList("chat_id", "revision"), Arrays.asList("ASC", "ASC")));
            f fVar20 = new f("chat_log_meta", map20, hashSet15, hashSet16);
            f fVarA20 = f.a(gVar, "chat_log_meta");
            if (!fVar20.equals(fVarA20)) {
                return new u.c(false, "chat_log_meta(com.kakao.talk.database.entity.ChatLogMetaEntity).\n Expected:\n" + fVar20 + "\n Found:\n" + fVarA20);
            }
            HashMap map21 = new HashMap(6);
            map21.put("call_log_id", new f.a("call_log_id", "INTEGER", true, 1, (String) null, 1));
            map21.put("chat_room_id", new f.a("chat_room_id", "INTEGER", true, 0, (String) null, 1));
            map21.put("call_nested_count", new f.a("call_nested_count", "INTEGER", true, 0, (String) null, 1));
            map21.put("last_call_type", new f.a("last_call_type", "TEXT", true, 0, (String) null, 1));
            map21.put("is_my_chat_log", new f.a("is_my_chat_log", "INTEGER", true, 0, (String) null, 1));
            map21.put("last_call_time", new f.a("last_call_time", "INTEGER", true, 0, (String) null, 1));
            f fVar21 = new f("call_log", map21, new HashSet(0), new HashSet(0));
            f fVarA21 = f.a(gVar, "call_log");
            if (!fVar21.equals(fVarA21)) {
                return new u.c(false, "call_log(com.kakao.talk.database.entity.CallLogEntity).\n Expected:\n" + fVar21 + "\n Found:\n" + fVarA21);
            }
            HashMap map22 = new HashMap(4);
            map22.put("_id", new f.a("_id", "INTEGER", true, 1, (String) null, 1));
            map22.put("usedAt", new f.a("usedAt", "INTEGER", true, 0, (String) null, 1));
            map22.put("osVersion", new f.a("osVersion", "TEXT", true, 0, (String) null, 1));
            map22.put("purpose", new f.a("purpose", "TEXT", true, 0, (String) null, 1));
            f fVar22 = new f("geo_location_log", map22, new HashSet(0), new HashSet(0));
            f fVarA22 = f.a(gVar, "geo_location_log");
            if (!fVar22.equals(fVarA22)) {
                return new u.c(false, "geo_location_log(com.kakao.talk.database.entity.GeoLocationLogEntity).\n Expected:\n" + fVar22 + "\n Found:\n" + fVarA22);
            }
            HashMap map23 = new HashMap(15);
            map23.put("messageId", new f.a("messageId", "INTEGER", true, 1, (String) null, 1));
            map23.put("chat_log__id", new f.a("chat_log__id", "INTEGER", false, 0, (String) null, 1));
            map23.put("chat_log_id", new f.a("chat_log_id", "INTEGER", true, 0, (String) null, 1));
            map23.put("chat_log_type", new f.a("chat_log_type", "INTEGER", false, 0, (String) null, 1));
            map23.put("chat_log_chat_id", new f.a("chat_log_chat_id", "INTEGER", true, 0, (String) null, 1));
            map23.put("chat_log_user_id", new f.a("chat_log_user_id", "INTEGER", false, 0, (String) null, 1));
            map23.put("chat_log_message", new f.a("chat_log_message", "TEXT", false, 0, (String) null, 1));
            map23.put("chat_log_attachment", new f.a("chat_log_attachment", "TEXT", false, 0, (String) null, 1));
            map23.put("chat_log_created_at", new f.a("chat_log_created_at", "INTEGER", false, 0, (String) null, 1));
            map23.put("chat_log_deleted_at", new f.a("chat_log_deleted_at", "INTEGER", false, 0, (String) null, 1));
            map23.put("chat_log_client_message_id", new f.a("chat_log_client_message_id", "INTEGER", false, 0, (String) null, 1));
            map23.put("chat_log_prev_id", new f.a("chat_log_prev_id", "INTEGER", false, 0, (String) null, 1));
            map23.put("chat_log_referer", new f.a("chat_log_referer", "INTEGER", false, 0, (String) null, 1));
            map23.put("chat_log_supplement", new f.a("chat_log_supplement", "TEXT", false, 0, (String) null, 1));
            map23.put("chat_log_v", new f.a("chat_log_v", "TEXT", false, 0, (String) null, 1));
            f fVar23 = new f("recent_sent_file", map23, new HashSet(0), new HashSet(0));
            f fVarA23 = f.a(gVar, "recent_sent_file");
            if (!fVar23.equals(fVarA23)) {
                return new u.c(false, "recent_sent_file(com.kakao.talk.database.entity.RecentSentFileEntity).\n Expected:\n" + fVar23 + "\n Found:\n" + fVarA23);
            }
            HashMap map24 = new HashMap(6);
            map24.put("chat_log_id", new f.a("chat_log_id", "INTEGER", true, 1, "0", 1));
            map24.put("type", new f.a("type", "TEXT", true, 0, "''", 1));
            map24.put("service_id", new f.a("service_id", "TEXT", true, 0, "''", 1));
            map24.put("message_id", new f.a("message_id", "INTEGER", true, 0, "0", 1));
            map24.put("need_refresh", new f.a("need_refresh", "INTEGER", true, 0, "1", 1));
            map24.put("value", new f.a("value", "TEXT", true, 0, (String) null, 1));
            f fVar24 = new f("tch_chat_log_meta", map24, new HashSet(0), new HashSet(0));
            f fVarA24 = f.a(gVar, "tch_chat_log_meta");
            if (!fVar24.equals(fVarA24)) {
                return new u.c(false, "tch_chat_log_meta(com.kakao.talk.database.entity.TchChatLogMetaEntity).\n Expected:\n" + fVar24 + "\n Found:\n" + fVarA24);
            }
            HashMap map25 = new HashMap(15);
            map25.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map25.put("link_id", new f.a("link_id", "INTEGER", true, 0, (String) null, 1));
            map25.put("user_id", new f.a("user_id", "INTEGER", true, 0, (String) null, 1));
            map25.put("type", new f.a("type", "INTEGER", true, 0, (String) null, 1));
            map25.put("profile_type", new f.a("profile_type", "INTEGER", false, 0, (String) null, 1));
            map25.put("link_member_type", new f.a("link_member_type", "INTEGER", true, 0, (String) null, 1));
            map25.put("nickname", new f.a("nickname", "TEXT", false, 0, (String) null, 1));
            map25.put("profile_image_url", new f.a("profile_image_url", "TEXT", false, 0, (String) null, 1));
            map25.put("full_profile_image_url", new f.a("full_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map25.put("original_profile_image_url", new f.a("original_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map25.put("involved_chat_id", new f.a("involved_chat_id", "INTEGER", true, 0, (String) null, 1));
            map25.put("profile_link_id", new f.a("profile_link_id", "INTEGER", false, 0, (String) null, 1));
            map25.put("privilege", new f.a("privilege", "INTEGER", false, 0, (String) null, 1));
            map25.put("report", new f.a("report", "INTEGER", true, 0, (String) null, 1));
            map25.put("enc", new f.a("enc", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet17 = new HashSet(0);
            HashSet hashSet18 = new HashSet(3);
            hashSet18.add(new f.e("open_chat_member_index1", false, Arrays.asList("user_id"), Arrays.asList("ASC")));
            hashSet18.add(new f.e("open_chat_member_index2", true, Arrays.asList("user_id", "link_id"), Arrays.asList("ASC", "ASC")));
            hashSet18.add(new f.e("open_chat_member_index3", false, Arrays.asList("involved_chat_id"), Arrays.asList("ASC")));
            f fVar25 = new f("open_chat_member", map25, hashSet17, hashSet18);
            f fVarA25 = f.a(gVar, "open_chat_member");
            if (!fVar25.equals(fVarA25)) {
                return new u.c(false, "open_chat_member(com.kakao.talk.database.entity.OpenChatMemberEntity).\n Expected:\n" + fVar25 + "\n Found:\n" + fVarA25);
            }
            HashMap map26 = new HashMap(21);
            map26.put("_id", new f.a("_id", "INTEGER", false, 1, (String) null, 1));
            map26.put("user_id", new f.a("user_id", "INTEGER", true, 0, (String) null, 1));
            map26.put("nick_name", new f.a("nick_name", "TEXT", false, 0, (String) null, 1));
            map26.put("profile_image_url", new f.a("profile_image_url", "TEXT", false, 0, (String) null, 1));
            map26.put("full_profile_image_url", new f.a("full_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map26.put("original_profile_image_url", new f.a("original_profile_image_url", "TEXT", false, 0, (String) null, 1));
            map26.put("type", new f.a("type", "INTEGER", true, 0, (String) null, 1));
            map26.put("phone_number", new f.a("phone_number", "TEXT", false, 0, (String) null, 1));
            map26.put("status_message", new f.a("status_message", "TEXT", false, 0, (String) null, 1));
            map26.put("uuid", new f.a("uuid", "TEXT", false, 0, (String) null, 1));
            map26.put("account_id", new f.a("account_id", "INTEGER", false, 0, (String) null, 1));
            map26.put("user_type", new f.a("user_type", "INTEGER", true, 0, (String) null, 1));
            map26.put("ext", new f.a("ext", "TEXT", false, 0, (String) null, 1));
            map26.put("screen_token", new f.a("screen_token", "INTEGER", true, 0, (String) null, 1));
            map26.put("suspended", new f.a("suspended", "INTEGER", false, 0, (String) null, 1));
            map26.put("direct_chat_id", new f.a("direct_chat_id", "INTEGER", true, 0, (String) null, 1));
            map26.put("access_permit", new f.a("access_permit", "TEXT", false, 0, (String) null, 1));
            map26.put("verified_creator", new f.a("verified_creator", "INTEGER", true, 0, (String) null, 1));
            map26.put("hidden", new f.a("hidden", "INTEGER", false, 0, (String) null, 1));
            map26.put("suspected_impostor", new f.a("suspected_impostor", "INTEGER", true, 0, (String) null, 1));
            map26.put("enc", new f.a("enc", "INTEGER", false, 0, (String) null, 1));
            HashSet hashSet19 = new HashSet(0);
            HashSet hashSet20 = new HashSet(1);
            hashSet20.add(new f.e("recommended_friends_index1", true, Arrays.asList("user_id"), Arrays.asList("ASC")));
            f fVar26 = new f("recommended_friends", map26, hashSet19, hashSet20);
            f fVarA26 = f.a(gVar, "recommended_friends");
            if (!fVar26.equals(fVarA26)) {
                return new u.c(false, "recommended_friends(com.kakao.talk.database.entity.RecommendedUserEntity).\n Expected:\n" + fVar26 + "\n Found:\n" + fVarA26);
            }
            HashMap map27 = new HashMap(8);
            map27.put("_id", new f.a("_id", "INTEGER", true, 1, (String) null, 1));
            map27.put("control_policy_n", new f.a("control_policy_n", "INTEGER", true, 0, (String) null, 1));
            map27.put("control_policy_d", new f.a("control_policy_d", "INTEGER", true, 0, (String) null, 1));
            map27.put("control_policy_e", new f.a("control_policy_e", "INTEGER", true, 0, (String) null, 1));
            map27.put("control_policy_h", new f.a("control_policy_h", "INTEGER", true, 0, (String) null, 1));
            map27.put("control_policy_m", new f.a("control_policy_m", "INTEGER", true, 0, (String) null, 1));
            map27.put("created_at", new f.a("created_at", "INTEGER", true, 0, (String) null, 1));
            map27.put("is_read", new f.a("is_read", "INTEGER", true, 0, "0", 1));
            HashSet hashSet21 = new HashSet(0);
            HashSet hashSet22 = new HashSet(1);
            hashSet22.add(new f.e("index_expiring_media_alarm_logs_created_at", false, Arrays.asList("created_at"), Arrays.asList("DESC")));
            f fVar27 = new f("expiring_media_alarm_logs", map27, hashSet21, hashSet22);
            f fVarA27 = f.a(gVar, "expiring_media_alarm_logs");
            if (!fVar27.equals(fVarA27)) {
                return new u.c(false, "expiring_media_alarm_logs(com.kakao.talk.database.entity.ExpiringMediaAlarmLogEntity).\n Expected:\n" + fVar27 + "\n Found:\n" + fVarA27);
            }
            HashMap map28 = new HashMap(5);
            map28.put("alarm_log_id", new f.a("alarm_log_id", "INTEGER", true, 1, (String) null, 1));
            map28.put("chat_log_id", new f.a("chat_log_id", "INTEGER", true, 2, (String) null, 1));
            map28.put("kage_token", new f.a("kage_token", "TEXT", true, 3, (String) null, 1));
            map28.put("type", new f.a("type", "TEXT", true, 0, (String) null, 1));
            map28.put("chat_log_created_at", new f.a("chat_log_created_at", "INTEGER", true, 0, (String) null, 1));
            HashSet hashSet23 = new HashSet(1);
            hashSet23.add(new f.c("expiring_media_alarm_logs", "CASCADE", "NO ACTION", Arrays.asList("alarm_log_id"), Arrays.asList("_id")));
            f fVar28 = new f("expiring_media_alarm_log_chat_log_mapper", map28, hashSet23, new HashSet(0));
            f fVarA28 = f.a(gVar, "expiring_media_alarm_log_chat_log_mapper");
            if (fVar28.equals(fVarA28)) {
                return new u.c(true, (String) null);
            }
            return new u.c(false, "expiring_media_alarm_log_chat_log_mapper(com.kakao.talk.database.entity.ExpiringMediaAlarmLogChatLogMapperEntity).\n Expected:\n" + fVar28 + "\n Found:\n" + fVarA28);
        }

        public void e(z5.g gVar) {
        }
    }
}
