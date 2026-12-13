<?php

declare(strict_types=1);

namespace Opensms\Resources;

use Opensms\Models;
use Opensms\Transport;

/**
 * The `lookups` resource: number validity, carrier and porting lookups.
 * Accessed as `$client->lookups`.
 */
final class Lookups
{
    /** @internal */
    public function __construct(private readonly Transport $transport)
    {
    }

    /**
     * Read the effective workspace price and saved evidence status.
     *
     * @param array{to: string} $params
     * @return array{to: string, country: string, price: string, currency: string, cached: bool, fresh: bool, checked_at: ?string, available: bool}
     */
    public function quote(array $params): array
    {
        $query = Models::map($params, Models::LOOKUP_CREATE, ['to']);

        return Models::object($this->transport->request('GET', '/v1/lookup/quote', $query));
    }

    /**
     * Look up a number. Returns the Lookup (`state` completed, or pending).
     *
     * @param array{to: string} $params
     * @param array{idempotencyKey?: string} $options
     * @return array<string, mixed>
     */
    public function create(array $params, array $options = []): array
    {
        $body = Models::map($params, Models::LOOKUP_CREATE, ['to']);

        return Models::object($this->transport->request('POST', '/v1/lookup', [], $body, [
            'idempotent' => true,
            'idempotencyKey' => Models::idempotencyKey($options),
        ]));
    }

    /**
     * @return array<string, mixed>
     */
    public function get(string $id): array
    {
        return Models::object($this->transport->request('GET', '/v1/lookup/' . Models::pathParam($id)));
    }
}
