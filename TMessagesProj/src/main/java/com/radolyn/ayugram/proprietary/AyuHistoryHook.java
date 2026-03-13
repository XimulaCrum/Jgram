package com.radolyn.ayugram.proprietary;

import android.util.Pair;
import android.util.SparseArray;

import org.telegram.messenger.MessageObject;

import java.util.ArrayList;

public final class AyuHistoryHook {
    private AyuHistoryHook() {
    }

    public static Pair<Integer, Integer> getMinAndMaxIds(ArrayList<MessageObject> messages) {
        if (messages == null || messages.isEmpty()) {
            return new Pair<>(0, 0);
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (MessageObject message : messages) {
            if (message == null) {
                continue;
            }
            int id = message.getId();
            min = Math.min(min, id);
            max = Math.max(max, id);
        }

        if (min == Integer.MAX_VALUE) {
            min = 0;
        }
        if (max == Integer.MIN_VALUE) {
            max = 0;
        }
        return new Pair<>(min, max);
    }

    public static void doHook(int currentAccount, ArrayList<MessageObject> messages, SparseArray<MessageObject>[] messagesDict, int startId, int endId, long dialogId, int limit, int topicId, boolean secretChat) {
        // Proprietary history backfill is intentionally omitted in this fork build.
    }
}
