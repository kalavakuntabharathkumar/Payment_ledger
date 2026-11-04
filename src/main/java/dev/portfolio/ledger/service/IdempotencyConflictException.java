package dev.portfolio.ledger.service;
public class IdempotencyConflictException extends RuntimeException { public IdempotencyConflictException(String message){super(message);} }
