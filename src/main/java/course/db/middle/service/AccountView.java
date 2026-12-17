package course.db.middle.service;

import course.db.middle.model.Account;

public record AccountView(Long id, String firstName, String lastName, Long socialNetworkId) {
    public static AccountView from(Account account) {
        var network = account.getSocialNetwork();
        return new AccountView(account.getId(), account.getFirstName(), account.getLastName(),
                network == null ? null : network.getId());
    }
}
