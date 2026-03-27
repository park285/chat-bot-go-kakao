package ry0;

import android.database.Cursor;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.A;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C2706m0;
import t5.b;
import z5.Column;
import z5.g;

/* JADX INFO: renamed from: Yr.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MasterMigrations.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0003\bÙ\u0001\n\u0002\u0010\u0011\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u0014\u0010\u001f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010R\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0006R\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0006R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0010R\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0010R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0006R\u0014\u0010+\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0010R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0010R\u0014\u0010/\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0010R\u0014\u00101\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0006R\u0014\u00103\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0006R\u0014\u00105\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0010R\u0014\u00107\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0010R\u0014\u00109\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0010R\u0014\u0010;\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0010R\u0014\u0010=\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0006R\u0014\u0010?\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0006R\u0014\u0010A\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010\u0006R\u0014\u0010C\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0006R\u0014\u0010E\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0010R\u0014\u0010G\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010\u0006R\u0014\u0010I\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010\u0010R\u0014\u0010K\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010\u0006R\u0014\u0010M\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0006R\u0014\u0010O\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0006R\u0014\u0010Q\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010\u0006R\u0014\u0010S\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0006R\u0014\u0010U\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010\u0006R\u0014\u0010W\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010\u0006R\u0014\u0010Y\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010\u0006R\u0014\u0010[\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010\u0006R\u0014\u0010]\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010\u0006R\u0014\u0010_\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010\u0010R\u0014\u0010a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010\u0006R\u0014\u0010c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010\u0006R\u0014\u0010e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0006R\u0014\u0010g\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010\u0006R\u0014\u0010i\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010\u0006R\u0014\u0010k\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010\u0006R\u0014\u0010m\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010\u0006R\u0014\u0010o\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010\u0006R\u0014\u0010q\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010\u0010R\u0014\u0010s\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010\u0006R\u0014\u0010u\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010\u0010R\u0014\u0010w\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010\u0006R\u0014\u0010y\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010\u0010R\u0014\u0010{\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010\u0006R\u0014\u0010}\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010\u0006R\u0014\u0010\u007f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u0006R\u0016\u0010\u0081\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0006R\u0016\u0010\u0083\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u0006R\u0016\u0010\u0085\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\u0010R\u0016\u0010\u0087\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u0006R\u0016\u0010\u0089\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\u0010R\u0016\u0010\u008b\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010\u0006R\u0016\u0010\u008d\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\u0006R\u0016\u0010\u008f\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\u0010R\u0016\u0010\u0091\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010\u0006R\u0016\u0010\u0093\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\u0010R\u0016\u0010\u0095\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010\u0010R\u0016\u0010\u0097\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010\u0010R\u0016\u0010\u0099\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010\u0006R\u0016\u0010\u009b\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010\u0006R\u0016\u0010\u009d\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010\u0006R\u0016\u0010\u009f\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010\u0010R\u0016\u0010¡\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010\u0006R\u0016\u0010£\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¢\u0001\u0010\u0006R\u0016\u0010¥\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¤\u0001\u0010\u0006R\u0016\u0010§\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010\u0010R\u0016\u0010©\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¨\u0001\u0010\u0010R\u0016\u0010«\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bª\u0001\u0010\u0010R\u0016\u0010\u00ad\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¬\u0001\u0010\u0006R\u0016\u0010¯\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b®\u0001\u0010\u0010R\u0016\u0010±\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b°\u0001\u0010\u0006R\u0016\u0010³\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b²\u0001\u0010\u0006R\u0016\u0010µ\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b´\u0001\u0010\u0010R\u0016\u0010·\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¶\u0001\u0010\u0010R\u0016\u0010¹\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¸\u0001\u0010\u0010R\u0016\u0010»\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bº\u0001\u0010\u0006R\u0016\u0010½\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¼\u0001\u0010\u0010R\u0016\u0010¿\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¾\u0001\u0010\u0010R\u0016\u0010Á\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÀ\u0001\u0010\u0010R\u0016\u0010Ã\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÂ\u0001\u0010\u0010R\u0016\u0010Å\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÄ\u0001\u0010\u0010R\u0016\u0010Ç\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÆ\u0001\u0010\u0010R\u0016\u0010É\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÈ\u0001\u0010\u0010R\u0016\u0010Ë\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÊ\u0001\u0010\u0010R\u0016\u0010Í\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÌ\u0001\u0010\u0010R\u0016\u0010Ï\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÎ\u0001\u0010\u0010R\u0016\u0010Ñ\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÐ\u0001\u0010\u0010R\u0016\u0010Ó\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÒ\u0001\u0010\u0010R\u0016\u0010Õ\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÔ\u0001\u0010\u0010R\u0016\u0010×\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÖ\u0001\u0010\u0010R\u0016\u0010Ù\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bØ\u0001\u0010\u0010R\u0016\u0010Û\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÚ\u0001\u0010\u0010R\u0016\u0010Ý\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÜ\u0001\u0010\u0010R\u0016\u0010ß\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÞ\u0001\u0010\u0010R\u0016\u0010á\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bà\u0001\u0010\u0010R\u0016\u0010ã\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bâ\u0001\u0010\u0010R\u0016\u0010å\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bä\u0001\u0010\u0010R\u0016\u0010ç\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bæ\u0001\u0010\u0010R#\u0010í\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0è\u00018\u0006¢\u0006\u0010\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001¨\u0006î\u0001"}, d2 = {"LYr/a1;", "", "<init>", "()V", "LYr/B;", "b", "LYr/B;", "MIGRATION_1_2", "c", "MIGRATION_2_3", "d", "MIGRATION_3_4", "e", "MIGRATION_4_5", "Lt5/b;", "f", "Lt5/b;", "MIGRATION_5_6", "g", "MIGRATION_6_7", "h", "MIGRATION_7_8", "i", "MIGRATION_8_9", "j", "MIGRATION_9_10", "k", "MIGRATION_10_11", "l", "MIGRATION_11_12", "m", "MIGRATION_12_13", "n", "MIGRATION_13_14", "o", "MIGRATION_14_15", "p", "MIGRATION_15_16", "q", "MIGRATION_16_17", "r", "MIGRATION_17_18", "s", "MIGRATION_18_19", "t", "MIGRATION_19_20", "u", "MIGRATION_20_21", "v", "MIGRATION_21_22", "w", "MIGRATION_22_23", "x", "MIGRATION_23_24", "y", "MIGRATION_24_25", "z", "MIGRATION_25_26", "A", "MIGRATION_26_27", "B", "MIGRATION_27_28", "C", "MIGRATION_28_29", "D", "MIGRATION_29_30", "E", "MIGRATION_30_31", "F", "MIGRATION_31_32", "G", "MIGRATION_32_33", "H", "MIGRATION_33_34", "I", "MIGRATION_34_35", "J", "MIGRATION_35_36", "K", "MIGRATION_36_37", "L", "MIGRATION_37_38", "M", "MIGRATION_38_39", "N", "MIGRATION_39_40", "O", "MIGRATION_40_41", "P", "MIGRATION_41_42", "Q", "MIGRATION_42_43", "R", "MIGRATION_43_44", "S", "MIGRATION_44_45", "T", "MIGRATION_45_46", "U", "MIGRATION_46_47", "V", "MIGRATION_47_48", "W", "MIGRATION_48_49", "X", "MIGRATION_49_50", "Y", "MIGRATION_50_51", "Z", "MIGRATION_51_52", "a0", "MIGRATION_52_53", "b0", "MIGRATION_53_54", "c0", "MIGRATION_54_55", "d0", "MIGRATION_55_56", "e0", "MIGRATION_56_57", "f0", "MIGRATION_57_58", "g0", "MIGRATION_58_59", "h0", "MIGRATION_59_60", "i0", "MIGRATION_60_61", "j0", "MIGRATION_61_62", "k0", "MIGRATION_62_63", "l0", "MIGRATION_63_64", "m0", "MIGRATION_64_65", "n0", "MIGRATION_65_66", "o0", "MIGRATION_66_67", "p0", "MIGRATION_67_68", "q0", "MIGRATION_68_69", "r0", "MIGRATION_69_70", "s0", "MIGRATION_70_71", "t0", "MIGRATION_71_72", "u0", "MIGRATION_72_73", "v0", "MIGRATION_73_74", "w0", "MIGRATION_74_75", "x0", "MIGRATION_75_76", "y0", "MIGRATION_76_77", "z0", "MIGRATION_77_78", "A0", "MIGRATION_78_79", "B0", "MIGRATION_79_80", "C0", "MIGRATION_80_81", "D0", "MIGRATION_81_82", "E0", "MIGRATION_82_83", "F0", "MIGRATION_83_84", "G0", "MIGRATION_84_85", "H0", "MIGRATION_85_86", "I0", "MIGRATION_86_87", "J0", "MIGRATION_87_88", "K0", "MIGRATION_88_89", "L0", "MIGRATION_89_90", "M0", "MIGRATION_90_91", "N0", "MIGRATION_91_92", "O0", "MIGRATION_92_93", "P0", "MIGRATION_93_94", "Q0", "MIGRATION_94_95", "R0", "MIGRATION_95_96", "S0", "MIGRATION_96_97", "T0", "MIGRATION_97_98", "U0", "MIGRATION_98_99", "V0", "MIGRATION_99_100", "W0", "MIGRATION_100_101", "X0", "MIGRATION_101_102", "Y0", "MIGRATION_102_103", "Z0", "MIGRATION_103_104", "a1", "MIGRATION_104_105", "b1", "MIGRATION_105_106", "c1", "MIGRATION_106_107", "d1", "MIGRATION_107_108", "e1", "MIGRATION_108_109", "f1", "MIGRATION_109_110", "g1", "MIGRATION_110_111", "h1", "MIGRATION_111_112", "i1", "MIGRATION_112_113", "", "j1", "[Lt5/b;", "k1", "()[Lt5/b;", "MIGRATIONS", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1479a1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final b MIGRATION_26_27;

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_78_79;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final C1403B MIGRATION_27_28;

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_79_80;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public static final C1403B MIGRATION_28_29;

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    public static final b MIGRATION_80_81;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final C1403B MIGRATION_29_30;

    /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
    public static final b MIGRATION_81_82;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final C1403B MIGRATION_30_31;

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    public static final b MIGRATION_82_83;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final b MIGRATION_31_32;

    /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_83_84;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final C1403B MIGRATION_32_33;

    /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
    public static final b MIGRATION_84_85;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public static final b MIGRATION_33_34;

    /* JADX INFO: renamed from: H0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_85_86;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public static final C1403B MIGRATION_34_35;

    /* JADX INFO: renamed from: I0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_86_87;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final C1403B MIGRATION_35_36;

    /* JADX INFO: renamed from: J0, reason: from kotlin metadata */
    public static final b MIGRATION_87_88;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final C1403B MIGRATION_36_37;

    /* JADX INFO: renamed from: K0, reason: from kotlin metadata */
    public static final b MIGRATION_88_89;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final C1403B MIGRATION_37_38;

    /* JADX INFO: renamed from: L0, reason: from kotlin metadata */
    public static final b MIGRATION_89_90;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public static final C1403B MIGRATION_38_39;

    /* JADX INFO: renamed from: M0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_90_91;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public static final C1403B MIGRATION_39_40;

    /* JADX INFO: renamed from: N0, reason: from kotlin metadata */
    public static final b MIGRATION_91_92;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public static final C1403B MIGRATION_40_41;

    /* JADX INFO: renamed from: O0, reason: from kotlin metadata */
    public static final b MIGRATION_92_93;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public static final C1403B MIGRATION_41_42;

    /* JADX INFO: renamed from: P0, reason: from kotlin metadata */
    public static final b MIGRATION_93_94;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public static final C1403B MIGRATION_42_43;

    /* JADX INFO: renamed from: Q0, reason: from kotlin metadata */
    public static final b MIGRATION_94_95;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public static final C1403B MIGRATION_43_44;

    /* JADX INFO: renamed from: R0, reason: from kotlin metadata */
    public static final b MIGRATION_95_96;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public static final b MIGRATION_44_45;

    /* JADX INFO: renamed from: S0, reason: from kotlin metadata */
    public static final b MIGRATION_96_97;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public static final C1403B MIGRATION_45_46;

    /* JADX INFO: renamed from: T0, reason: from kotlin metadata */
    public static final b MIGRATION_97_98;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public static final C1403B MIGRATION_46_47;

    /* JADX INFO: renamed from: U0, reason: from kotlin metadata */
    public static final b MIGRATION_98_99;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final C1403B MIGRATION_47_48;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public static final b MIGRATION_99_100;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public static final C1403B MIGRATION_48_49;

    /* JADX INFO: renamed from: W0, reason: from kotlin metadata */
    public static final b MIGRATION_100_101;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final C1403B MIGRATION_49_50;

    /* JADX INFO: renamed from: X0, reason: from kotlin metadata */
    public static final b MIGRATION_101_102;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final C1403B MIGRATION_50_51;

    /* JADX INFO: renamed from: Y0, reason: from kotlin metadata */
    public static final b MIGRATION_102_103;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public static final C1403B MIGRATION_51_52;

    /* JADX INFO: renamed from: Z0, reason: from kotlin metadata */
    public static final b MIGRATION_103_104;
    public static final C1479a1 a = new C1479a1();

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_52_53;

    /* JADX INFO: renamed from: a1, reason: from kotlin metadata */
    public static final b MIGRATION_104_105;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final C1403B MIGRATION_1_2;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public static final b MIGRATION_53_54;

    /* JADX INFO: renamed from: b1, reason: from kotlin metadata */
    public static final b MIGRATION_105_106;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final C1403B MIGRATION_2_3;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_54_55;

    /* JADX INFO: renamed from: c1, reason: from kotlin metadata */
    public static final b MIGRATION_106_107;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final C1403B MIGRATION_3_4;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public static final b MIGRATION_55_56;

    /* JADX INFO: renamed from: d1, reason: from kotlin metadata */
    public static final b MIGRATION_107_108;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final C1403B MIGRATION_4_5;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_56_57;

    /* JADX INFO: renamed from: e1, reason: from kotlin metadata */
    public static final b MIGRATION_108_109;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final b MIGRATION_5_6;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public static final b MIGRATION_57_58;

    /* JADX INFO: renamed from: f1, reason: from kotlin metadata */
    public static final b MIGRATION_109_110;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final b MIGRATION_6_7;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_58_59;

    /* JADX INFO: renamed from: g1, reason: from kotlin metadata */
    public static final b MIGRATION_110_111;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final b MIGRATION_7_8;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_59_60;

    /* JADX INFO: renamed from: h1, reason: from kotlin metadata */
    public static final b MIGRATION_111_112;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final C1403B MIGRATION_8_9;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_60_61;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public static final b MIGRATION_112_113;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final b MIGRATION_9_10;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_61_62;

    /* JADX INFO: renamed from: j1, reason: from kotlin metadata */
    public static final b[] MIGRATIONS;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final C1403B MIGRATION_10_11;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_62_63;
    public static final int k1;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final b MIGRATION_11_12;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public static final b MIGRATION_63_64;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final b MIGRATION_12_13;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_64_65;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final C1403B MIGRATION_13_14;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    public static final b MIGRATION_65_66;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final C1403B MIGRATION_14_15;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_66_67;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final b MIGRATION_15_16;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_67_68;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final b MIGRATION_16_17;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    public static final b MIGRATION_68_69;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final C1403B MIGRATION_17_18;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_69_70;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final b MIGRATION_18_19;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    public static final b MIGRATION_70_71;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final b MIGRATION_19_20;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    public static final b MIGRATION_71_72;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final b MIGRATION_20_21;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    public static final b MIGRATION_72_73;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public static final C1403B MIGRATION_21_22;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_73_74;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final C1403B MIGRATION_22_23;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_74_75;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final b MIGRATION_23_24;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_75_76;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public static final b MIGRATION_24_25;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    public static final b MIGRATION_76_77;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final b MIGRATION_25_26;

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    public static final C1403B MIGRATION_77_78;

    static {
        C1403B c1403b = new C1403B(1, 2);
        MIGRATION_1_2 = c1403b;
        C1403B c1403b2 = new C1403B(2, 3);
        MIGRATION_2_3 = c1403b2;
        C1403B c1403b3 = new C1403B(3, 4);
        MIGRATION_3_4 = c1403b3;
        C1403B c1403b4 = new C1403B(4, 5);
        MIGRATION_4_5 = c1403b4;
        b bVarA = C1400A.a(5, 6, new Function1() { // from class: Yr.V
            public final Object invoke(Object obj) {
                return C1479a1.J0((g) obj);
            }
        });
        MIGRATION_5_6 = bVarA;
        b bVarA2 = C1400A.a(6, 7, new Function1() { // from class: Yr.X
            public final Object invoke(Object obj) {
                return C1479a1.N0((g) obj);
            }
        });
        MIGRATION_6_7 = bVarA2;
        b bVarA3 = C1400A.a(7, 8, new Function1() { // from class: Yr.j0
            public final Object invoke(Object obj) {
                return C1479a1.S0((g) obj);
            }
        });
        MIGRATION_7_8 = bVarA3;
        C1403B c1403b5 = new C1403B(8, 9);
        MIGRATION_8_9 = c1403b5;
        b bVarA4 = C1400A.a(9, 10, new Function1() { // from class: Yr.v0
            public final Object invoke(Object obj) {
                return C1479a1.j1((g) obj);
            }
        });
        MIGRATION_9_10 = bVarA4;
        C1403B c1403b6 = new C1403B(10, 11);
        MIGRATION_10_11 = c1403b6;
        b bVarA5 = C1400A.a(11, 12, new Function1() { // from class: Yr.H0
            public final Object invoke(Object obj) {
                return C1479a1.s0((g) obj);
            }
        });
        MIGRATION_11_12 = bVarA5;
        b bVarA6 = C1400A.a(12, 13, new Function1() { // from class: Yr.Q0
            public final Object invoke(Object obj) {
                return C1479a1.t0((g) obj);
            }
        });
        MIGRATION_12_13 = bVarA6;
        C1403B c1403b7 = new C1403B(13, 14);
        MIGRATION_13_14 = c1403b7;
        C1403B c1403b8 = new C1403B(14, 15);
        MIGRATION_14_15 = c1403b8;
        b bVarA7 = C1400A.a(15, 16, new Function1() { // from class: Yr.R0
            public final Object invoke(Object obj) {
                return C1479a1.u0((g) obj);
            }
        });
        MIGRATION_15_16 = bVarA7;
        b bVarA8 = C1400A.a(16, 17, new Function1() { // from class: Yr.S0
            public final Object invoke(Object obj) {
                return C1479a1.v0((g) obj);
            }
        });
        MIGRATION_16_17 = bVarA8;
        C1403B c1403b9 = new C1403B(17, 18);
        MIGRATION_17_18 = c1403b9;
        b bVarA9 = C1400A.a(18, 19, new Function1() { // from class: Yr.T0
            public final Object invoke(Object obj) {
                return C1479a1.w0((g) obj);
            }
        });
        MIGRATION_18_19 = bVarA9;
        b bVarA10 = C1400A.a(19, 20, new Function1() { // from class: Yr.U0
            public final Object invoke(Object obj) {
                return C1479a1.x0((g) obj);
            }
        });
        MIGRATION_19_20 = bVarA10;
        b bVarA11 = C1400A.a(20, 21, new Function1() { // from class: Yr.g0
            public final Object invoke(Object obj) {
                return C1479a1.y0((g) obj);
            }
        });
        MIGRATION_20_21 = bVarA11;
        C1403B c1403b10 = new C1403B(21, 22);
        MIGRATION_21_22 = c1403b10;
        C1403B c1403b11 = new C1403B(22, 23);
        MIGRATION_22_23 = c1403b11;
        b bVarA12 = C1400A.a(23, 24, new Function1() { // from class: Yr.r0
            public final Object invoke(Object obj) {
                return C1479a1.z0((g) obj);
            }
        });
        MIGRATION_23_24 = bVarA12;
        b bVarA13 = C1400A.a(24, 25, new Function1() { // from class: Yr.C0
            public final Object invoke(Object obj) {
                return C1479a1.A0((g) obj);
            }
        });
        MIGRATION_24_25 = bVarA13;
        b bVarA14 = C1400A.a(25, 26, new Function1() { // from class: Yr.N0
            public final Object invoke(Object obj) {
                return C1479a1.B0((g) obj);
            }
        });
        MIGRATION_25_26 = bVarA14;
        b bVarA15 = C1400A.a(26, 27, new Function1() { // from class: Yr.V0
            public final Object invoke(Object obj) {
                return C1479a1.C0((g) obj);
            }
        });
        MIGRATION_26_27 = bVarA15;
        C1403B c1403b12 = new C1403B(27, 28);
        MIGRATION_27_28 = c1403b12;
        C1403B c1403b13 = new C1403B(28, 29);
        MIGRATION_28_29 = c1403b13;
        C1403B c1403b14 = new C1403B(29, 30);
        MIGRATION_29_30 = c1403b14;
        C1403B c1403b15 = new C1403B(30, 31);
        MIGRATION_30_31 = c1403b15;
        b bVarA16 = C1400A.a(31, 32, new Function1() { // from class: Yr.W0
            public final Object invoke(Object obj) {
                return C1479a1.D0((g) obj);
            }
        });
        MIGRATION_31_32 = bVarA16;
        C1403B c1403b16 = new C1403B(32, 33);
        MIGRATION_32_33 = c1403b16;
        b bVarA17 = C1400A.a(33, 34, new Function1() { // from class: Yr.X0
            public final Object invoke(Object obj) {
                return C1479a1.E0((g) obj);
            }
        });
        MIGRATION_33_34 = bVarA17;
        C1403B c1403b17 = new C1403B(34, 35);
        MIGRATION_34_35 = c1403b17;
        C1403B c1403b18 = new C1403B(35, 36);
        MIGRATION_35_36 = c1403b18;
        C1403B c1403b19 = new C1403B(36, 37);
        MIGRATION_36_37 = c1403b19;
        C1403B c1403b20 = new C1403B(37, 38);
        MIGRATION_37_38 = c1403b20;
        C1403B c1403b21 = new C1403B(38, 39);
        MIGRATION_38_39 = c1403b21;
        C1403B c1403b22 = new C1403B(39, 40);
        MIGRATION_39_40 = c1403b22;
        C1403B c1403b23 = new C1403B(40, 41);
        MIGRATION_40_41 = c1403b23;
        C1403B c1403b24 = new C1403B(41, 42);
        MIGRATION_41_42 = c1403b24;
        C1403B c1403b25 = new C1403B(42, 43);
        MIGRATION_42_43 = c1403b25;
        C1403B c1403b26 = new C1403B(43, 44);
        MIGRATION_43_44 = c1403b26;
        b bVarA18 = C1400A.a(44, 45, new Function1() { // from class: Yr.Y0
            public final Object invoke(Object obj) {
                return C1479a1.F0((g) obj);
            }
        });
        MIGRATION_44_45 = bVarA18;
        C1403B c1403b27 = new C1403B(45, 46);
        MIGRATION_45_46 = c1403b27;
        C1403B c1403b28 = new C1403B(46, 47);
        MIGRATION_46_47 = c1403b28;
        C1403B c1403b29 = new C1403B(47, 48);
        MIGRATION_47_48 = c1403b29;
        C1403B c1403b30 = new C1403B(48, 49);
        MIGRATION_48_49 = c1403b30;
        C1403B c1403b31 = new C1403B(49, 50);
        MIGRATION_49_50 = c1403b31;
        C1403B c1403b32 = new C1403B(50, 51);
        MIGRATION_50_51 = c1403b32;
        C1403B c1403b33 = new C1403B(51, 52);
        MIGRATION_51_52 = c1403b33;
        C1403B c1403b34 = new C1403B(52, 53);
        MIGRATION_52_53 = c1403b34;
        b bVarA19 = C1400A.a(53, 54, new Function1() { // from class: Yr.Z0
            public final Object invoke(Object obj) {
                return C1479a1.G0((g) obj);
            }
        });
        MIGRATION_53_54 = bVarA19;
        C1403B c1403b35 = new C1403B(54, 55);
        MIGRATION_54_55 = c1403b35;
        b bVarA20 = C1400A.a(55, 56, new Function1() { // from class: Yr.W
            public final Object invoke(Object obj) {
                return C1479a1.H0((g) obj);
            }
        });
        MIGRATION_55_56 = bVarA20;
        C1403B c1403b36 = new C1403B(56, 57);
        MIGRATION_56_57 = c1403b36;
        b bVarA21 = C1400A.a(57, 58, new Function1() { // from class: Yr.Y
            public final Object invoke(Object obj) {
                return C1479a1.I0((g) obj);
            }
        });
        MIGRATION_57_58 = bVarA21;
        C1403B c1403b37 = new C1403B(58, 59);
        MIGRATION_58_59 = c1403b37;
        C1403B c1403b38 = new C1403B(59, 60);
        MIGRATION_59_60 = c1403b38;
        C1403B c1403b39 = new C1403B(60, 61);
        MIGRATION_60_61 = c1403b39;
        C1403B c1403b40 = new C1403B(61, 62);
        MIGRATION_61_62 = c1403b40;
        C1403B c1403b41 = new C1403B(62, 63);
        MIGRATION_62_63 = c1403b41;
        b bVarA22 = C1400A.a(63, 64, new Function1() { // from class: Yr.Z
            public final Object invoke(Object obj) {
                return C1479a1.K0((g) obj);
            }
        });
        MIGRATION_63_64 = bVarA22;
        C1403B c1403b42 = new C1403B(64, 65);
        MIGRATION_64_65 = c1403b42;
        b bVarA23 = C1400A.a(65, 66, new Function1() { // from class: Yr.a0
            public final Object invoke(Object obj) {
                return C1479a1.L0((g) obj);
            }
        });
        MIGRATION_65_66 = bVarA23;
        C1403B c1403b43 = new C1403B(66, 67);
        MIGRATION_66_67 = c1403b43;
        C1403B c1403b44 = new C1403B(67, 68);
        MIGRATION_67_68 = c1403b44;
        b bVarA24 = C1400A.a(68, 69, new Function1() { // from class: Yr.b0
            public final Object invoke(Object obj) {
                return C1479a1.M0((g) obj);
            }
        });
        MIGRATION_68_69 = bVarA24;
        C1403B c1403b45 = new C1403B(69, 70);
        MIGRATION_69_70 = c1403b45;
        b bVarA25 = C1400A.a(70, 71, new Function1() { // from class: Yr.c0
            public final Object invoke(Object obj) {
                return C1479a1.O0((g) obj);
            }
        });
        MIGRATION_70_71 = bVarA25;
        b bVarA26 = C1400A.a(71, 72, new Function1() { // from class: Yr.d0
            public final Object invoke(Object obj) {
                return C1479a1.P0((g) obj);
            }
        });
        MIGRATION_71_72 = bVarA26;
        b bVarA27 = C1400A.a(72, 73, new Function1() { // from class: Yr.e0
            public final Object invoke(Object obj) {
                return C1479a1.Q0((g) obj);
            }
        });
        MIGRATION_72_73 = bVarA27;
        C1403B c1403b46 = new C1403B(73, 74);
        MIGRATION_73_74 = c1403b46;
        C1403B c1403b47 = new C1403B(74, 75);
        MIGRATION_74_75 = c1403b47;
        C1403B c1403b48 = new C1403B(75, 76);
        MIGRATION_75_76 = c1403b48;
        b bVarA28 = C1400A.a(76, 77, new Function1() { // from class: Yr.f0
            public final Object invoke(Object obj) {
                return C1479a1.R0((g) obj);
            }
        });
        MIGRATION_76_77 = bVarA28;
        C1403B c1403b49 = new C1403B(77, 78);
        MIGRATION_77_78 = c1403b49;
        C1403B c1403b50 = new C1403B(78, 79);
        MIGRATION_78_79 = c1403b50;
        C1403B c1403b51 = new C1403B(79, 80);
        MIGRATION_79_80 = c1403b51;
        b bVarA29 = C1400A.a(80, 81, new Function1() { // from class: Yr.h0
            public final Object invoke(Object obj) {
                return C1479a1.T0((g) obj);
            }
        });
        MIGRATION_80_81 = bVarA29;
        b bVarA30 = C1400A.a(81, 82, new Function1() { // from class: Yr.i0
            public final Object invoke(Object obj) {
                return C1479a1.U0((g) obj);
            }
        });
        MIGRATION_81_82 = bVarA30;
        b bVarA31 = C1400A.a(82, 83, new Function1() { // from class: Yr.k0
            public final Object invoke(Object obj) {
                return C1479a1.V0((g) obj);
            }
        });
        MIGRATION_82_83 = bVarA31;
        C1403B c1403b52 = new C1403B(83, 84);
        MIGRATION_83_84 = c1403b52;
        b bVarA32 = C1400A.a(84, 85, new Function1() { // from class: Yr.l0
            public final Object invoke(Object obj) {
                return C1479a1.W0((g) obj);
            }
        });
        MIGRATION_84_85 = bVarA32;
        C1403B c1403b53 = new C1403B(85, 86);
        MIGRATION_85_86 = c1403b53;
        C1403B c1403b54 = new C1403B(86, 87);
        MIGRATION_86_87 = c1403b54;
        b bVarA33 = C1400A.a(87, 88, new Function1() { // from class: Yr.m0
            public final Object invoke(Object obj) {
                return C1479a1.X0((g) obj);
            }
        });
        MIGRATION_87_88 = bVarA33;
        b bVarA34 = C1400A.a(88, 89, new Function1() { // from class: Yr.n0
            public final Object invoke(Object obj) {
                return C1479a1.Y0((g) obj);
            }
        });
        MIGRATION_88_89 = bVarA34;
        b bVarA35 = C1400A.a(89, 90, new Function1() { // from class: Yr.o0
            public final Object invoke(Object obj) {
                return C1479a1.Z0((g) obj);
            }
        });
        MIGRATION_89_90 = bVarA35;
        C1403B c1403b55 = new C1403B(90, 91);
        MIGRATION_90_91 = c1403b55;
        b bVarA36 = C1400A.a(91, 92, new Function1() { // from class: Yr.p0
            public final Object invoke(Object obj) {
                return C1479a1.a1((g) obj);
            }
        });
        MIGRATION_91_92 = bVarA36;
        b bVarA37 = C1400A.a(92, 93, new Function1() { // from class: Yr.q0
            public final Object invoke(Object obj) {
                return C1479a1.b1((g) obj);
            }
        });
        MIGRATION_92_93 = bVarA37;
        b bVarA38 = C1400A.a(93, 94, new Function1() { // from class: Yr.s0
            public final Object invoke(Object obj) {
                return C1479a1.c1((g) obj);
            }
        });
        MIGRATION_93_94 = bVarA38;
        b bVarA39 = C1400A.a(94, 95, new Function1() { // from class: Yr.t0
            public final Object invoke(Object obj) {
                return C1479a1.d1((g) obj);
            }
        });
        MIGRATION_94_95 = bVarA39;
        b bVarA40 = C1400A.a(95, 96, new Function1() { // from class: Yr.u0
            public final Object invoke(Object obj) {
                return C1479a1.e1((g) obj);
            }
        });
        MIGRATION_95_96 = bVarA40;
        b bVarA41 = C1400A.a(96, 97, new Function1() { // from class: Yr.w0
            public final Object invoke(Object obj) {
                return C1479a1.f1((g) obj);
            }
        });
        MIGRATION_96_97 = bVarA41;
        b bVarA42 = C1400A.a(97, 98, new Function1() { // from class: Yr.x0
            public final Object invoke(Object obj) {
                return C1479a1.g1((g) obj);
            }
        });
        MIGRATION_97_98 = bVarA42;
        b bVarA43 = C1400A.a(98, 99, new Function1() { // from class: Yr.y0
            public final Object invoke(Object obj) {
                return C1479a1.h1((g) obj);
            }
        });
        MIGRATION_98_99 = bVarA43;
        b bVarA44 = C1400A.a(99, 100, new Function1() { // from class: Yr.z0
            public final Object invoke(Object obj) {
                return C1479a1.i1((g) obj);
            }
        });
        MIGRATION_99_100 = bVarA44;
        b bVarA45 = C1400A.a(100, 101, new Function1() { // from class: Yr.A0
            public final Object invoke(Object obj) {
                return C1479a1.f0((g) obj);
            }
        });
        MIGRATION_100_101 = bVarA45;
        b bVarA46 = C1400A.a(101, 102, new Function1() { // from class: Yr.B0
            public final Object invoke(Object obj) {
                return C1479a1.g0((g) obj);
            }
        });
        MIGRATION_101_102 = bVarA46;
        b bVarA47 = C1400A.a(102, 103, new Function1() { // from class: Yr.D0
            public final Object invoke(Object obj) {
                return C1479a1.h0((g) obj);
            }
        });
        MIGRATION_102_103 = bVarA47;
        b bVarA48 = C1400A.a(103, 104, new Function1() { // from class: Yr.E0
            public final Object invoke(Object obj) {
                return C1479a1.i0((g) obj);
            }
        });
        MIGRATION_103_104 = bVarA48;
        b bVarA49 = C1400A.a(104, 105, new Function1() { // from class: Yr.F0
            public final Object invoke(Object obj) {
                return C1479a1.j0((g) obj);
            }
        });
        MIGRATION_104_105 = bVarA49;
        b bVarA50 = C1400A.a(105, 106, new Function1() { // from class: Yr.G0
            public final Object invoke(Object obj) {
                return C1479a1.k0((g) obj);
            }
        });
        MIGRATION_105_106 = bVarA50;
        b bVarA51 = C1400A.a(106, 107, new Function1() { // from class: Yr.I0
            public final Object invoke(Object obj) {
                return C1479a1.l0((g) obj);
            }
        });
        MIGRATION_106_107 = bVarA51;
        b bVarA52 = C1400A.a(107, 108, new Function1() { // from class: Yr.J0
            public final Object invoke(Object obj) {
                return C1479a1.m0((g) obj);
            }
        });
        MIGRATION_107_108 = bVarA52;
        b bVarA53 = C1400A.a(108, 109, new Function1() { // from class: Yr.K0
            public final Object invoke(Object obj) {
                return C1479a1.n0((g) obj);
            }
        });
        MIGRATION_108_109 = bVarA53;
        b bVarA54 = C1400A.a(109, 110, new Function1() { // from class: Yr.L0
            public final Object invoke(Object obj) {
                return C1479a1.o0((g) obj);
            }
        });
        MIGRATION_109_110 = bVarA54;
        b bVarA55 = C1400A.a(110, 111, new Function1() { // from class: Yr.M0
            public final Object invoke(Object obj) {
                return C1479a1.p0((g) obj);
            }
        });
        MIGRATION_110_111 = bVarA55;
        b bVarA56 = C1400A.a(111, 112, new Function1() { // from class: Yr.O0
            public final Object invoke(Object obj) {
                return C1479a1.q0((g) obj);
            }
        });
        MIGRATION_111_112 = bVarA56;
        b bVarA57 = C1400A.a(112, 113, new Function1() { // from class: Yr.P0
            public final Object invoke(Object obj) {
                return C1479a1.r0((g) obj);
            }
        });
        MIGRATION_112_113 = bVarA57;
        MIGRATIONS = new b[]{c1403b, c1403b2, c1403b3, c1403b4, bVarA, bVarA2, bVarA3, c1403b5, bVarA4, c1403b6, bVarA5, bVarA6, c1403b7, c1403b8, bVarA7, bVarA8, c1403b9, bVarA9, bVarA10, bVarA11, c1403b10, c1403b11, bVarA12, bVarA13, bVarA14, bVarA15, c1403b12, c1403b13, c1403b14, c1403b15, bVarA16, c1403b16, bVarA17, c1403b17, c1403b18, c1403b19, c1403b20, c1403b21, c1403b22, c1403b23, c1403b24, c1403b25, c1403b26, bVarA18, c1403b27, c1403b28, c1403b29, c1403b30, c1403b31, c1403b32, c1403b33, c1403b34, bVarA19, c1403b35, bVarA20, c1403b36, bVarA21, c1403b37, c1403b38, c1403b39, c1403b40, c1403b41, bVarA22, c1403b42, bVarA23, c1403b43, c1403b44, bVarA24, c1403b45, bVarA25, bVarA26, bVarA27, c1403b46, c1403b47, c1403b48, bVarA28, c1403b49, c1403b50, c1403b51, bVarA29, bVarA30, bVarA31, c1403b52, bVarA32, c1403b53, c1403b54, bVarA33, bVarA34, bVarA35, c1403b55, bVarA36, bVarA37, bVarA38, bVarA39, bVarA40, bVarA41, bVarA42, bVarA43, bVarA44, bVarA45, bVarA46, bVarA47, bVarA48, bVarA49, bVarA50, bVarA51, bVarA52, bVarA53, bVarA54, bVarA55, bVarA56, bVarA57};
        k1 = 8;
    }

    public static final Unit A0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD private_meta TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "private_meta")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            gVar.j2("UPDATE chat_rooms SET private_meta = '{\"name\"=\"' || title || '\"}', title=''");
            return Unit.a;
        } finally {
        }
    }

    public static final Unit B0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DELETE FROM chat_rooms WHERE id IS NULL");
        return Unit.a;
    }

    public static final Unit C0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD phonetic_name TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "phonetic_name")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit D0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD member_type INTEGER DEFAULT 1 NOT NULL");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "member_type")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(friends)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE friends ADD involved_chat_ids TEXT");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "involved_chat_ids")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                cursorX3 = gVar.X3("PRAGMA table_info(friends)");
                try {
                    int columnIndex3 = cursorX3.getColumnIndex("name");
                    while (true) {
                        if (!cursorX3.moveToNext()) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            gVar.j2("ALTER TABLE friends ADD contact_name TEXT");
                            break;
                        }
                        if (Intrinsics.e(cursorX3.getString(columnIndex3), "contact_name")) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            break;
                        }
                    }
                    gVar.j2("CREATE INDEX IF NOT EXISTS friends_index7 on friends(member_type)");
                    return Unit.a;
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit E0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD last_chat_log_type INTEGER DEFAULT 1");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "last_chat_log_type")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit F0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_logs)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_logs ADD client_message_id INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "client_message_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(chat_sending_logs)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE chat_sending_logs ADD client_message_id INTEGER");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "client_message_id")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit G0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD created_at INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "created_at")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit H0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DELETE FROM chat_rooms WHERE id = 0");
        return Unit.a;
    }

    public static final Unit I0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD enc INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "enc")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit J0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD favorite INTEGER NOT NULL DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "favorite")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(friends)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE friends ADD uuid TEXT");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "uuid")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
                try {
                    int columnIndex3 = cursorX3.getColumnIndex("name");
                    while (true) {
                        if (!cursorX3.moveToNext()) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            gVar.j2("ALTER TABLE chat_rooms ADD type TEXT");
                            break;
                        }
                        if (Intrinsics.e(cursorX3.getString(columnIndex3), "type")) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            break;
                        }
                    }
                    gVar.j2("DROP INDEX IF EXISTS chat_logs_index1");
                    gVar.j2("CREATE UNIQUE INDEX chat_logs_index1 ON chat_logs(chat_id, id)");
                    return Unit.a;
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit K0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD server_known_last_log_id INTEGER DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "server_known_last_log_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit L0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("UPDATE chat_rooms SET last_update_seen_id=last_log_id WHERE last_update_seen_id < 0");
        gVar.j2("DROP INDEX IF EXISTS chat_logs_index2");
        gVar.j2("DROP INDEX IF EXISTS chat_logs_index3");
        gVar.j2("DROP INDEX IF EXISTS chat_logs_index5");
        return Unit.a;
    }

    public static final Unit M0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("UPDATE friends SET chat_id = 0");
        return Unit.a;
    }

    public static final Unit N0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD full_profile_image_url TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "full_profile_image_url")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit O0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD board_v TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "board_v")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit P0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS apps");
        return Unit.a;
    }

    public static final Unit Q0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD new_badge_updated_at INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "new_badge_updated_at")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(friends)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE friends ADD new_badge_seen_at INTEGER");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "new_badge_seen_at")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit R0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS block_friends");
        return Unit.a;
    }

    public static final Unit S0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD v TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "v")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE chat_rooms ADD v TEXT");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "v")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                cursorX3 = gVar.X3("PRAGMA table_info(chat_logs)");
                try {
                    int columnIndex3 = cursorX3.getColumnIndex("name");
                    while (true) {
                        if (!cursorX3.moveToNext()) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            gVar.j2("ALTER TABLE chat_logs ADD v TEXT");
                            break;
                        }
                        if (Intrinsics.e(cursorX3.getString(columnIndex3), "v")) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            break;
                        }
                    }
                    cursorX3 = gVar.X3("PRAGMA table_info(chat_sending_logs)");
                    try {
                        int columnIndex4 = cursorX3.getColumnIndex("name");
                        while (true) {
                            if (!cursorX3.moveToNext()) {
                                CloseableKt.a(cursorX3, (Throwable) null);
                                gVar.j2("ALTER TABLE chat_sending_logs ADD v TEXT");
                                break;
                            }
                            if (Intrinsics.e(cursorX3.getString(columnIndex4), "v")) {
                                CloseableKt.a(cursorX3, (Throwable) null);
                                break;
                            }
                        }
                        return Unit.a;
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit T0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS cover_feeds");
        return Unit.a;
    }

    public static final Unit U0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD temporary_message TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "temporary_message")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit V0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD original_profile_image_url TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "original_profile_image_url")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit W0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DELETE FROM chat_rooms WHERE id = 1");
        return Unit.a;
    }

    public static final Unit X0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS public_key_info (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    user_id INTEGER NOT NULL,\n    pub_key_token INTEGER NOT NULL,\n    encrypt_key TEXT,\n    sign_key TEXT,\n    chain_sign TEXT,\n    create_at INTEGER,\n    pk_set_token INTEGER NOT NULL\n)");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS public_key_index1 ON public_key_info(user_id, pub_key_token)");
        gVar.j2("CREATE TABLE IF NOT EXISTS secret_key_info (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    chat_id INTEGER NOT NULL,\n    secret_key_token INTEGER NOT NULL,\n    secret_key TEXT,\n    create_at INTEGER\n)");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS secret_key_index1 ON secret_key_info(chat_id, secret_key_token)");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD schat_token INTEGER DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "schat_token")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE chat_rooms ADD last_skey_token INTEGER DEFAULT 0");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "last_skey_token")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
                try {
                    int columnIndex3 = cursorX3.getColumnIndex("name");
                    while (true) {
                        if (!cursorX3.moveToNext()) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            gVar.j2("ALTER TABLE chat_rooms ADD last_pk_tokens TEXT");
                            break;
                        }
                        if (Intrinsics.e(cursorX3.getString(columnIndex3), "last_pk_tokens")) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            break;
                        }
                    }
                    return Unit.a;
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit Y0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE INDEX IF NOT EXISTS secret_key_index2 on secret_key_info(create_at)");
        return Unit.a;
    }

    public static final Unit Z0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD link_id INTEGER DEFAULT -1");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "link_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            gVar.j2("CREATE INDEX IF NOT EXISTS chat_rooms_index5 on chat_rooms(link_id)");
            return Unit.a;
        } finally {
        }
    }

    public static final Unit a1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD moim_meta TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "moim_meta")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit b1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD invite_info TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "invite_info")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit c1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_logs)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_logs ADD prev_id INTEGER DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "prev_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit d1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD blinded_member_ids TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "blinded_member_ids")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE chat_rooms ADD mute_until_at INTEGER DEFAULT -1");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "mute_until_at")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit e1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        try {
            C2706m0.a.n(gVar);
        } catch (Exception unused) {
        }
        return Unit.a;
    }

    public static final Unit f0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP INDEX IF EXISTS chat_logs_index2");
        gVar.j2("CREATE INDEX chat_logs_index2 ON chat_logs(chat_id, created_at)");
        return Unit.a;
    }

    public static final Unit f1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD last_joined_log_id INTEGER DEFAULT -1");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "last_joined_log_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit g0(g gVar) {
        Column column;
        Column column2;
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS friends");
        gVar.j2("DROP TABLE IF EXISTS friends_board_contents");
        gVar.j2("DROP TABLE IF EXISTS recently_emoticons");
        gVar.j2("DROP TABLE IF EXISTS item");
        gVar.j2("DROP TABLE IF EXISTS item_resource");
        gVar.j2("DROP TABLE IF EXISTS track_logs");
        gVar.j2("DROP TABLE IF EXISTS wifi_cache_bssid");
        gVar.j2("DROP TABLE IF EXISTS ip_table");
        gVar.j2("DROP TABLE IF EXISTS schema_migrations");
        gVar.j2("DROP INDEX IF EXISTS chat_rooms_index3");
        Set setJ = A.j(new String[]{"_id", "id", "type", "members", "active_member_ids", "last_log_id", "last_message", "last_updated_at", "unread_count", "watermarks", "temporary_message", "v", "ext", "last_read_log_id", "last_update_seen_id", "active_members_count", "meta", "is_hint", "private_meta", "last_chat_log_type", "schat_token", "last_skey_token", "last_pk_tokens", "link_id", "moim_meta", "invite_info", "blinded_member_ids", "mute_until_at", "last_joined_log_id"});
        Map<String, Column> mapA = z5.g.a(gVar, "chat_rooms");
        if (!Intrinsics.e(mapA.keySet(), setJ) || (column = mapA.get("id")) == null || !column.getNotNull() || (column2 = mapA.get("last_joined_log_id")) == null || column2.getNotNull()) {
            gVar.j2("DROP INDEX IF EXISTS chat_rooms_index1");
            gVar.j2("DROP INDEX IF EXISTS chat_rooms_index2");
            gVar.j2("DROP INDEX IF EXISTS chat_rooms_index3");
            gVar.j2("DROP INDEX IF EXISTS chat_rooms_index4");
            gVar.j2("DROP INDEX IF EXISTS chat_rooms_index5");
            gVar.j2("ALTER TABLE chat_rooms RENAME TO chat_rooms_old");
            gVar.j2("CREATE TABLE chat_rooms (\n  \t_id INTEGER PRIMARY KEY AUTOINCREMENT,\n  \tid INTEGER NOT NULL,\n  \ttype TEXT,\n  \tmembers TEXT,\n  \tactive_member_ids TEXT,\n  \tlast_log_id INTEGER,\n  \tlast_message TEXT,\n  \tlast_updated_at INTEGER,\n  \tunread_count INTEGER,\n  \twatermarks TEXT,\n  \ttemporary_message TEXT,\n\tv TEXT,\n\text TEXT,\n\tlast_read_log_id INTEGER,\n\tlast_update_seen_id INTEGER,\n\tactive_members_count INTEGER,\n\tmeta TEXT,\n\tis_hint\tINTEGER,\n\tprivate_meta TEXT,\n\tlast_chat_log_type INTEGER DEFAULT 1,\n\tschat_token INTEGER DEFAULT 0,\n\tlast_skey_token INTEGER DEFAULT 0,\n\tlast_pk_tokens TEXT,\n\tlink_id INTEGER DEFAULT -1,\n\tmoim_meta TEXT,\n\tinvite_info\tTEXT,\n\tblinded_member_ids TEXT,\n\tmute_until_at INTEGER DEFAULT -1,\n\tlast_joined_log_id INTEGER DEFAULT -1\n)");
            gVar.j2("CREATE UNIQUE INDEX chat_rooms_index1 ON chat_rooms(id)");
            gVar.j2("CREATE INDEX chat_rooms_index2 ON chat_rooms(last_updated_at)");
            gVar.j2("CREATE INDEX chat_rooms_index4 ON chat_rooms(unread_count)");
            gVar.j2("CREATE INDEX chat_rooms_index5 ON chat_rooms(link_id)");
            Set set = setJ;
            gVar.j2("INSERT OR REPLACE INTO chat_rooms (" + CollectionsKt.joinToString$default(set, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + ") SELECT " + CollectionsKt.joinToString$default(set, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + " FROM chat_rooms_old WHERE id IS NOT NULL");
            gVar.j2("DROP TABLE chat_rooms_old");
        }
        Map<String, Column> mapA2 = z5.g.a(gVar, "chat_logs");
        Column column3 = mapA2.get("id");
        if (column3 == null || !column3.getNotNull() || mapA2.containsKey("is_temp")) {
            gVar.j2("DROP INDEX IF EXISTS chat_logs_index1");
            gVar.j2("DROP INDEX IF EXISTS chat_logs_index2");
            gVar.j2("DROP INDEX IF EXISTS chat_logs_index4");
            gVar.j2("ALTER TABLE chat_logs RENAME TO chat_logs_old");
            gVar.j2("CREATE TABLE chat_logs (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    id INTEGER NOT NULL,\n    type INTEGER,\n    chat_id INTEGER NOT NULL,\n    user_id INTEGER,\n    message TEXT,\n    attachment TEXT,\n    created_at INTEGER,\n    deleted_at INTEGER DEFAULT 0,\n    client_message_id INTEGER,\n    prev_id INTEGER DEFAULT 0,\n    referer INTEGER,\n    supplement TEXT,\n    v TEXT\n)");
            gVar.j2("CREATE UNIQUE INDEX chat_logs_index1 ON chat_logs(chat_id, id)");
            gVar.j2("CREATE INDEX chat_logs_index2 ON chat_logs(chat_id, created_at)");
            gVar.j2("CREATE INDEX chat_logs_index4 on chat_logs(chat_id, type)");
            gVar.j2("INSERT OR IGNORE INTO chat_logs (_id, id, type, chat_id, user_id, message, attachment, created_at, deleted_at, client_message_id, prev_id, referer, supplement, v) SELECT _id, id, type, chat_id, user_id, message, attachment, created_at, deleted_at, client_message_id, prev_id, referer, supplement, v FROM chat_logs_old");
            gVar.j2("DROP TABLE chat_logs_old");
        }
        gVar.j2("DROP INDEX IF EXISTS chat_sending_logs_index1");
        gVar.j2("ALTER TABLE chat_sending_logs RENAME TO chat_sending_logs_old");
        gVar.j2("CREATE TABLE chat_sending_logs (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    type INTEGER,\n    chat_id INTEGER NOT NULL,\n    message TEXT,\n    attachment TEXT,\n    created_at INTEGER,\n    client_message_id INTEGER,\n    supplement TEXT,\n    v TEXT\n)");
        gVar.j2("CREATE INDEX chat_sending_logs_index1 on chat_sending_logs(chat_id)");
        gVar.j2("DROP TABLE chat_sending_logs_old");
        return Unit.a;
    }

    public static final Unit g1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS wifi_cache");
        return Unit.a;
    }

    public static final Unit h0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS warehouse_info");
        gVar.j2("DROP INDEX IF EXISTS warehouse_key_index1");
        gVar.j2("CREATE TABLE warehouse_info (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    chat_id INTEGER NOT NULL,\n    name TEXT NOT NULL,\n    description TEXT,\n    profile_url TEXT,\n    host_id TEXT NOT NULL,\n    accessible_pre_chat INTEGER NOT NULL,\n    status TEXT NOT NULL,\n    revision INTEGER NOT NULL DEFAULT 0,\n    is_show_welcome INTEGER  NOT NULL DEFAULT 1,\n    accessible_log_id INTEGER NOT NULL DEFAULT 0,\n    user_delete_all_id INTEGER NOT NULL DEFAULT 0,\n    create_at INTEGER NOT NULL DEFAULT 0,\n    FOREIGN KEY(chat_id) REFERENCES chat_rooms(id) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
        gVar.j2("CREATE UNIQUE INDEX warehouse_key_index1 ON warehouse_info(chat_id)");
        return Unit.a;
    }

    public static final Unit h1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_logs)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_logs ADD referer INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "referer")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(chat_logs)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE chat_logs ADD supplement TEXT");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "supplement")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit i0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(warehouse_info)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE warehouse_info ADD members_invitable INTEGER NOT NULL DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "members_invitable")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit i1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_sending_logs)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_sending_logs ADD supplement TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "supplement")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit j0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(warehouse_info)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE warehouse_info ADD warehouse_backup_status TEXT NOT NULL DEFAULT 'ON'");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "warehouse_backup_status")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit j1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD nick_name TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "nick_name")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit k0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(warehouse_info)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE warehouse_info ADD ai_chat_bot_management_role TEXT NOT NULL DEFAULT 'HOST'");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "ai_chat_bot_management_role")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit l0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(warehouse_info)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE warehouse_info ADD permission TEXT NOT NULL DEFAULT ''");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "permission")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(warehouse_info)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE warehouse_info ADD staff TEXT NOT NULL DEFAULT ''");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "staff")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                gVar.j2("UPDATE warehouse_info SET revision = -1");
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit m0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(warehouse_info)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE warehouse_info ADD pinCode TEXT NOT NULL DEFAULT ''");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "pinCode")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(warehouse_info)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE warehouse_info ADD pinCode_expired_at INTEGER NOT NULL DEFAULT 0");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "pinCode_expired_at")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit n0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(warehouse_info)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE warehouse_info ADD restrictions TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "restrictions")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit o0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        C1481b.a.e().a(gVar);
        return Unit.a;
    }

    public static final Unit p0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS chat_threads (\n    chat_id INTEGER NOT NULL,\n    thread_id INTEGER NOT NULL,\n    last_chat_log_id INTEGER NOT NULL,\n    last_read_log_id INTEGER NOT NULL,\n    last_display_log_id INTEGER NOT NULL,\n    mentioned_chat_log_id INTEGER,\n    new_chat_log_id INTEGER,\n    has_mention INTEGER NOT NULL,\n    has_new INTEGER NOT NULL,\n    is_participating INTEGER NOT NULL,\n    count INTEGER NOT NULL,\n    v TEXT,\n    PRIMARY KEY(chat_id, thread_id)\n)");
        gVar.j2("CREATE INDEX IF NOT EXISTS chat_threads_index1 ON chat_threads(chat_id, last_display_log_id)");
        gVar.j2("CREATE INDEX IF NOT EXISTS chat_threads_index2 ON chat_threads(is_participating)");
        gVar.j2("CREATE INDEX IF NOT EXISTS chat_threads_index3 ON chat_threads(has_mention)");
        return Unit.a;
    }

    public static final Unit q0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_sending_logs)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_sending_logs ADD is_silence INTEGER NOT NULL DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "is_silence")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit r0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_threads)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_threads ADD alarm_enabled INTEGER NOT NULL DEFAULT 1");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "alarm_enabled")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit s0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD last_read_log_id INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "last_read_log_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE chat_rooms ADD last_update_seen_id INTEGER");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "last_update_seen_id")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit t0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD ext TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "ext")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE chat_rooms ADD active_members_count INTEGER");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "active_members_count")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                cursorX3 = gVar.X3("PRAGMA table_info(friends)");
                try {
                    int columnIndex3 = cursorX3.getColumnIndex("name");
                    while (true) {
                        if (!cursorX3.moveToNext()) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            gVar.j2("ALTER TABLE friends ADD ext TEXT");
                            break;
                        }
                        if (Intrinsics.e(cursorX3.getString(columnIndex3), "ext")) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            break;
                        }
                    }
                    cursorX3 = gVar.X3("PRAGMA table_info(friends)");
                    try {
                        int columnIndex4 = cursorX3.getColumnIndex("name");
                        while (true) {
                            if (!cursorX3.moveToNext()) {
                                CloseableKt.a(cursorX3, (Throwable) null);
                                gVar.j2("ALTER TABLE friends ADD user_type INTEGER");
                                break;
                            }
                            if (Intrinsics.e(cursorX3.getString(columnIndex4), "user_type")) {
                                CloseableKt.a(cursorX3, (Throwable) null);
                                break;
                            }
                        }
                        return Unit.a;
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit u0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD story_user_id INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "story_user_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            gVar.j2("CREATE INDEX IF NOT EXISTS chat_logs_index4 on chat_logs(chat_id, type)");
            return Unit.a;
        } finally {
        }
    }

    public static final Unit v0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD account_id INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "account_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(friends)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE friends ADD linked_services TEXT");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "linked_services")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit w0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD meta TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "meta")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit x0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_rooms)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_rooms ADD is_hint INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "is_hint")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit y0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD hidden INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "hidden")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit z0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(chat_logs)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE chat_logs ADD deleted_at INTEGER NOT NULL DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "deleted_at")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public final b[] k1() {
        return MIGRATIONS;
    }
}
