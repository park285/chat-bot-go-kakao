package Hr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CryptoUserMigrations.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000=\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\n*\u0007\b\f\u0010\u0014\u0018\u001c \bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010(\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"LHr/a;", "", "<init>", "()V", "", "Lt5/b;", "a", "()[Lt5/b;", "Hr/a$a", "b", "LHr/a$a;", "MIGRATION_1_2", "Hr/a$b", "c", "LHr/a$b;", "MIGRATION_2_3", "Hr/a$c", "d", "LHr/a$c;", "MIGRATION_3_4", "Hr/a$d", "e", "LHr/a$d;", "MIGRATION_4_5", "Hr/a$e", "f", "LHr/a$e;", "MIGRATION_5_6", "Hr/a$f", "g", "LHr/a$f;", "MIGRATION_6_7", "Hr/a$g", "h", "LHr/a$g;", "MIGRATION_7_8", "i", "Lt5/b;", "getMIGRATION_8_9", "()Lt5/b;", "MIGRATION_8_9", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final C0042a MIGRATION_1_2 = new C0042a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final b MIGRATION_2_3 = new b();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final c MIGRATION_3_4 = new c();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final d MIGRATION_4_5 = new d();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final e MIGRATION_5_6 = new e();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final f MIGRATION_6_7 = new f();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final g MIGRATION_7_8 = new g();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final t5.b MIGRATION_8_9 = new h();
    public static final int j = 8;

    /* JADX INFO: renamed from: Hr.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CryptoUserMigrations.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Hr/a$a", "Lt5/b;", "Lz5/g;", "db", "", "a", "(Lz5/g;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0042a extends t5.b {
        public C0042a() {
            super(1, 2);
        }

        public void a(z5.g db) {
            Intrinsics.j(db, "db");
            db.j2("ALTER TABLE user_profile ADD profile_id TEXT");
        }
    }

    /* JADX INFO: compiled from: CryptoUserMigrations.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Hr/a$b", "Lt5/b;", "Lz5/g;", "db", "", "a", "(Lz5/g;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends t5.b {
        public b() {
            super(2, 3);
        }

        public void a(z5.g db) {
            Intrinsics.j(db, "db");
            db.j2("CREATE TABLE IF NOT EXISTS blocked_users (\n                user_id INTEGER PRIMARY KEY NOT NULL,\n                nickname TEXT,\n                profile_image_url TEXT,\n                block_type INTEGER NOT NULL DEFAULT 0,\n                user_type INTEGER NOT NULL DEFAULT 0,\n                suspected_impostor INTEGER)");
        }
    }

    /* JADX INFO: compiled from: CryptoUserMigrations.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Hr/a$c", "Lt5/b;", "Lz5/g;", "db", "", "a", "(Lz5/g;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends t5.b {
        public c() {
            super(3, 4);
        }

        public void a(z5.g db) {
            Intrinsics.j(db, "db");
            db.j2("CREATE TABLE IF NOT EXISTS user_contact (\n                phone_number TEXT PRIMARY KEY NOT NULL,\n                raw_phone_number TEXT NOT NULL,\n                name TEXT,                phonetic_name TEXT)");
        }
    }

    /* JADX INFO: compiled from: CryptoUserMigrations.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Hr/a$d", "Lt5/b;", "Lz5/g;", "db", "", "a", "(Lz5/g;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends t5.b {
        public d() {
            super(4, 5);
        }

        public void a(z5.g db) {
            Intrinsics.j(db, "db");
            db.j2("CREATE TABLE IF NOT EXISTS user_profile_backup (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    id INTEGER NOT NULL,\n    profile_id TEXT,\n    profile_action TEXT\n)");
            db.j2("INSERT INTO user_profile_backup (id, profile_id, profile_action) \nSELECT id, profile_id, profile_action FROM user_profile");
            db.j2("DROP TABLE user_profile");
            db.j2("ALTER TABLE user_profile_backup RENAME to user_profile");
            db.j2("CREATE INDEX IF NOT EXISTS index_user_profile_id ON user_profile(id ASC)");
        }
    }

    /* JADX INFO: compiled from: CryptoUserMigrations.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Hr/a$e", "Lt5/b;", "Lz5/g;", "db", "", "a", "(Lz5/g;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends t5.b {
        public e() {
            super(5, 6);
        }

        public void a(z5.g db) {
            Intrinsics.j(db, "db");
            db.j2("ALTER TABLE user ADD verified_creator INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: CryptoUserMigrations.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Hr/a$f", "Lt5/b;", "Lz5/g;", "db", "", "a", "(Lz5/g;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends t5.b {
        public f() {
            super(6, 7);
        }

        public void a(z5.g db) {
            Intrinsics.j(db, "db");
            db.j2("CREATE TABLE IF NOT EXISTS user_profile_new (\n    id INTEGER NOT NULL PRIMARY KEY,\n    profile_id TEXT,\n    profile_action TEXT\n)");
            db.j2("INSERT INTO user_profile_new (id, profile_id, profile_action)\nSELECT up.id, up.profile_id, up.profile_action\nFROM user_profile AS up\nJOIN (\n    SELECT id, MAX(_id) AS max_id\n    FROM user_profile\n    GROUP BY id\n) AS d\nON up._id = d.max_id");
            db.j2("DROP TABLE user_profile");
            db.j2("ALTER TABLE user_profile_new RENAME TO user_profile");
        }
    }

    /* JADX INFO: compiled from: CryptoUserMigrations.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Hr/a$g", "Lt5/b;", "Lz5/g;", "db", "", "a", "(Lz5/g;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends t5.b {
        public g() {
            super(7, 8);
        }

        public void a(z5.g db) {
            Intrinsics.j(db, "db");
            db.j2("ALTER TABLE user_profile ADD COLUMN birthday_bottom_sheet_last_seen INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: CryptoUserMigrations.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Hr/a$h", "Lt5/b;", "Lz5/g;", "db", "", "a", "(Lz5/g;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h extends t5.b {
        public h() {
            super(8, 9);
        }

        public void a(z5.g db) {
            Intrinsics.j(db, "db");
            db.j2("CREATE TABLE If NOT EXISTS feed_hidden_users (\n    user_id INTEGER PRIMARY KEY NOT NULL\n)");
        }
    }

    public final t5.b[] a() {
        return new t5.b[]{MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6, MIGRATION_6_7, MIGRATION_7_8, MIGRATION_8_9};
    }
}
