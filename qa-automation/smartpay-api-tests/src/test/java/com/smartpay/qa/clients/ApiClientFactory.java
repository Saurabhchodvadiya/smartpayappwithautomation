package com.smartpay.qa.clients;

import com.smartpay.qa.context.ScenarioContext;

/**
 * Page Factory — central access point for all API client classes.
 */
public class ApiClientFactory {

    private final ScenarioContext context;
    private AuthApiClient auth;
    private OtpApiClient otp;


    private AccountApiClient account;
    private PayeeApiClient payee;
    private MoneyTransferClient moneyTransfer;
    private WalletTransactionClient walletTransaction;

    private EmailApiClient email;
    private ActuatorApiClient actuator;
    private MailHogClient mailHog;
    private CardApiClient card;

    public ApiClientFactory(ScenarioContext context) {
        this.context = context;
    }

    public AuthApiClient auth() {
        if (auth == null) {
            auth = new AuthApiClient(context);
        }
        return auth;
    }

    public OtpApiClient otp() {
        if (otp == null) {
            otp = new OtpApiClient(context);
        }
        return otp;
    }




    public AccountApiClient account() {
        if (account == null) {
            account = new AccountApiClient(context);
        }
        return account;
    }

    public PayeeApiClient payee() {
        if (payee == null) {
            payee = new PayeeApiClient(context);
        }
        return payee;
    }

    public MoneyTransferClient moneyTransfer() {
        if (moneyTransfer == null) {
            moneyTransfer = new MoneyTransferClient(context);
        }
        return moneyTransfer;
    }

    public WalletTransactionClient walletTransaction() {
        if (walletTransaction == null) {
            walletTransaction = new WalletTransactionClient(context);
        }
        return walletTransaction;
    }



    public EmailApiClient email() {
        if (email == null) {
            email = new EmailApiClient(context);
        }
        return email;
    }

    public ActuatorApiClient actuator() {
        if (actuator == null) {
            actuator = new ActuatorApiClient(context);
        }
        return actuator;
    }

    public MailHogClient mailHog() {
        if (mailHog == null) {
            mailHog = new MailHogClient();
        }
        return mailHog;
    }

    public CardApiClient card() {
        if (card == null) {
            card = new CardApiClient(context);
        }
        return card;
    }
}
