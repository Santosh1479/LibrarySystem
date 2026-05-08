package data;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import model.LibraryItem;
import model.Member;

public class Database {
    private final Map<String, LibraryItem> items;
    private final Map<String, Member> members;

    public Database() {
        this.items = new HashMap<>();
        this.members = new HashMap<>();
    }

    // Item management
    public void addItem(LibraryItem item) {
        items.put(item.getItemId(), item);
    }

    public void removeItem(String itemId) {
        items.remove(itemId);
    }

    public LibraryItem getItem(String itemId) {
        return items.get(itemId);
    }

    public Collection<LibraryItem> getAllItems() {
        return items.values();
    }

    public boolean itemExists(String itemId) {
        return items.containsKey(itemId);
    }

    // Member management
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public void removeMember(String memberId) {
        members.remove(memberId);
    }

    public Member getMember(String memberId) {
        return members.get(memberId);
    }

    public Collection<Member> getAllMembers() {
        return members.values();
    }

    public boolean memberExists(String memberId) {
        return members.containsKey(memberId);
    }

    public int getTotalItemsCount() {
        return items.size();
    }

    public int getTotalMembersCount() {
        return members.size();
    }

    public void clearDatabase() {
        items.clear();
        members.clear();
    }
}
